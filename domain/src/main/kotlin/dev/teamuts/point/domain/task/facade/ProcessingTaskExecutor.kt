package dev.teamuts.point.domain.task.facade

import dev.teamuts.point.domain.task.facade.processor.ProcessingTaskProcessorProvider
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.service.ProcessingTaskService
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.error.exception.BusinessException
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.context.MessageSource
import org.springframework.stereotype.Service

private val log = KotlinLogging.logger {}

@Service
class ProcessingTaskExecutor(
  private val processingTaskService: ProcessingTaskService,
  private val messageSource: MessageSource,
  private val processingTaskProcessorProvider: ProcessingTaskProcessorProvider,
) {
  @AppTransactional
  fun executeProcessingTask(processingTask: ProcessingTask) {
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
          // process the task based on its type.
          processingTaskProcessorProvider.getInstance(this.type).processTask(this)

          processingTaskService.complete(this)
        } catch (e: BusinessException) {
          val errorMessage = messageSource.getMessage(e.errorCode.messageKey, e.args, null)

          // skip the task if it's not eligible for processing.
          log.error {
            "[${e.errorCode}] $errorMessage - processing task: ${this.id}"
          }

          processingTaskService.skip(this)
        } catch (e: Exception) {
          // for any other unexpected exceptions, mark the task as failed.
          log.error { "Error occurred while processing task: ${this.id}" }

          processingTaskService.fail(this)
          throw e
        }
      }
  }
}
