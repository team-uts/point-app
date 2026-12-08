package dev.teamuts.point.persistence.task.repository

import dev.teamuts.point.persistence.task.entity.ProcessingTaskJpaEntity
import dev.teamuts.point.persistence.task.repository.custom.ProcessingTaskQueryRepository
import jakarta.persistence.LockModeType
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Lock

interface ProcessingTaskRepository :
  JpaRepository<ProcessingTaskJpaEntity, Long>, ProcessingTaskQueryRepository {
  fun findByPaymentEventId(paymentEventId: Long): ProcessingTaskJpaEntity?

  @Lock(LockModeType.PESSIMISTIC_WRITE) fun findLockById(id: Long): ProcessingTaskJpaEntity?
}
