package dev.teamuts.point.domain.payment.port

import dev.teamuts.point.domain.payment.model.PaymentEvent

interface PaymentEventUpdatePort {
  fun updateStatus(paymentEvent: PaymentEvent)
}
