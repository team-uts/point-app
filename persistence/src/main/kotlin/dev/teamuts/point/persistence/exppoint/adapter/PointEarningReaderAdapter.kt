package dev.teamuts.point.persistence.exppoint.adapter

import dev.teamuts.point.domain.exppoint.model.PointEarning
import dev.teamuts.point.domain.exppoint.port.PointEarningReaderPort
import dev.teamuts.point.persistence.exppoint.mapper.PointEarningConverter
import dev.teamuts.point.persistence.exppoint.repository.PointEarningRepository
import dev.teamuts.shared.data.PersistenceErrorCode
import dev.teamuts.shared.data.PersistenceException
import dev.teamuts.shared.domain.annotation.PersistenceAdapter

@PersistenceAdapter
class PointEarningReaderAdapter(
  private val pointEarningRepository: PointEarningRepository,
  private val pointEarningConverter: PointEarningConverter,
) : PointEarningReaderPort {
  override fun retrieveByProcessingTaskId(processingTaskId: Long): PointEarning {
    val entity =
      pointEarningRepository.findByProcessingTaskId(processingTaskId)
        ?: throw PersistenceException.of(
          PersistenceErrorCode.NOT_FOUND,
          "PointEarning not found for processingTaskId: $processingTaskId",
        )

    return pointEarningConverter.convertToDomainModel(entity)
  }
}
