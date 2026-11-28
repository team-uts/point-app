package dev.teamuts.point.domain.payment.message

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import dev.teamuts.point.domain.payment.model.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.constant.PaymentStatus
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.event.BaseEventMessage
import java.math.BigDecimal

@JsonIgnoreProperties("payMethodId")
class PaymentEventMessage(
  identifier: Long,
  val paymentId: Long,
  val memberId: Long,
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
) : BaseEventMessage(identifier) {
  fun getEventType(): PaymentEventType {
    return paymentStatus.getEventType()
  }
}
