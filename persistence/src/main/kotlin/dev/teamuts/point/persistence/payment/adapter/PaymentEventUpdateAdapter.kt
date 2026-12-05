package dev.teamuts.point.persistence.payment.adapter

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.payment.port.PaymentEventUpdatePort
import dev.teamuts.point.persistence.payment.repository.PaymentEventRepository
import dev.teamuts.shared.data.PersistenceException
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.annotation.PersistenceAdapter
import org.springframework.data.repository.findByIdOrNull

@PersistenceAdapter
@AppTransactional
class PaymentEventUpdateAdapter(
  private val paymentEventRepository: PaymentEventRepository,
) : PaymentEventUpdatePort {
  override fun updateStatus(paymentEvent: PaymentEvent) {
    val entity =
      paymentEventRepository.findByIdOrNull(paymentEvent.id)
        ?: throw PersistenceException.notFound(paymentEvent)

    entity.updateStatus(paymentEvent.status)
  }
}
