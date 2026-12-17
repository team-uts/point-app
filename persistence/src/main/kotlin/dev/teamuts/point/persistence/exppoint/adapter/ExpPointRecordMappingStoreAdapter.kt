package dev.teamuts.point.persistence.exppoint.adapter

import dev.teamuts.point.domain.exppoint.model.ExpPointRecordMapping
import dev.teamuts.point.domain.exppoint.port.ExpPointRecordMappingStorePort
import dev.teamuts.point.persistence.balance.repository.PointBalanceTransactionRepository
import dev.teamuts.point.persistence.exppoint.mapper.ExpPointRecordMappingConverter
import dev.teamuts.point.persistence.exppoint.repository.ExpPointRecordMappingRepository
import dev.teamuts.point.persistence.exppoint.repository.ExpPointRecordRepository
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.annotation.PersistenceAdapter

@PersistenceAdapter
@AppTransactional
class ExpPointRecordMappingStoreAdapter(
  private val pointBalanceTransactionRepository: PointBalanceTransactionRepository,
  private val expPointRecordRepository: ExpPointRecordRepository,
  private val expPointRecordMappingRepository: ExpPointRecordMappingRepository,
  private val expPointRecordMappingConverter: ExpPointRecordMappingConverter,
) : ExpPointRecordMappingStorePort {
  override fun store(expPointRecordMapping: ExpPointRecordMapping): ExpPointRecordMapping {
    val pointBalanceEntity =
      pointBalanceTransactionRepository.getReferenceById(expPointRecordMapping.pointTransactionId)

    val expPointRecordEntity =
      expPointRecordRepository.getReferenceById(expPointRecordMapping.expPointRecordId)

    val entity =
      expPointRecordMappingConverter.convertToJpaEntity(
        model = expPointRecordMapping,
        pointTransaction = pointBalanceEntity,
        expPointRecord = expPointRecordEntity,
      )

    return expPointRecordMappingRepository.save(entity).let {
      expPointRecordMappingConverter.convertToDomainModel(it)
    }
  }
}
