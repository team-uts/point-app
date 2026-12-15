package dev.teamuts.point.domain.balance.usecase

import dev.teamuts.point.domain.balance.constant.BalanceTransactionType
import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.dto.app.PointBalanceTransactionInfo
import dev.teamuts.point.domain.balance.service.PointBalanceService
import dev.teamuts.point.domain.balance.service.PointBalanceTransactionService
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.annotation.UseCase
import dev.teamuts.shared.domain.constant.Currency

@UseCase
@AppTransactional(readOnly = true)
class GetPointBalanceTransactionUseCase(
  private val pointBalanceService: PointBalanceService,
  private val pointBalanceTransactionService: PointBalanceTransactionService,
) {
  fun execute(
    memberId: Long,
    ownerType: OwnerType,
    currency: Currency,
    transactionId: Long?,
    transactionType: BalanceTransactionType,
    payTransactionId: String,
  ): PointBalanceTransactionInfo.GetPointBalanceTransaction {
    val pointBalance =
      pointBalanceService.getPointBalance(
        memberId = memberId,
        ownerType = ownerType,
        currency = currency,
      )

    val pointBalanceTransaction =
      transactionId?.run {
        pointBalanceTransactionService.getPointTransaction(this)
      }
        ?: pointBalanceTransactionService.getPointTransaction(
          balance = pointBalance,
          transactionType = transactionType,
          payTransactionId = payTransactionId,
        )

    return PointBalanceTransactionInfo.GetPointBalanceTransaction.of(
      balance = pointBalance,
      transaction = pointBalanceTransaction,
    )
  }
}
