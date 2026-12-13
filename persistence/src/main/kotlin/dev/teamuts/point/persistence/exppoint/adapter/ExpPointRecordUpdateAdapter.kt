package dev.teamuts.point.persistence.exppoint.adapter

import dev.teamuts.point.domain.exppoint.model.ExpPointRecord
import dev.teamuts.point.domain.exppoint.port.ExpPointRecordUpdatePort
import dev.teamuts.point.persistence.exppoint.entity.ExpPointRecordJpaEntity
import dev.teamuts.point.persistence.exppoint.repository.ExpPointRecordRepository
import dev.teamuts.shared.data.PersistenceException
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.data.annotation.RequireEntityLock
import dev.teamuts.shared.domain.annotation.PersistenceAdapter
import org.springframework.data.repository.findByIdOrNull

@PersistenceAdapter
@AppTransactional
class ExpPointRecordUpdateAdapter(
  private val expPointRecordRepository: ExpPointRecordRepository,
) : ExpPointRecordUpdatePort {
  @RequireEntityLock(entity = ExpPointRecordJpaEntity::class)
  override fun updateRemainingAmount(expPointRecord: ExpPointRecord) {
    val entity =
      expPointRecordRepository.findByIdOrNull(expPointRecord.id)
        ?: throw PersistenceException.notFound(expPointRecord)

    entity.updateRemainingAmount(expPointRecord)
  }
}
