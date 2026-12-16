package dev.teamuts.point.domain.point.usecase

import dev.teamuts.point.domain.balance.facade.PointBalanceFacade
import dev.teamuts.point.domain.balance.model.PointBalanceUnique
import dev.teamuts.point.domain.balance.service.PointBalanceService
import dev.teamuts.point.domain.balance.service.PointBalanceTransactionService
import dev.teamuts.point.domain.exppoint.facade.ExpPointExecutor
import dev.teamuts.point.domain.point.dto.PointCommand
import dev.teamuts.point.domain.point.dto.PointInfo
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.annotation.UseCase

@UseCase
class RedeemPointsUseCase(
  private val pointBalanceService: PointBalanceService,
  private val pointBalanceFacade: PointBalanceFacade,
  private val pointBalanceTransactionService: PointBalanceTransactionService,
  private val expPointExecutor: ExpPointExecutor,
) {
  @AppTransactional
  fun execute(command: PointCommand.RedeemPoints): PointInfo.PointRedeemedCompleted {
    // 1. get point balance with lock
    val pointBalance =
      pointBalanceFacade.getOrCreatePointBalanceWithLock(
        pointBalanceUnique =
          PointBalanceUnique.of(
            memberId = command.memberId,
            ownerType = command.ownerType,
            currency = command.payment.currency,
          ),
      )

    // 2. create point transaction for redeeming points
    val pointTransaction =
      pointBalanceTransactionService.createRedeemTransaction(
        pointBalance = pointBalance,
        payment = command.payment,
      )

    // 3. record exp points for redeeming points
    expPointExecutor.recordUseExpPoints(
      pointBalance = pointBalance,
      pointTransaction = pointTransaction,
      usedAt = command.pgTransactedAt,
    )

    // 4. update point balance
    pointBalanceService.updateBalanceAfterPointProcess(
      pointBalance = pointBalance,
      pointTransaction = pointTransaction,
    )

    return PointInfo.PointRedeemedCompleted.of(
      pointBalance = pointBalance,
      pointTransaction = pointTransaction,
    )
  }
}
