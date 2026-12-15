package dev.teamuts.point.domain.point.dto

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.payment.dto.PaymentData
import java.time.ZonedDateTime

class PointCommand {
  data class RedeemPoints(
    val memberId: Long,
    val ownerType: OwnerType,
    val payment: PaymentData,
    val pgTransactedAt: ZonedDateTime,
  ) {
    data class Payment(
      val paymentId: Long,
    )
  }
}
