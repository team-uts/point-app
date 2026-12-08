package dev.teamuts.point.persistence.task.repository.custom

import com.querydsl.jpa.impl.JPAQueryFactory
import dev.teamuts.point.persistence.common.constant.JpaConstants.APP_JPA_QUERY_FACTORY
import dev.teamuts.point.persistence.task.entity.ProcessingTaskJpaEntity
import dev.teamuts.point.persistence.task.entity.QProcessingTaskJpaEntity.processingTaskJpaEntity
import jakarta.persistence.LockModeType
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Repository

@Repository
class ProcessingTaskQueryRepositoryImpl(
  @Qualifier(APP_JPA_QUERY_FACTORY) private val jpaQueryFactory: JPAQueryFactory,
) : ProcessingTaskQueryRepository {
  override fun findByIdWithLockJoiningPaymentEvent(id: Long): ProcessingTaskJpaEntity? {
    return jpaQueryFactory
      .selectFrom(processingTaskJpaEntity)
      .innerJoin(processingTaskJpaEntity.paymentEvent)
      .fetchJoin()
      .where(processingTaskJpaEntity.id.eq(id))
      .setLockMode(LockModeType.PESSIMISTIC_WRITE)
      .fetchOne()
  }
}
