package dev.teamuts.point.domain.payment.facade

import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.model.MsgQueueMetadata
import dev.teamuts.point.domain.payment.service.PaymentEventService
import dev.teamuts.shared.domain.annotation.UseCase
import org.springframework.context.ApplicationEventPublisher

@UseCase
class PaymentEventProcessor(
  private val paymentEventService: PaymentEventService,
  private val appEventPublisher: ApplicationEventPublisher,
) {
  fun processEventMessage(message: PaymentEventMessage, qMetadata: MsgQueueMetadata) {
    // 1. find payment event by producerEventId (with kafkaOffset, if any).
    val paymentEvent =
      paymentEventService.getPaymentEventOrNull(message = message, qMetadata = qMetadata)

    // 1-1. if payment event already exists, skip the processing.
    if (paymentEvent != null) {
      return
    }

    // 2. create new init payment event.
    val initPaymentEvent =
      paymentEventService.createInitPaymentEvent(message = message, qMetadata = qMetadata)

    // 3. publish through application event to process the relevant point tasks
    appEventPublisher.publishEvent(initPaymentEvent.id)
  }
}
