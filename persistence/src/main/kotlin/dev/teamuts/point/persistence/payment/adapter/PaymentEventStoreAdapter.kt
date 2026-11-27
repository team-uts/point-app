package dev.teamuts.point.persistence.payment.adapter

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.payment.port.PaymentEventStorePort
import dev.teamuts.point.persistence.common.annotation.PersistenceAdapter
import dev.teamuts.shared.data.annotation.AppTransactional

@PersistenceAdapter
@AppTransactional
class PaymentEventStoreAdapter : PaymentEventStorePort {
  override fun store(event: PaymentEvent): PaymentEvent {
    TODO("Not yet implemented")
  }
}
