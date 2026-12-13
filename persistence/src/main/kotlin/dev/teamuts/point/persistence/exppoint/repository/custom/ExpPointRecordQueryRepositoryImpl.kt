package dev.teamuts.point.persistence.exppoint.repository.custom

import com.querydsl.jpa.impl.JPAQueryFactory
import dev.teamuts.point.domain.exppoint.constant.ExpPointRecordStatus
import dev.teamuts.point.persistence.common.constant.JpaConstants.APP_JPA_QUERY_FACTORY
import dev.teamuts.point.persistence.exppoint.entity.ExpPointRecordJpaEntity
import dev.teamuts.point.persistence.exppoint.entity.QExpPointRecordJpaEntity.expPointRecordJpaEntity
import jakarta.persistence.LockModeType
import java.time.ZonedDateTime
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Repository

@Repository
class ExpPointRecordQueryRepositoryImpl(
  @Qualifier(APP_JPA_QUERY_FACTORY) private val jpaQueryFactory: JPAQueryFactory,
) : ExpPointRecordQueryRepository {
  override fun findAllUsableRecordIdsByBalanceId(
    balanceId: Long,
    usedAt: ZonedDateTime,
  ): List<Long> {
    return jpaQueryFactory
      .select(expPointRecordJpaEntity.id)
      .from(expPointRecordJpaEntity)
      .where(
        expPointRecordJpaEntity.balance.id
          .eq(balanceId)
          .and(expPointRecordJpaEntity.status.eq(ExpPointRecordStatus.ACTIVE))
          .and(expPointRecordJpaEntity.expiresAt.gt(usedAt)),
      )
      .fetch()
  }

  override fun findAllByIdsWithLock(ids: List<Long>): List<ExpPointRecordJpaEntity> {
    return jpaQueryFactory
      .select(expPointRecordJpaEntity)
      .from(expPointRecordJpaEntity)
      .where(expPointRecordJpaEntity.id.`in`(ids))
      .orderBy(expPointRecordJpaEntity.id.asc())
      .setLockMode(LockModeType.PESSIMISTIC_WRITE)
      .fetch()
  }
}
