package dev.teamuts.point.domain.exppoint.port

import dev.teamuts.point.domain.exppoint.model.ExpPointRecord

interface ExpPointRecordUpdatePort {
  fun updateRemainingAmount(expPointRecord: ExpPointRecord)
}
