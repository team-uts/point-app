package dev.teamuts.point.domain.task.model

import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.ProcessingTaskStatus
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import java.time.LocalDateTime

@DomainModel
class ProcessingTask
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  val status: ProcessingTaskStatus,
  val type: TaskType,
  val startedAt: LocalDateTime?, // UTC fixed
  private val paymentEvent: PaymentEvent?,
) : BaseIdentifiableModel<Long>(id, sourceType) {
  companion object {
    fun init(paymentEvent: PaymentEvent, type: TaskType): ProcessingTask {
      return ProcessingTask(
        sourceType = ModelSourceType.LOGIC,
        status = ProcessingTaskStatus.INIT,
        type = type,
        startedAt = null,
        paymentEvent = paymentEvent,
      )
    }

    fun fromDatabase(
      id: Long,
      status: ProcessingTaskStatus,
      type: TaskType,
      startedAt: LocalDateTime?,
    ): ProcessingTask {
      return ProcessingTask(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        status = status,
        type = type,
        startedAt = startedAt,
        paymentEvent = null,
      )
    }
  }

  fun getPaymentEventId(): Long {
    return requireNotNull(paymentEvent).id
  }
}
