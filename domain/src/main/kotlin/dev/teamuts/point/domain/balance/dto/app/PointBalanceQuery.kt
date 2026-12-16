package dev.teamuts.point.domain.balance.dto.app

import dev.teamuts.shared.domain.model.Point

class PointBalanceQuery {
  data class PointUsageValidation(
    val pointAmount: Point,
  )

  data class GetPointBalanceTransaction(
    val paymentType: String,
    val payTransactionId: String,
  )
}
