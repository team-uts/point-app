package dev.teamuts.point.domain.point.facade

import dev.teamuts.point.domain.balance.error.PointBalanceErrorCode
import dev.teamuts.point.domain.balance.error.PointBalanceException
import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmount
import dev.teamuts.shared.domain.model.Point
import org.springframework.stereotype.Service

@Service
class BalanceAmountCalculateProcessor {
  fun debit(
    pointBalance: PointBalance,
    point: Point,
  ): PointBalanceAmount {
    if (pointBalance.ownerType.allowNegative.not() && pointBalance.canDebitPoint(point).not()) {
      throw PointBalanceException.of(
        errorCode = PointBalanceErrorCode.CANNOT_DEBIT_POINT,
        pointBalance.memberId,
        pointBalance.totalAmount,
        point,
      )
    }

    return pointBalance.calculateDebitBalanceAmount(point)
  }
}
