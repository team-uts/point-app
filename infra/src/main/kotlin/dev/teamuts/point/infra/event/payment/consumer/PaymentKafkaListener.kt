package dev.teamuts.point.infra.event.payment.consumer

import dev.teamuts.point.domain.payment.facade.PaymentEventProcessor
import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.point.domain.payment.message.PaymentRefundEventMessage
import dev.teamuts.point.domain.payment.model.MsgQueueMetadata
import org.springframework.kafka.annotation.KafkaListener
import org.springframework.kafka.listener.adapter.ConsumerRecordMetadata
import org.springframework.messaging.handler.annotation.Payload
import org.springframework.stereotype.Component

@Component
class PaymentKafkaListener(
  private val paymentEventProcessor: PaymentEventProcessor,
) {
  @KafkaListener(topics = ["payment-pay-completed"], groupId = "payment-group")
  fun consumePaymentEvent(
    @Payload message: PaymentEventMessage,
    metadata: ConsumerRecordMetadata,
  ) {
    // store payment event first
    paymentEventProcessor.processEventMessage(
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

  @KafkaListener(topics = ["payment-pay-refunded"], groupId = "payment-group")
  fun consumePaymentRefundEvent(
    @Payload message: PaymentRefundEventMessage,
    metadata: ConsumerRecordMetadata,
  ) {
    TODO("Not yet implemented")
  }
}
