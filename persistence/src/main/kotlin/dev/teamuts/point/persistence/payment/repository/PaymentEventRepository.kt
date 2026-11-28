package dev.teamuts.point.persistence.payment.repository

import dev.teamuts.point.persistence.payment.entity.PaymentEventJpaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface PaymentEventRepository : JpaRepository<PaymentEventJpaEntity, Long> {
  fun findByProducerEventId(producerEventId: Long): PaymentEventJpaEntity?
}
