package dev.teamuts.point.domain.point.dto

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.payment.model.PaymentData

class PointCommand {
  data class RedeemPoints(
    val memberId: Long,
    val ownerType: OwnerType,
    val payment: PaymentData,
  )
}
