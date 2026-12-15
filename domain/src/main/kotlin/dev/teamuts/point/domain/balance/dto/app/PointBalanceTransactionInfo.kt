package dev.teamuts.point.domain.balance.dto.app

import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.shared.domain.constant.Currency
import java.math.BigDecimal

class PointBalanceTransactionInfo {
  data class PointBalanceTransactionView(
    val transactionId: Long,
    val ownerType: String,
    val transactionType: String,
    val operationType: String,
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
          ownerType = transaction.ownerType.name,
          transactionType = transaction.transactionType.name,
          operationType = transaction.operationType.name,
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
}
