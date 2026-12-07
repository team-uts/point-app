package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.ProcessingTaskRule
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.service.ProcessingTaskService
import dev.teamuts.shared.error.exception.BusinessException
import dev.teamuts.shared.utils.provider.ProviderService
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.beans.factory.annotation.Autowired

private val log = KotlinLogging.logger {}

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
    try {
      // 1. first check if the task already exists for the given payment event.
      findTaskBeforeGenerating(paymentEvent)
        ?: run {
          // 2. check if the task should be skipped based on the payment event.
          if (taskRule.canGenerateTask(paymentEvent).not()) {
            return@run null
          }

          // 3. create a new processing task for the target task type.
          return@run generateTask(paymentEvent)
        }
    } catch (e: BusinessException) {
      // This exception is thrown when the task generation fails due to invalid logic flows.
      // It won't generate a task here.
      log.error {
        "[${e.errorCode}] - paymentEventId: ${paymentEvent.id}, taskType: $targetTaskType"
      }

      null
    }

  protected abstract fun generateTask(paymentEvent: PaymentEvent): ProcessingTask?

  protected fun createInitProcessingTask(paymentEvent: PaymentEvent): ProcessingTask {
    return processingTaskService.createInitProcessingTaskWithPayEvent(
      paymentEvent = paymentEvent,
      type = targetTaskType,
    )
  }

  private fun findTaskBeforeGenerating(paymentEvent: PaymentEvent): ProcessingTask? {
    // when the payment event is in the 'stored' state, they already must have a processing task.
    if (paymentEvent.isAlreadyTaskStored()) {
      return processingTaskService.getProcessingTask(paymentEvent)
    }

    // because, they could have ProcessingTask even though they're not in the 'stored' state.
    return processingTaskService.getProcessingTaskOrNull(paymentEvent)
  }
}
