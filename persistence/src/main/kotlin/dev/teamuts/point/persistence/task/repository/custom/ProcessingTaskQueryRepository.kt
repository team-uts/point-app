package dev.teamuts.point.persistence.task.repository.custom

import dev.teamuts.point.persistence.task.entity.ProcessingTaskJpaEntity

interface ProcessingTaskQueryRepository {
  fun findByIdWithLockJoiningPaymentEvent(id: Long): ProcessingTaskJpaEntity?
}
