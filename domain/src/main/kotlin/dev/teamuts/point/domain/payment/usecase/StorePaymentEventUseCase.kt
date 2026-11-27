package dev.teamuts.point.domain.payment.usecase

import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.model.MsgQueueMetadata
import dev.teamuts.point.domain.payment.service.PaymentEventService
import dev.teamuts.shared.domain.annotation.UseCase

@UseCase
class StorePaymentEventUseCase(
  private val paymentEventService: PaymentEventService,
) {
  fun execute(message: PaymentEventMessage, qMetadata: MsgQueueMetadata) {
    // 1. find payment event by producerEventId (with kafkaOffset, if any)

    // 2. if not found, create new init payment event
    paymentEventService.createInitPaymentEvent(message = message, qMetadata = qMetadata)

    // 3. publish through application event to process the relevant point tasks
  }
}
