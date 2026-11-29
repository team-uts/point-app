package dev.teamuts.point.persistence.task.repository

import dev.teamuts.point.persistence.task.entity.ProcessingTaskJpaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface ProcessingTaskRepository : JpaRepository<ProcessingTaskJpaEntity, Long> {
  fun findByPaymentEventId(paymentEventId: Long): ProcessingTaskJpaEntity?
}
