package dev.teamuts.point.domain.payment.model

import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.model.constant.PaymentEventStatus
import dev.teamuts.point.domain.payment.model.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.constant.PaymentStatus
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import java.math.BigDecimal

@DomainModel
class PaymentEvent
private constructor(
  id: Long = 0L,
  val producerEventId: Long,
  val msgQueueMetadata: MsgQueueMetadata,
  val status: PaymentEventStatus,
  val type: PaymentEventType,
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
) : BaseIdentifiableModel<Long>(id) {
  companion object {
    fun init(message: PaymentEventMessage, qMetadata: MsgQueueMetadata): PaymentEvent {
      return PaymentEvent(
        producerEventId = message.identifier,
        status = PaymentEventStatus.INIT,
        type = message.getEventType(),
        msgQueueMetadata = qMetadata,
        paymentId = message.paymentId,
        memberId = message.memberId,
        orderId = message.orderId,
        extOrderNum = message.extOrderNum,
        serviceType = message.serviceType,
        paymentType = message.paymentType,
        paymentStatus = message.paymentStatus,
        payAmount = message.payAmount,
        pointAmount = message.pointAmount,
        currency = message.currency,
        payMethodType = message.payMethodType,
        pgProvider = message.pgProvider,
      )
    }
  }
}
