package dev.teamuts.point.domain.balance.port

import dev.teamuts.point.domain.balance.model.PointBalanceTransaction

interface PointBalanceTransactionReaderPort {
  fun retrieveLatestOneOrNullByBalanceId(balanceId: Long): PointBalanceTransaction?
}
