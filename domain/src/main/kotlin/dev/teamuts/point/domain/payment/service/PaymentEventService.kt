package dev.teamuts.point.domain.payment.service

import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.model.MsgQueueMetadata
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.payment.port.PaymentEventReaderPort
import dev.teamuts.point.domain.payment.port.PaymentEventStorePort
import dev.teamuts.shared.data.annotation.AppTransactional
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Propagation

@Service
class PaymentEventService(
  private val paymentEventReaderPort: PaymentEventReaderPort,
  private val paymentEventStorePort: PaymentEventStorePort,
) {
  /** process in a new transaction to create new one regardless of the outer operations. */
  @AppTransactional(propagation = Propagation.REQUIRES_NEW)
  fun getPaymentEventOrCreateInit(
    message: PaymentEventMessage,
    qMetadata: MsgQueueMetadata,
  ): PaymentEvent {
    // find by producerEventId (identifier)
    return paymentEventReaderPort.retrieveOrNullByProducerEventId(
      producerEventId = message.identifier,
    )
      ?: paymentEventStorePort.store(
        event = PaymentEvent.init(message = message, qMetadata = qMetadata),
      )
  }
}
