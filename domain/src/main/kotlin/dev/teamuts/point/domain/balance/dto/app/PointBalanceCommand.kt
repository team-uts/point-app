package dev.teamuts.point.domain.balance.dto.app

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.shared.domain.model.Point

class PointBalanceCommand {
  data class PointUsageValidation(
    val memberId: Long,
    val ownerType: OwnerType,
    val pointAmount: Point,
  )
}
