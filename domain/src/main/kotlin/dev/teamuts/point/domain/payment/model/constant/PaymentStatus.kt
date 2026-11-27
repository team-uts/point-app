package dev.teamuts.point.domain.payment.model.constant

import javax.naming.OperationNotSupportedException

enum class PaymentStatus(
  private val eventType: PaymentEventType? = null,
) {
  PROCESSING,
  PENDING,
  COMPLETED(eventType = PaymentEventType.PAYMENT_COMPLETED),
  FAILED,
  CANCELED,
  REFUNDED(eventType = PaymentEventType.PAYMENT_REFUNDED);

  // TODO: exception > not retryable exception
  fun getEventType(): PaymentEventType {
    return eventType
      ?: throw OperationNotSupportedException(
        "PaymentStatus $this does not have an associated PaymentEventType",
      )
  }
}
