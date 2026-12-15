package dev.teamuts.point.domain.balance.dto.app

import dev.teamuts.point.domain.balance.constant.BalanceOperationType
import dev.teamuts.point.domain.balance.constant.BalanceTransactionType
import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.shared.domain.constant.Currency
import java.math.BigDecimal

class PointBalanceTransactionInfo {
  data class PointBalanceTransactionView(
    val transactionId: Long,
    val ownerType: OwnerType,
    val transactionType: BalanceTransactionType,
    val operationType: BalanceOperationType,
    val cashAmount: BigDecimal,
    val expAmount: BigDecimal,
    val adjustAmount: BigDecimal,
    val afterBalanceAmount: BigDecimal,
    val currency: Currency,
    val payTransactionId: String?,
    val paymentType: String?,
  ) {
    companion object {
      fun of(transaction: PointBalanceTransaction): PointBalanceTransactionView {
        return PointBalanceTransactionView(
          transactionId = transaction.id,
          ownerType = transaction.ownerType,
          transactionType = transaction.transactionType,
          operationType = transaction.operationType,
          cashAmount = transaction.cashAmount.value,
          expAmount = transaction.expAmount.value,
          adjustAmount = transaction.adjustAmount.value,
          afterBalanceAmount = transaction.afterBalanceAmount.value,
          currency = transaction.currency,
          payTransactionId = transaction.payTransactionId,
          paymentType = transaction.paymentType,
        )
      }
    }
  }

  data class GetPointBalanceTransaction(
    val memberId: Long,
    val ownerType: OwnerType,
    val transaction: PointBalanceTransactionView?,
  ) {
    companion object {
      fun of(
        balance: PointBalance,
        transaction: PointBalanceTransaction?,
      ): GetPointBalanceTransaction {
        return GetPointBalanceTransaction(
          memberId = balance.memberId,
          ownerType = balance.ownerType,
          transaction = transaction?.let { PointBalanceTransactionView.of(it) },
        )
      }
    }
  }
}
