package dev.teamuts.point.domain.payment.port

import dev.teamuts.point.domain.payment.model.PaymentEvent

interface PaymentEventStorePort {
  fun store(event: PaymentEvent): PaymentEvent
}
