package dev.teamuts.point.domain.payment.model

import dev.teamuts.point.domain.payment.constant.PaymentStatus
import dev.teamuts.shared.domain.model.Money
import dev.teamuts.shared.domain.model.Point
import java.time.ZonedDateTime

class PaymentData(
  override val paymentId: Long,
  override val memberId: Long,
  override val orderId: Long,
  override val refundId: Long?,
  override val extOrderNum: String,
  override val serviceType: String,
  override val paymentType: String,
  override val paymentStatus: PaymentStatus,
  override val payAmount: Money,
  override val pointAmount: Point,
  override val payMethodType: String,
  override val pgProvider: String,
  override val pgCompletedAt: ZonedDateTime?,
) : PaymentDetails
