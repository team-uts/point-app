package dev.teamuts.point.app.api.dto

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.shared.domain.constant.Currency
import java.math.BigDecimal

data class PointUsageValidationRequestParam(
  val memberId: Long,
  val ownerType: OwnerType,
  val pointAmount: BigDecimal,
  val currency: Currency,
)
