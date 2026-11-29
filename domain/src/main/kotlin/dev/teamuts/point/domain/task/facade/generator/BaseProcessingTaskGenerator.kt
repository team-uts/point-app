package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.ProcessingTaskRule
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.service.ProcessingTaskService
import dev.teamuts.shared.utils.provider.ProviderService
import org.springframework.beans.factory.annotation.Autowired

/**
 * Core generator class for creating processing tasks.
 *
 * Before generating, it will check if the task can be generated based on the [TaskType].
 */
abstract class BaseProcessingTaskGenerator(
  private val targetTaskType: TaskType,
) : ProviderService<PaymentEventType> {
  @Autowired private lateinit var processingTaskService: ProcessingTaskService

  protected val taskRule: ProcessingTaskRule = ProcessingTaskRule.fromTaskType(targetTaskType)

  fun generateTaskOrPass(paymentEvent: PaymentEvent): ProcessingTask? =
    // 1. first check if the task already exists for the given payment event.
    findTaskBeforeGenerating(paymentEvent)
      ?: run {
        // 2. check if the task should be skipped based on the payment event.
        if (taskRule.canGenerateTask(paymentEvent).not() || cannotGenerateTask(paymentEvent)) {
          return@run null
        }

        // 3. create a new processing task for the target task type.
        return@run processingTaskService.createInitProcessingTask(
          paymentEvent = paymentEvent,
          type = targetTaskType,
        )
      }

  protected abstract fun cannotGenerateTask(paymentEvent: PaymentEvent): Boolean

  private fun findTaskBeforeGenerating(paymentEvent: PaymentEvent): ProcessingTask? {
    if (paymentEvent.isAlreadyTaskStored()) {
      return processingTaskService.getProcessingTask(paymentEvent)
    }

    return processingTaskService.getProcessingTaskOrNull(paymentEvent)
  }
}
