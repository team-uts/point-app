package dev.teamuts.point.domain.exppoint.service

import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.point.domain.exppoint.model.ExpPointRecord
import dev.teamuts.point.domain.exppoint.model.ExpPointRecordMapping
import dev.teamuts.point.domain.exppoint.port.ExpPointRecordMappingStorePort
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.model.Point
import org.springframework.stereotype.Service

@Service
class ExpPointRecordMappingService(
  private val expPointRecordMappingStorePort: ExpPointRecordMappingStorePort,
) {
  @AppTransactional
  fun createNewMapping(
    expPointRecord: ExpPointRecord,
    pointTransaction: PointBalanceTransaction,
    point: Point,
  ): ExpPointRecordMapping {
    val newMapping =
      ExpPointRecordMapping.newMapping(
        expPointRecord = expPointRecord,
        pointTransaction = pointTransaction,
        point = point,
      )

    return expPointRecordMappingStorePort.store(newMapping)
  }
}
