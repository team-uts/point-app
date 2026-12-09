package dev.teamuts.point.domain.balance.usecase

import dev.teamuts.point.domain.balance.dto.app.PointBalanceCommand
import dev.teamuts.point.domain.balance.dto.app.PointBalanceInfo
import dev.teamuts.point.domain.balance.service.PointBalanceService
import dev.teamuts.shared.domain.annotation.UseCase

@UseCase
class GetPointBalanceUsageValidationUseCase(
  private val pointBalanceService: PointBalanceService,
) {
  fun execute(
    command: PointBalanceCommand.PointUsageValidation,
  ): PointBalanceInfo.PointUsageValidation {
    val pointBalance =
      pointBalanceService.getOrCreateNewActiveBalanceSeparately(
        memberId = command.memberId,
        ownerType = command.ownerType,
        currency = command.pointAmount.currency,
      )

    return PointBalanceInfo.PointUsageValidation.of(
      pointBalance = pointBalance,
      amount = command.pointAmount,
    )
  }
}
