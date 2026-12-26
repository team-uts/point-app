package dev.teamuts.point.persistence.payment.mapper

import dev.teamuts.point.domain.payment.model.MsgQueueMetadata
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.persistence.payment.entity.PaymentEventJpaEntity
import org.springframework.stereotype.Component

@Component
class PaymentEventConverter {
  fun convertToJpaEntity(model: PaymentEvent): PaymentEventJpaEntity {
    return PaymentEventJpaEntity.of(model)
  }

  fun convertToDomainModel(entity: PaymentEventJpaEntity): PaymentEvent {
    return PaymentEvent.fromDatabase(
      id = entity.id,
      producerEventId = entity.producerEventId,
      msgQueueMetadata =
        MsgQueueMetadata.fromDatabase(
          topic = entity.topic,
          partition = entity.kafkaPartition,
          offset = entity.kafkaOffset,
          timestamp = entity.eventRecordAt,
        ),
      status = entity.status,
      type = entity.type,
      paymentId = entity.paymentId,
      memberId = entity.memberId,
      orderId = entity.orderId,
      extOrderNum = entity.extOrderNum,
      serviceType = entity.serviceType,
      paymentType = entity.paymentType,
      paymentStatus = entity.paymentStatus,
      payAmount = entity.payAmount,
      pointAmount = entity.pointAmount,
      currency = entity.currency,
      payMethodType = entity.payMethodType,
      extPayProvider = entity.extPayProvider,
      payCompletedAt = entity.payCompletedAt,
    )
  }
}
