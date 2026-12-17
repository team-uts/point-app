package dev.teamuts.point.domain.exppoint.port

import dev.teamuts.point.domain.exppoint.model.ExpPointRecordMapping

interface ExpPointRecordMappingStorePort {
  fun store(expPointRecordMapping: ExpPointRecordMapping): ExpPointRecordMapping
}
