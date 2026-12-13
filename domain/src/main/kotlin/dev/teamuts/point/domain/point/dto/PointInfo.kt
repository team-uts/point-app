package dev.teamuts.point.domain.point.dto

import java.math.BigDecimal
import java.util.*

class PointInfo {
  data class PointRedeemedCompleted(
    val memberId: Long,
    val ownerType: String,
    val pointTransaction: Long,
    val pointAmount: BigDecimal,
    val currency: Currency,
  )
}
