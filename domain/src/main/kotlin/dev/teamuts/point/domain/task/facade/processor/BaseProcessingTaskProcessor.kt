package dev.teamuts.point.domain.task.facade.processor

import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.service.ProcessingTaskService
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.error.exception.BusinessException
import dev.teamuts.shared.utils.provider.ProviderService
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.MessageSource

private val log = KotlinLogging.logger {}

abstract class BaseProcessingTaskProcessor : ProviderService<TaskType> {
  @field:Autowired private lateinit var processingTaskService: ProcessingTaskService
  @field:Autowired private lateinit var messageSource: MessageSource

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

  protected abstract fun processTask(processingTask: ProcessingTask)
}
