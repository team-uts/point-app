package dev.teamuts.point.domain.balance.usecase

import dev.teamuts.point.domain.balance.dto.app.PointBalanceQuery
import dev.teamuts.point.domain.balance.dto.app.PointBalanceTransactionInfo
import dev.teamuts.point.domain.balance.model.PointBalanceUnique
import dev.teamuts.point.domain.balance.service.PointBalanceService
import dev.teamuts.point.domain.balance.service.PointBalanceTransactionService
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.annotation.UseCase

@UseCase
@AppTransactional(readOnly = true)
class GetPointBalanceTransactionUseCase(
  private val pointBalanceService: PointBalanceService,
  private val pointBalanceTransactionService: PointBalanceTransactionService,
) {
  fun execute(
    pointBalanceUnique: PointBalanceUnique,
    query: PointBalanceQuery.GetPointBalanceTransaction,
  ): PointBalanceTransactionInfo.GetPointBalanceTransaction {
    val pointBalance = pointBalanceService.getPointBalance(pointBalanceUnique)

    val pointBalanceTransaction =
      pointBalanceTransactionService.getPointTransaction(
        balance = pointBalance,
        paymentType = query.paymentType,
        payTransactionId = query.payTransactionId,
      )

    return PointBalanceTransactionInfo.GetPointBalanceTransaction.of(
      balance = pointBalance,
      transaction = pointBalanceTransaction,
    )
  }

  fun execute(
    pointBalanceUnique: PointBalanceUnique,
    transactionId: Long,
  ): PointBalanceTransactionInfo.GetPointBalanceTransaction {
    val pointBalance = pointBalanceService.getPointBalance(pointBalanceUnique)

    val pointBalanceTransaction = pointBalanceTransactionService.getPointTransaction(transactionId)

    return PointBalanceTransactionInfo.GetPointBalanceTransaction.of(
      balance = pointBalance,
      transaction = pointBalanceTransaction,
    )
  }
}
