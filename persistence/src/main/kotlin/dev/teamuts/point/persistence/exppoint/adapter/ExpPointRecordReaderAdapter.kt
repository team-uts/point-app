package dev.teamuts.point.persistence.exppoint.adapter

import dev.teamuts.point.domain.exppoint.model.ExpPointRecords
import dev.teamuts.point.domain.exppoint.port.ExpPointRecordReaderPort
import dev.teamuts.point.persistence.exppoint.mapper.ExpPointRecordConverter
import dev.teamuts.point.persistence.exppoint.repository.ExpPointRecordRepository
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.annotation.PersistenceAdapter
import java.time.ZonedDateTime

@PersistenceAdapter
class ExpPointRecordReaderAdapter(
  private val expPointRecordRepository: ExpPointRecordRepository,
  private val expPointRecordConverter: ExpPointRecordConverter,
) : ExpPointRecordReaderPort {
  @AppTransactional
  override fun retrieveAllUsableRecordsByBalanceIdWithLock(
    balanceId: Long,
    usedAt: ZonedDateTime,
  ): ExpPointRecords {
    val usableRecordIds =
      expPointRecordRepository.findAllUsableRecordIdsByBalanceId(
        balanceId = balanceId,
        usedAt = usedAt,
      )

    return ExpPointRecords.ofOrEmpty(
      records =
        expPointRecordRepository.findAllByIdsWithLock(usableRecordIds).map { entity ->
          expPointRecordConverter.convertToDomainModel(entity)
        },
    )
  }
}
