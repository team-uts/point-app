package dev.teamuts.point.domain.task.service

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.port.persistence.ProcessingTaskReaderPort
import dev.teamuts.point.domain.task.port.persistence.ProcessingTaskStorePort
import dev.teamuts.point.domain.task.port.persistence.ProcessingTaskUpdatePort
import dev.teamuts.shared.data.annotation.AppTransactional
import org.springframework.stereotype.Service

@Service
class ProcessingTaskService(
  private val processingTaskStorePort: ProcessingTaskStorePort,
  private val processingTaskReaderPort: ProcessingTaskReaderPort,
  private val processingTaskUpdatePort: ProcessingTaskUpdatePort,
) {
  fun getProcessingTask(paymentEvent: PaymentEvent): ProcessingTask {
    return processingTaskReaderPort.retrieveByPaymentEventId(paymentEvent.id)
  }

  fun getProcessingTaskLockedWithAllAssociations(id: Long): ProcessingTask {
    return processingTaskReaderPort.retrieveByIdWithLockAllJoining(id)
  }

  fun getProcessingTaskOrNull(paymentEvent: PaymentEvent): ProcessingTask? {
    return processingTaskReaderPort.retrieveOrNullByPaymentEventId(paymentEvent.id)
  }

  @AppTransactional
  fun createInitProcessingTaskWithPayEvent(
    paymentEvent: PaymentEvent,
    type: TaskType,
  ): ProcessingTask {
    val initProcessingTask = ProcessingTask.init(paymentEvent = paymentEvent, type = type)

    return processingTaskStorePort.store(initProcessingTask)
  }

  @AppTransactional
  fun complete(processingTask: ProcessingTask) {
    processingTask.completed()
    processingTaskUpdatePort.updateStatus(processingTask)
  }

  @AppTransactional
  fun skip(processingTask: ProcessingTask) {
    processingTask.skipped()
    processingTaskUpdatePort.updateStatus(processingTask)
  }

  @AppTransactional
  fun fail(processingTask: ProcessingTask) {
    processingTask.failed()
    processingTaskUpdatePort.updateStatus(processingTask)
  }
}
