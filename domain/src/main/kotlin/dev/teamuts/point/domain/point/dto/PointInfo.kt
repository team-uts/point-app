package dev.teamuts.point.domain.point.dto

import dev.teamuts.point.domain.balance.dto.app.PointBalanceTransactionInfo
import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.PointBalanceTransaction

class PointInfo {
  data class PointRedeemedCompleted(
    val memberId: Long,
    val ownerType: String,
    val pointTransaction: PointBalanceTransactionInfo.PointBalanceTransactionView,
  ) {
    companion object {
      fun of(
        pointBalance: PointBalance,
        pointTransaction: PointBalanceTransaction,
      ): PointRedeemedCompleted {
        return PointRedeemedCompleted(
          memberId = pointBalance.memberId,
          ownerType = pointBalance.ownerType.name,
          pointTransaction =
            PointBalanceTransactionInfo.PointBalanceTransactionView.of(pointTransaction),
        )
      }
    }
  }
}
