package dev.teamuts.point.app.api.dto

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.shared.domain.constant.Currency

data class PointBalancePath(
  val memberId: Long,
  val ownerType: OwnerType,
  val currency: Currency,
)
