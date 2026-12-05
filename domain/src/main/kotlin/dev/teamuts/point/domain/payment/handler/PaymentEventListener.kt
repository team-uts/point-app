package dev.teamuts.point.domain.payment.handler

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.facade.ProcessingTaskFacade
import org.springframework.context.event.EventListener
import org.springframework.scheduling.annotation.Async
import org.springframework.stereotype.Component

@Component
class PaymentEventListener(
  private val processingTaskFacade: ProcessingTaskFacade,
) {
  @Async
  @EventListener
  fun handlePaymentEvent(paymentEvent: PaymentEvent) {
    processingTaskFacade.executeTasksFromEvent(paymentEvent.id)
  }
}
