package dev.teamuts.point.domain.task.facade

import dev.teamuts.point.domain.payment.service.PaymentEventService
import dev.teamuts.point.domain.task.facade.generator.ProcessingTaskAggregator
import org.springframework.stereotype.Service

@Service
class ProcessingTaskFacade(
  private val paymentEventService: PaymentEventService,
  private val processingTaskAggregator: ProcessingTaskAggregator,
) {
  fun createInitAndExecuteTasksFromEvent(paymentEventId: Long) {
    // retrieve the payment event
    val paymentEvent = paymentEventService.getPaymentEvent(paymentEventId)

    // generate processing tasks from the payment event
    val processingTasks = processingTaskAggregator.generateTasks(paymentEvent)

    if (processingTasks.isEmpty) {
      // skip the payment event
      paymentEventService.skipPaymentEvent(paymentEvent)
      return
    }

    // process the processing tasks
  }
}
