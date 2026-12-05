package dev.teamuts.point.persistence.task.adapter

import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.port.persistence.ProcessingTaskUpdatePort
import dev.teamuts.point.persistence.task.entity.ProcessingTaskJpaEntity
import dev.teamuts.point.persistence.task.repository.ProcessingTaskRepository
import dev.teamuts.shared.data.PersistenceException
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.data.annotation.RequireEntityLock
import dev.teamuts.shared.domain.annotation.PersistenceAdapter
import org.springframework.data.repository.findByIdOrNull

@PersistenceAdapter
@AppTransactional
class ProcessingTaskUpdateAdapter(
  private val processingTaskRepository: ProcessingTaskRepository,
) : ProcessingTaskUpdatePort {

  @RequireEntityLock(entity = ProcessingTaskJpaEntity::class)
  override fun updateStatus(processingTask: ProcessingTask) {
    val entity =
      processingTaskRepository.findByIdOrNull(processingTask.id)
        ?: throw PersistenceException.notFound(processingTask)

    entity.updateStatus(processingTask.status)
  }
}
