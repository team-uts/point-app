package dev.teamuts.point.domain.balance.dto.app

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.constant.PointBalanceStatus
import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal

class PointBalanceInfo {
  data class PointUsageValidation(
    val memberId: Long,
    val ownerType: OwnerType,
    val amount: BigDecimal,
    val balanceAmount: BigDecimal,
    val currency: Currency,
    val status: PointBalanceStatus,
    val canUse: Boolean,
  ) {
    companion object {
      fun of(pointBalance: PointBalance, amount: Point): PointUsageValidation {
        return PointUsageValidation(
          memberId = pointBalance.memberId,
          ownerType = pointBalance.ownerType,
          amount = amount.value,
          balanceAmount = pointBalance.totalAmount.value,
          currency = pointBalance.currency,
          status = pointBalance.status,
          canUse = pointBalance.canDebitPoint(amount),
        )
      }
    }
  }
}
