package dev.teamuts.point.domain.task.model

import dev.teamuts.point.domain.exppoint.model.PointEarning
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.ProcessingTaskStatus
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import java.time.LocalDateTime

/**
 * ProcessingTask has many-to-one relationship with [PaymentEvent].
 *
 * It also has at least one-to-one relationship with [PointEarning], but PointEarning can be null if
 * the task has no point earning.
 */
@DomainModel
class ProcessingTask
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  status: ProcessingTaskStatus,
  val type: TaskType,
  val startedAt: LocalDateTime?, // UTC fixed
  private var paymentEvent: PaymentEvent?,
  private var pointEarning: PointEarning?,
) : BaseIdentifiableModel<Long>(id, sourceType) {
  var status: ProcessingTaskStatus = status
    private set

  companion object {
    fun init(paymentEvent: PaymentEvent, type: TaskType): ProcessingTask {
      return ProcessingTask(
        sourceType = ModelSourceType.LOGIC,
        status = ProcessingTaskStatus.INIT,
        type = type,
        startedAt = null,
        paymentEvent = paymentEvent,
        pointEarning = null,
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
        pointEarning = null,
      )
    }

    fun fromDatabaseWithAssociations(
      id: Long,
      status: ProcessingTaskStatus,
      type: TaskType,
      startedAt: LocalDateTime?,
      paymentEvent: PaymentEvent?,
      pointEarning: PointEarning?,
    ): ProcessingTask {
      return ProcessingTask(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        status = status,
        type = type,
        startedAt = startedAt,
        paymentEvent = paymentEvent,
        pointEarning = pointEarning,
      )
    }
  }

  fun getPointEarning(): PointEarning {
    return requireNotNull(pointEarning).copy()
  }

  fun getPaymentEvent(): PaymentEvent {
    return requireNotNull(paymentEvent).copy()
  }

  fun getPaymentEventId(): Long {
    return requireNotNull(paymentEvent).id
  }

  fun getPaymentMemberId(): Long {
    return requireNotNull(paymentEvent).memberId
  }

  fun associatePointEarning(pointEarning: PointEarning) {
    checkPersisted()
    check(this.pointEarning == null) {
      "PointEarning is already associated with this ProcessingTask. (taskId: ${this.id})"
    }

    this.pointEarning = pointEarning
  }

  fun associatePaymentEvent(paymentEvent: PaymentEvent) {
    checkPersisted()
    check(this.paymentEvent == null) {
      "PaymentEvent is already associated with this ProcessingTask. (taskId: ${this.id})"
    }

    this.paymentEvent = paymentEvent
  }

  fun hasPaymentEvent(): Boolean {
    return paymentEvent != null && requireNotNull(paymentEvent).isPersisted
  }

  fun hasPointEarning(): Boolean {
    return pointEarning != null && requireNotNull(pointEarning).isPersisted
  }

  fun isCompleted(): Boolean {
    return status == ProcessingTaskStatus.COMPLETED
  }

  fun isSkipped(): Boolean {
    return status == ProcessingTaskStatus.SKIPPED
  }

  fun completed() {
    checkPersisted()
    this.status = ProcessingTaskStatus.COMPLETED
  }

  fun failed() {
    checkPersisted()
    this.status = ProcessingTaskStatus.FAILED
  }

  fun skipped() {
    checkPersisted()
    this.status = ProcessingTaskStatus.SKIPPED
  }
}
