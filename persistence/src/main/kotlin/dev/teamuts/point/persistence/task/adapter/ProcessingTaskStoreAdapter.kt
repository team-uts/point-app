package dev.teamuts.point.persistence.task.adapter

import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.port.persistence.ProcessingTaskStorePort
import dev.teamuts.point.persistence.common.annotation.PersistenceAdapter
import dev.teamuts.point.persistence.task.mapper.ProcessingTaskConverter
import dev.teamuts.point.persistence.task.repository.ProcessingTaskRepository
import dev.teamuts.shared.data.annotation.AppTransactional

@PersistenceAdapter
@AppTransactional
class ProcessingTaskStoreAdapter(
  private val processingTaskRepository: ProcessingTaskRepository,
  private val processingTaskConverter: ProcessingTaskConverter,
) : ProcessingTaskStorePort {
  override fun store(processingTask: ProcessingTask): ProcessingTask {
    val entity = processingTaskConverter.convertToJpaEntity(processingTask)

    val savedEntity = processingTaskRepository.save(entity)

    return processingTaskConverter.convertToDomainModel(savedEntity)
  }
}
