package dev.teamuts.point.domain.balance.usecase

import dev.teamuts.point.domain.balance.dto.app.PointBalanceInfo
import dev.teamuts.point.domain.balance.model.PointBalanceUnique
import dev.teamuts.point.domain.balance.service.PointBalanceService
import dev.teamuts.shared.domain.annotation.UseCase
import dev.teamuts.shared.domain.model.Point

@UseCase
class GetPointBalanceUsageValidationUseCase(
  private val pointBalanceService: PointBalanceService,
) {
  fun execute(
    pointBalanceUnique: PointBalanceUnique,
    pointAmount: Point,
  ): PointBalanceInfo.PointUsageValidation {
    val pointBalance =
      pointBalanceService.getOrCreateNewActiveBalanceSeparately(
        pointBalanceUnique,
      )

    return PointBalanceInfo.PointUsageValidation.of(
      pointBalance = pointBalance,
      amount = pointAmount,
    )
  }
}
