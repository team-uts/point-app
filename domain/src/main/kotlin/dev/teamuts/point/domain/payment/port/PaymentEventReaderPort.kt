package dev.teamuts.point.domain.payment.port

import dev.teamuts.point.domain.payment.model.PaymentEvent

interface PaymentEventReaderPort {
  fun retrieveById(id: Long): PaymentEvent

  fun retrieveOrNullByProducerEventId(producerEventId: Long): PaymentEvent?
}
