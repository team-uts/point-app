package dev.teamuts.point.persistence.task.mapper

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.persistence.payment.entity.PaymentEventJpaEntity
import dev.teamuts.point.persistence.task.entity.ProcessingTaskJpaEntity
import org.springframework.stereotype.Component

@Component
class ProcessingTaskConverter {
  fun convertToJpaEntity(
    model: ProcessingTask,
    paymentEvent: PaymentEventJpaEntity,
  ): ProcessingTaskJpaEntity {
    return ProcessingTaskJpaEntity.newEntity(
      model = model,
      paymentEvent = paymentEvent,
    )
  }

  fun convertToDomainModel(entity: ProcessingTaskJpaEntity): ProcessingTask {
    return ProcessingTask.fromDatabase(
      id = entity.id,
      status = entity.status,
      type = entity.type,
      startedAt = entity.startedAt,
    )
  }

  fun convertToDomainModelWithAssociations(
    entity: ProcessingTaskJpaEntity,
    paymentEvent: PaymentEvent,
  ): ProcessingTask {
    return ProcessingTask.fromDatabaseWithAssociations(
      id = entity.id,
      status = entity.status,
      type = entity.type,
      startedAt = entity.startedAt,
      paymentEvent = paymentEvent,
      pointEarning = null,
    )
  }
}
