package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.model.ProcessingTasks
import org.springframework.stereotype.Service

@Service
class ProcessingTaskAggregator(
  private val processingTaskGeneratorProvider: ProcessingTaskGeneratorProvider,
) {
  fun generateTasks(paymentEvent: PaymentEvent): ProcessingTasks {
    val tasks =
      processingTaskGeneratorProvider.getInstances(paymentEvent.type).mapNotNull {
        it.generateTaskOrPass(paymentEvent)
      }

    return ProcessingTasks.ofOrEmpty(tasks)
  }
}
