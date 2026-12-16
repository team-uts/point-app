package dev.teamuts.point.domain.balance.model

import dev.teamuts.point.domain.balance.constant.BalanceOperationType
import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.constant.PointBalanceStatus
import dev.teamuts.point.domain.balance.error.PointBalanceErrorCode
import dev.teamuts.point.domain.balance.error.PointBalanceException
import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmount
import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmountHolder
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal

@DomainModel
class PointBalance
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  val memberId: Long,
  val ownerType: OwnerType,
  balanceAmount: PointBalanceAmount,
  totalAmount: Point,
  status: PointBalanceStatus,
  lastTransactionId: Long?,
) : BaseIdentifiableModel<Long>(id, sourceType), PointBalanceAmountHolder {
  override var balanceAmount: PointBalanceAmount = balanceAmount
    private set

  var totalAmount: Point = totalAmount
    private set

  var status: PointBalanceStatus = status
    private set

  var lastTransactionId: Long? = lastTransactionId
    private set

  companion object {
    fun newActive(pointBalanceUnique: PointBalanceUnique): PointBalance {
      return PointBalance(
        sourceType = ModelSourceType.LOGIC,
        memberId = pointBalanceUnique.memberId,
        ownerType = pointBalanceUnique.ownerType,
        balanceAmount = PointBalanceAmount.zero(pointBalanceUnique.currency),
        totalAmount = Point.zero(pointBalanceUnique.currency),
        status = PointBalanceStatus.ACTIVE,
        lastTransactionId = null,
      )
    }

    fun fromDatabase(
      id: Long,
      memberId: Long,
      ownerType: OwnerType,
      cashAmount: BigDecimal,
      expAmount: BigDecimal,
      adjustAmount: BigDecimal,
      totalAmount: BigDecimal,
      currency: Currency,
      status: PointBalanceStatus,
      lastTransactionId: Long?,
    ): PointBalance {
      return PointBalance(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        memberId = memberId,
        ownerType = ownerType,
        balanceAmount =
          PointBalanceAmount.of(
            cashAmount = cashAmount,
            expAmount = expAmount,
            adjustAmount = adjustAmount,
            currency = currency,
          ),
        totalAmount = Point.of(totalAmount, currency),
        status = status,
        lastTransactionId = lastTransactionId,
      )
    }
  }

  fun isActive(): Boolean {
    return status == PointBalanceStatus.ACTIVE
  }

  /** @return current balance total amount + new balance amount */
  fun getValidNewBalanceTotalAmount(
    newBalanceAmount: PointBalanceAmount,
    operationType: BalanceOperationType,
  ): Point {
    checkActivated()

    val error =
      PointBalanceException.of(
        errorCode = PointBalanceErrorCode.INVALID_BALANCE_OPERATION,
        totalAmount,
        newBalanceAmount,
        operationType,
      )

    // check currency consistency
    check(totalAmount.currency == newBalanceAmount.currency) {
      throw error
    }

    return try {
      operationType.calculate(totalAmount, newBalanceAmount.getTotalPoint())
    } catch (_: Exception) {
      throw error
    }
  }

  /**
   * Updates the balance amount and total amount based on the provided point transaction.
   *
   * @param pointTransaction The newly created point transaction to apply to the balance.
   */
  fun updateBalanceAfterTransaction(pointTransaction: PointBalanceTransaction) {
    checkActivated()

    val checkCondition = { condition: Boolean ->
      check(condition) {
        throw PointBalanceException.of(
          errorCode = PointBalanceErrorCode.INVALID_POINT_TRANSACTION_FOR_CALCULATION,
          this.id,
          pointTransaction.id,
        )
      }
    }

    // check the last transaction ID to ensure the transaction is applied in order
    this.lastTransactionId.also {
      checkCondition(it == null || it < pointTransaction.id)
    }

    // **UPDATE POINT**
    // update the balance amount based on the transaction
    // new balance amount = previous balance's total amount + tx's balance amount
    this.balanceAmount = pointTransaction.calculateNewBalanceAmount(this.balanceAmount)

    // check the negative balance condition.
    if (this.ownerType.allowNegative.not()) {
      checkCondition(this.balanceAmount.hasNegativeAmount().not())
    }

    // **UPDATE POINT**
    // update the total amount based on the transaction
    this.totalAmount =
      this.balanceAmount.getTotalPoint().also {
        // check that the after balance amount is consistent with the calculated total amount
        checkCondition(pointTransaction.isSameAfterBalanceAmount(it))
      }

    // **UPDATE POINT**
    // update the last transaction ID
    this.lastTransactionId = pointTransaction.id
  }

  fun canDebitPoint(pointAmount: Point): Boolean {
    // check currency consistency
    if (totalAmount.currency != pointAmount.currency) {
      throw PointBalanceException.of(
        errorCode = PointBalanceErrorCode.INVALID_POINT_USAGE_CURRENCY,
        totalAmount.currency,
        pointAmount.currency,
      )
    }

    // check balance status
    if (isNotPersisted || isActive().not()) {
      return false
    }

    // total amount >= point amount for usage
    return totalAmount.isGreaterThanOrEqualTo(pointAmount)
  }

  /** Calculate each debit balance amount according to the debit rule. */
  fun calculateDebitBalanceAmount(debitPoint: Point): PointBalanceAmount {
    checkActivated()

    // When this balance is not allowed to have negative balance
    // check if the debit point can be deducted from the current balance.
    if (ownerType.allowNegative.not() && canDebitPoint(debitPoint).not()) {
      throw PointBalanceException.of(
        errorCode = PointBalanceErrorCode.CANNOT_DEBIT_POINT,
        memberId,
        totalAmount,
        debitPoint,
      )
    }

    // check currency consistency
    if (this.currency != debitPoint.currency) {
      throw PointBalanceException.of(
        errorCode = PointBalanceErrorCode.INVALID_POINT_USAGE_CURRENCY,
        this.currency,
        debitPoint.currency,
      )
    }

    return ownerType.debitRule.calculateDebitBalanceAmount(
      currentBalanceAmount = this.balanceAmount,
      totalDebitPoint = debitPoint,
    )
  }

  private fun checkActivated() {
    checkPersisted()

    check(isActive()) {
      throw PointBalanceException.of(
        errorCode = PointBalanceErrorCode.INVALID_STATUS,
        this.status,
      )
    }
  }
}
