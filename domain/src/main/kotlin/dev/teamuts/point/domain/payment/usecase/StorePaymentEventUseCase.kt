package dev.teamuts.point.domain.payment.usecase

import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.model.MsgQueueMetadata
import dev.teamuts.point.domain.payment.service.PaymentEventService
import dev.teamuts.shared.domain.annotation.UseCase
import org.springframework.context.ApplicationEventPublisher

@UseCase
class StorePaymentEventUseCase(
  private val paymentEventService: PaymentEventService,
  private val appEventPublisher: ApplicationEventPublisher,
) {
  fun execute(message: PaymentEventMessage, qMetadata: MsgQueueMetadata) {
    // 1. find payment event by producerEventId (with kafkaOffset, if any).
    // if not found, create new init payment event.
    val paymentEvent =
      paymentEventService.getPaymentEventOrCreateInit(message = message, qMetadata = qMetadata)

    // 2. publish through application event to process the relevant point tasks
    appEventPublisher.publishEvent(paymentEvent)
  }
}
