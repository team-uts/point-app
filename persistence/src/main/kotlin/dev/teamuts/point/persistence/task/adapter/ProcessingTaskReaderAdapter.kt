package dev.teamuts.point.persistence.task.adapter

import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.port.persistence.ProcessingTaskReaderPort
import dev.teamuts.point.persistence.payment.mapper.PaymentEventConverter
import dev.teamuts.point.persistence.task.mapper.ProcessingTaskConverter
import dev.teamuts.point.persistence.task.repository.ProcessingTaskRepository
import dev.teamuts.shared.data.PersistenceException
import dev.teamuts.shared.domain.annotation.PersistenceAdapter

@PersistenceAdapter
class ProcessingTaskReaderAdapter(
  private val processingTaskRepository: ProcessingTaskRepository,
  private val processingTaskConverter: ProcessingTaskConverter,
  private val paymentEventConverter: PaymentEventConverter,
) : ProcessingTaskReaderPort {
  override fun retrieveByPaymentEventId(paymentEventId: Long): ProcessingTask {
    return processingTaskRepository.findByPaymentEventId(paymentEventId)?.let { entity ->
      processingTaskConverter.convertToDomainModel(entity)
    }
      ?: throw PersistenceException.notFound(
        ProcessingTask::class.java,
        paymentEventId,
      )
  }

  override fun retrieveOrNullByPaymentEventId(paymentEventId: Long): ProcessingTask? {
    return processingTaskRepository.findByPaymentEventId(paymentEventId)?.let { entity ->
      processingTaskConverter.convertToDomainModel(entity)
    }
  }

  override fun retrieveByIdWithLock(id: Long): ProcessingTask {
    return processingTaskRepository.findLockById(id)?.let {
      processingTaskConverter.convertToDomainModel(it)
    }
      ?: throw PersistenceException.notFound(
        ProcessingTask::class.java,
        id,
      )
  }
}
