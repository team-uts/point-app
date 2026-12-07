package dev.teamuts.point.domain.task.facade

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.payment.service.PaymentEventService
import dev.teamuts.point.domain.task.facade.generator.ProcessingTaskGeneratorProvider
import dev.teamuts.point.domain.task.facade.processor.ProcessingTaskProcessorProvider
import dev.teamuts.point.domain.task.model.ProcessingTasks
import dev.teamuts.shared.error.exception.SystemException
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.stereotype.Service

private val log = KotlinLogging.logger {}

@Service
class ProcessingTaskFacade(
  private val paymentEventService: PaymentEventService,
  private val processingTaskGeneratorProvider: ProcessingTaskGeneratorProvider,
  private val processingTaskProcessorProvider: ProcessingTaskProcessorProvider,
) {
  fun executeTasksFromEvent(paymentEventId: Long) {
    // retrieve the payment event
    val paymentEvent = paymentEventService.getPaymentEvent(paymentEventId)

    try {
      // ** GENERATE PROCESSING TASKS **
      // generate processing tasks from the payment event
      val processingTasks = getOrGenerateProcessingTasks(paymentEvent)

      // Only if no processing tasks are generated, skip the payment event
      if (processingTasks.isEmpty) {
        // skip the payment event
        paymentEventService.skipPaymentEvent(paymentEvent)
        return
      }

      paymentEventService.markTaskStored(paymentEvent)

      // ** PROCESSING TASKS **
      // the task must have PaymentEvent and PointEarning (if any) in this step.
      processingTasks.forEach { task ->
        // if it's already completed, pass the task.
        processingTaskProcessorProvider.getInstance(task.type).process(task)
      }

      paymentEventService.completePaymentEvent(paymentEvent)
    } catch (e: Exception) {
      val logMessage =
        (e as? SystemException)?.logMessage
          ?: "Error occurred while processing payment event: $paymentEventId"

      // event failed
      log.error(e) { logMessage }
      paymentEventService.failPaymentEvent(paymentEvent)
    }
  }

  /**
   * It keeps the **idempotency**, regardless of the payment event's status, and it's association
   * persistent state.
   */
  fun getOrGenerateProcessingTasks(paymentEvent: PaymentEvent): ProcessingTasks {
    val tasks =
      processingTaskGeneratorProvider.getInstances(paymentEvent.type).mapNotNull {
        it.generateTaskOrPass(paymentEvent)
      }

    return ProcessingTasks.ofOrEmpty(tasks)
  }
}
