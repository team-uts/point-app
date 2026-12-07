package dev.teamuts.point.persistence.task.adapter

import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.port.persistence.ProcessingTaskStorePort
import dev.teamuts.point.persistence.payment.repository.PaymentEventRepository
import dev.teamuts.point.persistence.task.mapper.ProcessingTaskConverter
import dev.teamuts.point.persistence.task.repository.ProcessingTaskRepository
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.annotation.PersistenceAdapter

@PersistenceAdapter
@AppTransactional
class ProcessingTaskStoreAdapter(
  private val processingTaskRepository: ProcessingTaskRepository,
  private val paymentEventRepository: PaymentEventRepository,
  private val processingTaskConverter: ProcessingTaskConverter,
) : ProcessingTaskStorePort {
  override fun store(processingTask: ProcessingTask): ProcessingTask {
    val paymentEventEntity =
      paymentEventRepository.getReferenceById(processingTask.getPaymentEventId())

    val entity =
      processingTaskConverter.convertToJpaEntity(
        model = processingTask,
        paymentEvent = paymentEventEntity,
      )

    val savedEntity = processingTaskRepository.save(entity)

    return processingTaskConverter.convertToDomainModelWithAssociations(
      entity = savedEntity,
      paymentEvent = processingTask.getPaymentEvent(),
    )
  }
}
