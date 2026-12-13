package dev.teamuts.point.app.api.dto

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.payment.constant.PaymentStatus
import dev.teamuts.shared.domain.constant.Currency
import java.math.BigDecimal
import java.time.ZonedDateTime

data class PointRedeemRequest(
  val memberId: Long,
  val ownerType: OwnerType,
  val payTransactionId: String?,
  val paymentId: Long,
  val orderId: Long,
  val extOrderNum: String,
  val serviceType: String,
  val paymentType: String,
  val paymentStatus: PaymentStatus,
  val payAmount: BigDecimal,
  val pointAmount: BigDecimal,
  val currency: Currency,
  val payMethodType: String,
  val pgProvider: String,
  val pgCompletedAt: ZonedDateTime?,
) {}
