package dev.teamuts.point.domain.balance.port

import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.PointBalanceUnique

interface PointBalanceReaderPort {
  fun retrieveOrNullByUnique(pointBalanceUnique: PointBalanceUnique): PointBalance?

  fun retrieveByIdWithLock(balanceId: Long): PointBalance

  fun retrieveByUnique(pointBalanceUnique: PointBalanceUnique): PointBalance
}
