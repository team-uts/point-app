package dev.teamuts.point.domain.exppoint.service

import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.point.domain.exppoint.model.ExpPointRecord
import dev.teamuts.point.domain.exppoint.model.ExpPointRecordMapping
import dev.teamuts.shared.domain.model.Point
import org.springframework.stereotype.Service

@Service
class ExpPointRecordMappingService {
  fun createNewMapping(
    expPointRecord: ExpPointRecord,
    pointTransaction: PointBalanceTransaction,
    point: Point,
  ): ExpPointRecordMapping {
    return ExpPointRecordMapping.newMapping(
      expPointRecord = expPointRecord,
      pointTransaction = pointTransaction,
      point = point,
    )
  }
}
