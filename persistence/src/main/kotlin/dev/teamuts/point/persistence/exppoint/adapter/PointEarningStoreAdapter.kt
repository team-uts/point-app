package dev.teamuts.point.persistence.exppoint.adapter

import dev.teamuts.point.domain.exppoint.model.PointEarning
import dev.teamuts.point.domain.exppoint.port.PointEarningStorePort
import dev.teamuts.point.persistence.exppoint.mapper.PointEarningConverter
import dev.teamuts.point.persistence.exppoint.repository.PointEarningRepository
import dev.teamuts.point.persistence.task.repository.ProcessingTaskRepository
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.annotation.PersistenceAdapter

@PersistenceAdapter
@AppTransactional
class PointEarningStoreAdapter(
  private val pointEarningRepository: PointEarningRepository,
  private val processingTaskRepository: ProcessingTaskRepository,
  private val pointEarningConverter: PointEarningConverter,
) : PointEarningStorePort {
  override fun store(pointEarning: PointEarning): PointEarning {
    val processingTask = processingTaskRepository.getReferenceById(pointEarning.processingTaskId)

    val entity = pointEarningConverter.convertToJpaEntity(pointEarning, processingTask)

    val savedEntity = pointEarningRepository.save(entity)

    return pointEarningConverter.convertToDomainModel(savedEntity)
  }
}
