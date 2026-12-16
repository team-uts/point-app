package dev.teamuts.point.domain.balance.port

import dev.teamuts.point.domain.balance.model.PointBalanceTransaction

interface PointBalanceTransactionReaderPort {
  fun retrieveLatestOneOrNullByBalanceId(balanceId: Long): PointBalanceTransaction?

  fun retrieveOrNullByBalanceIdAndParams(
    balanceId: Long,
    paymentType: String,
    payTransactionId: String,
  ): PointBalanceTransaction?

  fun retrieveOrNullById(id: Long): PointBalanceTransaction?
}
