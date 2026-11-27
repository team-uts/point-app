package dev.teamuts.point.infra.event.payment.consumer

import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.model.MsgQueueMetadata
import dev.teamuts.point.domain.payment.usecase.StorePaymentEventUseCase
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.listener.adapter.ConsumerRecordMetadata
import org.springframework.messaging.handler.annotation.Payload
import org.springframework.stereotype.Component

@Component
class PaymentKafkaListener(
  private val storePaymentEventUseCase: StorePaymentEventUseCase,
) {
  @KafkaListener(topics = ["payment-order-pay"], groupId = "payment-group")
  fun listen(
    @Payload message: PaymentEventMessage,
    metadata: ConsumerRecordMetadata,
  ) {
    // store payment event first
    storePaymentEventUseCase.execute(
      message = message,
      qMetadata =
        MsgQueueMetadata.fromKafka(
          topic = metadata.topic(),
          partition = metadata.partition(),
          offset = metadata.offset(),
          timestamp = metadata.timestamp(),
        ),
    )
  }
}
