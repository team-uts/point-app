package dev.teamuts.point.domain.payment.message

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.constant.PaymentStatus
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.event.BaseEventMessage
import java.math.BigDecimal
import java.time.ZonedDateTime

class PaymentEventMessage(
  identifier: Long,
  val paymentId: Long,
  val memberId: Long,
  val orderId: Long,
  val extOrderNum: String,
  val serviceType: String,
  val paymentType: String,
  val paymentStatus: String,
  val payAmount: BigDecimal,
  val pointAmount: BigDecimal,
  val currency: Currency,
  val payMethodType: String,
  val extPayProvider: String,
  val payCompletedAt: ZonedDateTime?,
) : BaseEventMessage(identifier) {
  fun resolvePaymentStatus(): PaymentStatus {
    return PaymentStatus.fromRaw(paymentStatus)
  }

  fun resolveEventType(): PaymentEventType {
    return resolvePaymentStatus().getEventType()
  }
}
