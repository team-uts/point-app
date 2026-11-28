package dev.teamuts.point.domain.payment.model

import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.model.constant.PaymentEventStatus
import dev.teamuts.point.domain.payment.model.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.constant.PaymentStatus
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import java.math.BigDecimal

@DomainModel
class PaymentEvent
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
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
) : BaseIdentifiableModel<Long>(id, sourceType) {
  companion object {
    fun init(message: PaymentEventMessage, qMetadata: MsgQueueMetadata): PaymentEvent {
      return PaymentEvent(
        sourceType = ModelSourceType.LOGIC,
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

    fun fromDatabase(
      id: Long,
      producerEventId: Long,
      msgQueueMetadata: MsgQueueMetadata,
      status: PaymentEventStatus,
      type: PaymentEventType,
      paymentId: Long,
      memberId: Long,
      orderId: Long,
      extOrderNum: String,
      serviceType: String,
      paymentType: String,
      paymentStatus: PaymentStatus,
      payAmount: BigDecimal,
      pointAmount: BigDecimal,
      currency: Currency,
      payMethodType: String,
      pgProvider: String,
    ): PaymentEvent {
      return PaymentEvent(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        producerEventId = producerEventId,
        msgQueueMetadata = msgQueueMetadata,
        status = status,
        type = type,
        paymentId = paymentId,
        memberId = memberId,
        orderId = orderId,
        extOrderNum = extOrderNum,
        serviceType = serviceType,
        paymentType = paymentType,
        paymentStatus = paymentStatus,
        payAmount = payAmount,
        pointAmount = pointAmount,
        currency = currency,
        payMethodType = payMethodType,
        pgProvider = pgProvider,
      )
    }
  }
}
