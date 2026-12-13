package dev.teamuts.point.domain.exppoint.port

import dev.teamuts.point.domain.exppoint.model.ExpPointRecord
import java.time.ZonedDateTime

interface ExpPointRecordReaderPort {
  fun retrieveAllUsableRecordsByBalanceIdWithLock(
    balanceId: Long,
    usedAt: ZonedDateTime,
  ): List<ExpPointRecord>
}
