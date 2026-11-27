package dev.teamuts.point.domain.payment.service

import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.model.MsgQueueMetadata
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.payment.port.PaymentEventStorePort
import org.springframework.stereotype.Service

@Service
class PaymentEventService(
  private val paymentEventStorePort: PaymentEventStorePort,
) {
  fun createInitPaymentEvent(
    message: PaymentEventMessage,
    qMetadata: MsgQueueMetadata,
  ): PaymentEvent {
    val initEvent = PaymentEvent.init(message = message, qMetadata = qMetadata)

    return paymentEventStorePort.store(initEvent)
  }
}
