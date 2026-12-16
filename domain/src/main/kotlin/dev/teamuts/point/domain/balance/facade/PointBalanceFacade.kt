package dev.teamuts.point.domain.balance.facade

import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.PointBalanceUnique
import dev.teamuts.point.domain.balance.service.PointBalanceService
import dev.teamuts.shared.data.annotation.AppTransactional
import org.springframework.stereotype.Service

@Service
class PointBalanceFacade(private val pointBalanceService: PointBalanceService) {
  @AppTransactional
  fun getOrCreatePointBalanceWithLock(pointBalanceUnique: PointBalanceUnique): PointBalance {
    // 1. Try to find the point balance or create a new one in a separate transaction.
    val pointBalance = pointBalanceService.getOrCreateNewActiveBalanceSeparately(pointBalanceUnique)

    // 2. get point balance with lock
    return pointBalanceService.getPointBalanceWithLock(pointBalance.id)
  }
}
