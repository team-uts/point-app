package dev.teamuts.point.domain.task.facade.processor

import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.service.ProcessingTaskService
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.error.exception.BusinessException
import dev.teamuts.shared.utils.provider.ProviderService
import io.github.oshai.kotlinlogging.KotlinLogging

private val log = KotlinLogging.logger {}

abstract class BaseProcessingTaskProcessor(
  private val processingTaskService: ProcessingTaskService,
) : ProviderService<TaskType> {
  @AppTransactional
  open fun process(processingTask: ProcessingTask) {
    // if it's already completed or skipped, pass the task.
    if (processingTask.isCompleted() || processingTask.isSkipped()) {
      return
    }

    // it should have its payment event to process based on the event.
    if (processingTask.hasPaymentEvent().not()) {
      throw IllegalStateException(
        "Processing task must have a payment event to process. taskId: ${processingTask.id}",
      )
    }

    processingTaskService
      .getProcessingTaskWithLock(
        id = processingTask.id,
      )
      .also {
        it.associatePaymentEvent(processingTask.getPaymentEvent())
      }
      .run {
        try {
          processTask(this)

          processingTaskService.complete(this)
        } catch (e: BusinessException) {
          // skip the task if it's not eligible for processing.
          log.error { "[${e.errorCode}] - processing task: ${this.id}" }

          processingTaskService.skip(this)
        } catch (e: Exception) {
          // for any other unexpected exceptions, mark the task as failed.
          log.error { "Error occurred while processing task: ${this.id}" }

          processingTaskService.fail(this)
          throw e
        }
      }
  }

  protected abstract fun processTask(processingTask: ProcessingTask)
}
