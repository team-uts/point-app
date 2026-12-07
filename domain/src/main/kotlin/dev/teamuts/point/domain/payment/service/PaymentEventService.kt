package dev.teamuts.point.domain.payment.service

import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.model.MsgQueueMetadata
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.payment.port.PaymentEventReaderPort
import dev.teamuts.point.domain.payment.port.PaymentEventStorePort
import dev.teamuts.point.domain.payment.port.PaymentEventUpdatePort
import dev.teamuts.shared.data.annotation.AppTransactional
import org.springframework.stereotype.Service

@Service
class PaymentEventService(
  private val paymentEventReaderPort: PaymentEventReaderPort,
  private val paymentEventStorePort: PaymentEventStorePort,
  private val paymentEventUpdatePort: PaymentEventUpdatePort,
) {
  /** process in a new transaction to create new one regardless of the outer operations. */
  fun getPaymentEventOrNull(message: PaymentEventMessage): PaymentEvent? {
    // find by producerEventId (identifier)
    return paymentEventReaderPort.retrieveOrNullByProducerEventId(
      producerEventId = message.identifier,
    )
  }

  @AppTransactional
  fun createInitPaymentEvent(
    message: PaymentEventMessage,
    qMetadata: MsgQueueMetadata,
  ): PaymentEvent {
    return paymentEventStorePort.store(
      event = PaymentEvent.init(message = message, qMetadata = qMetadata),
    )
  }

  fun getPaymentEvent(id: Long): PaymentEvent {
    return paymentEventReaderPort.retrieveById(id)
  }

  @AppTransactional
  fun skipPaymentEvent(paymentEvent: PaymentEvent) {
    paymentEvent.skipped()
    paymentEventUpdatePort.updateStatus(paymentEvent)
  }

  @AppTransactional
  fun markTaskStored(paymentEvent: PaymentEvent) {
    paymentEvent.taskStored()
    paymentEventUpdatePort.updateStatus(paymentEvent)
  }

  @AppTransactional
  fun failPaymentEvent(paymentEvent: PaymentEvent) {
    paymentEvent.failed()
    paymentEventUpdatePort.updateStatus(paymentEvent)
  }

  @AppTransactional
  fun completePaymentEvent(paymentEvent: PaymentEvent) {
    paymentEvent.completed()
    paymentEventUpdatePort.updateStatus(paymentEvent)
  }
}
