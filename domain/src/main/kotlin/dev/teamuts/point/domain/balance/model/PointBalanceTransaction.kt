package dev.teamuts.point.domain.balance.model

import dev.teamuts.point.domain.balance.constant.BalanceOperationType
import dev.teamuts.point.domain.balance.constant.BalanceTransactionType
import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmount
import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmountDetails
import dev.teamuts.point.domain.payment.dto.PaymentInPointView
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal

@DomainModel
class PointBalanceTransaction
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  val balanceId: Long,
  val ownerType: OwnerType,
  val transactionType: BalanceTransactionType,
  val operationType: BalanceOperationType,
  val balanceAmount: PointBalanceAmount,
  val afterBalanceAmount: Point,
  val paymentType: String?,
  val payTransactionId: String?,
) : BaseIdentifiableModel<Long>(id, sourceType), PointBalanceAmountDetails by balanceAmount {
  companion object {
    fun earnExpPoints(
      pointBalance: PointBalance,
      earningPoint: Point,
      paymentType: String?,
      payTransactionId: String?,
      latestTransaction: PointBalanceTransaction?,
    ): PointBalanceTransaction {
      val transactionType = BalanceTransactionType.EARN
      val operationType = transactionType.resolveOperationType()

      val balanceAmount =
        PointBalanceAmount.of(
          cashAmount = BigDecimal.ZERO,
          expAmount = earningPoint.value,
          adjustAmount = BigDecimal.ZERO,
          currency = earningPoint.currency,
        )

      return PointBalanceTransaction(
        sourceType = ModelSourceType.LOGIC,
        balanceId = pointBalance.id,
        ownerType = pointBalance.ownerType,
        transactionType = transactionType,
        operationType = operationType,
        balanceAmount = balanceAmount,
        afterBalanceAmount =
          latestTransaction?.calculateNewAfterBalanceAmount(
            balanceAmount = balanceAmount,
            operationType = operationType,
          )
            ?: pointBalance.getValidNewBalanceTotalAmount(
              newBalanceAmount = balanceAmount,
              operationType = operationType,
            ),
        paymentType = paymentType,
        payTransactionId = payTransactionId,
      )
    }

    fun redeemPoints(
      pointBalance: PointBalance,
      payment: PaymentInPointView,
      latestTransaction: PointBalanceTransaction?,
    ): PointBalanceTransaction {
      val transactionType = BalanceTransactionType.REDEEM
      val operationType = transactionType.resolveOperationType()

      // calculate new balance amount for debit points
      val debitBalanceAmount: PointBalanceAmount =
        pointBalance.calculateDebitBalanceAmount(payment.pointAmount)

      return PointBalanceTransaction(
        sourceType = ModelSourceType.LOGIC,
        balanceId = pointBalance.id,
        ownerType = pointBalance.ownerType,
        transactionType = transactionType,
        operationType = operationType,
        balanceAmount = debitBalanceAmount,
        afterBalanceAmount =
          latestTransaction?.calculateNewAfterBalanceAmount(
            balanceAmount = debitBalanceAmount,
            operationType = operationType,
          )
            ?: pointBalance.getValidNewBalanceTotalAmount(
              newBalanceAmount = debitBalanceAmount,
              operationType = operationType,
            ),
        paymentType = payment.paymentType,
        payTransactionId = payment.paymentId.toString(),
      )
    }

    fun fromDatabase(
      id: Long,
      balanceId: Long,
      ownerType: OwnerType,
      transactionType: BalanceTransactionType,
      operationType: BalanceOperationType,
      cashAmount: BigDecimal,
      expAmount: BigDecimal,
      adjustAmount: BigDecimal,
      afterBalanceAmount: BigDecimal,
      currency: Currency,
      paymentType: String?,
      payTransactionId: String?,
    ): PointBalanceTransaction {
      return PointBalanceTransaction(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        balanceId = balanceId,
        ownerType = ownerType,
        transactionType = transactionType,
        operationType = operationType,
        balanceAmount =
          PointBalanceAmount.of(
            cashAmount = cashAmount,
            expAmount = expAmount,
            adjustAmount = adjustAmount,
            currency = currency,
          ),
        afterBalanceAmount = Point.of(afterBalanceAmount, currency),
        paymentType = paymentType,
        payTransactionId = payTransactionId,
      )
    }
  }

  fun calculateNewBalanceAmount(balanceAmount: PointBalanceAmount): PointBalanceAmount {
    return operationType.calculateBalanceAmount(balanceAmount, this.balanceAmount)
  }

  fun isSameAfterBalanceAmount(point: Point): Boolean {
    return point == afterBalanceAmount
  }

  /**
   * calculate new after balance amount from the last transaction of member's point balance.
   *
   * | txId  | operType | cashAmount | expAmount | afterBalanceAmount |
   * |-------|----------|------------|-----------|--------------------|
   * | 43972 | CREDIT   | 1000       | 2000      | **4800**           |
   * | 23910 | CREDIT   | 500        | 1000      | 1800               |
   * | 21231 | DEBIT    | 200        | 1000      | 300                |
   * | 11920 | CREDIT   | 1000       | 500       | 1500               |
   *
   * `lastTransaction.afterBalanceAmount [+/-] newBalanceAmount = newAfterBalanceAmount`
   *
   * @param balanceAmount new balance amount to be added/subtracted
   * @param operationType operation type to be performed on the last one's after balance amount
   * @return new after balance amount.
   */
  fun calculateNewAfterBalanceAmount(
    balanceAmount: PointBalanceAmount,
    operationType: BalanceOperationType,
  ): Point {
    return operationType.calculate(this.afterBalanceAmount, balanceAmount.getTotalPoint())
  }

  fun hasExpPoints(): Boolean {
    return expAmount.isGreaterThanZero
  }
}
