package dev.teamuts.point.persistence.payment.adapter

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.payment.port.PaymentEventStorePort
import dev.teamuts.point.persistence.common.annotation.PersistenceAdapter
import dev.teamuts.point.persistence.payment.mapper.PaymentEventConverter
import dev.teamuts.point.persistence.payment.repository.PaymentEventRepository
import dev.teamuts.shared.data.annotation.AppTransactional

@PersistenceAdapter
@AppTransactional
class PaymentEventStoreAdapter(
  private val paymentEventRepository: PaymentEventRepository,
  private val paymentEventConverter: PaymentEventConverter,
) : PaymentEventStorePort {
  override fun store(event: PaymentEvent): PaymentEvent {
    val entity = paymentEventConverter.convertToJpaEntity(event)

    val savedEntity = paymentEventRepository.save(entity)

    return paymentEventConverter.convertToDomainModel(savedEntity)
  }
}
