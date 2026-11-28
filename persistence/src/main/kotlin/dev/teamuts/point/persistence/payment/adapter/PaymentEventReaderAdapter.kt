package dev.teamuts.point.persistence.payment.adapter

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.payment.port.PaymentEventReaderPort
import dev.teamuts.point.persistence.common.annotation.PersistenceAdapter
import dev.teamuts.point.persistence.payment.mapper.PaymentEventConverter
import dev.teamuts.point.persistence.payment.repository.PaymentEventRepository

@PersistenceAdapter
class PaymentEventReaderAdapter(
  private val paymentEventRepository: PaymentEventRepository,
  private val paymentEventConverter: PaymentEventConverter,
) : PaymentEventReaderPort {
  override fun retrieveOrNullByProducerEventId(producerEventId: Long): PaymentEvent? {
    return paymentEventRepository.findByProducerEventId(producerEventId)?.let { entity ->
      paymentEventConverter.convertToDomainModel(entity)
    }
  }
}
