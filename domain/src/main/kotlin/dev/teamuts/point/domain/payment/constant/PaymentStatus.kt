package dev.teamuts.point.domain.payment.constant

import dev.teamuts.point.domain.payment.error.InvalidEventException

enum class PaymentStatus(
  private val eventType: PaymentEventType? = null,
) {
  PROCESSING,
  PENDING,
  COMPLETED(eventType = PaymentEventType.PAYMENT_COMPLETED),
  FAILED,
  CANCELED,
  REFUNDED(eventType = PaymentEventType.PAYMENT_REFUNDED);

  companion object {
    fun fromRaw(str: String): PaymentStatus {
      return entries.find { it.name == str }
        ?: throw InvalidEventException("Invalid PaymentStatus: $str")
    }
  }

  fun getEventType(): PaymentEventType {
    return eventType
      ?: throw InvalidEventException(
        "PaymentStatus $this does not have an associated PaymentEventType",
      )
  }
}
