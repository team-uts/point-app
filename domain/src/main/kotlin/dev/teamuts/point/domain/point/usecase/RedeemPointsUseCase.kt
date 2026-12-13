package dev.teamuts.point.domain.point.usecase

import dev.teamuts.point.domain.balance.facade.PointBalanceFacade
import dev.teamuts.point.domain.balance.service.PointBalanceService
import dev.teamuts.point.domain.balance.service.PointBalanceTransactionService
import dev.teamuts.point.domain.exppoint.facade.ExpPointExecutor
import dev.teamuts.point.domain.point.dto.PointCommand
import dev.teamuts.point.domain.point.facade.BalanceAmountCalculateProcessor
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.annotation.UseCase

@UseCase
class RedeemPointsUseCase(
  private val pointBalanceService: PointBalanceService,
  private val pointBalanceFacade: PointBalanceFacade,
  private val balanceAmountCalculateProcessor: BalanceAmountCalculateProcessor,
  private val pointBalanceTransactionService: PointBalanceTransactionService,
  private val expPointExecutor: ExpPointExecutor,
) {
  @AppTransactional
  fun execute(command: PointCommand.RedeemPoints) {
    val pointAmount = command.payment.pointAmount

    // 1. get point balance with lock
    val pointBalance =
      pointBalanceFacade.getOrCreatePointBalanceWithLock(
        memberId = command.memberId,
        ownerType = command.ownerType,
        currency = pointAmount.currency,
      )

    // 2. calculate new balance amount for credit points
    val debitBalanceAmount =
      balanceAmountCalculateProcessor.debit(
        pointBalance = pointBalance,
        point = pointAmount,
      )

    // 3. create point transaction for redeeming points
    val pointTransaction =
      pointBalanceTransactionService.createRedeemTransaction(
        pointBalance = pointBalance,
        redeemAmounts = debitBalanceAmount,
        payment = command.payment,
      )

    // 4. record exp points for redeeming points
    expPointExecutor.recordUseExpPoints(
      pointBalance = pointBalance,
      pointTransaction = pointTransaction,
      usedAt = requireNotNull(command.payment.pgCompletedAt),
    )

    // 5. update point balance
    pointBalanceService.updateBalanceAfterPointProcess(
      pointBalance = pointBalance,
      pointTransaction = pointTransaction,
    )
  }
}
