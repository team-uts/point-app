package dev.teamuts.point.app.api.dto

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.shared.domain.constant.Currency
import java.math.BigDecimal
import java.time.ZonedDateTime

data class PointRedeemRequestDto(
  val memberId: Long,
  val ownerType: OwnerType,
  val paymentId: Long,
  val paymentType: String,
  val payAmount: BigDecimal,
  val pointAmount: BigDecimal,
  val currency: Currency,
  val pgTransactedAt: ZonedDateTime,
) {}
