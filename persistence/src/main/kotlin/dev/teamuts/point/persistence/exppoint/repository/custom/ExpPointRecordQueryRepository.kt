package dev.teamuts.point.persistence.exppoint.repository.custom

import dev.teamuts.point.persistence.exppoint.entity.ExpPointRecordJpaEntity
import java.time.ZonedDateTime

interface ExpPointRecordQueryRepository {
  fun findAllUsableRecordIdsByBalanceId(balanceId: Long, usedAt: ZonedDateTime): List<Long>

  fun findAllByIdsWithLock(ids: List<Long>): List<ExpPointRecordJpaEntity>
}
