package dev.teamuts.point.domain.task.port.persistence

import dev.teamuts.point.domain.task.model.ProcessingTask

interface ProcessingTaskReaderPort {
  fun retrieveByPaymentEventId(paymentEventId: Long): ProcessingTask

  fun retrieveOrNullByPaymentEventId(paymentEventId: Long): ProcessingTask?

  fun retrieveByIdWithLockAllJoining(id: Long): ProcessingTask
}
