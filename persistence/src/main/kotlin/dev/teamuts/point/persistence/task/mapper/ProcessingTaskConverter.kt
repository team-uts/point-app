package dev.teamuts.point.persistence.task.mapper

import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.persistence.task.entity.ProcessingTaskJpaEntity
import org.springframework.stereotype.Component

@Component
class ProcessingTaskConverter {
  fun convertToJpaEntity(model: ProcessingTask): ProcessingTaskJpaEntity {
    return ProcessingTaskJpaEntity.newEntity(model)
  }

  fun convertToDomainModel(entity: ProcessingTaskJpaEntity): ProcessingTask {
    return ProcessingTask.fromDatabase(
      id = entity.id,
      status = entity.status,
      type = entity.type,
      startedAt = entity.startedAt,
    )
  }
}
