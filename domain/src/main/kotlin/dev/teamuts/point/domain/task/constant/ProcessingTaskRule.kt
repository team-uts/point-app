package dev.teamuts.point.domain.task.constant

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.constant.PaymentStatus
import dev.teamuts.point.domain.payment.model.PaymentEvent

enum class ProcessingTaskRule(
  val taskType: TaskType,
  val canGenerateTask: (PaymentEvent) -> Boolean,
) {
  EARN_MEMBERSHIP(
    taskType = TaskType.EARN_MEMBERSHIP_POINTS,
    canGenerateTask = { paymentEvent ->
      paymentEvent.type == PaymentEventType.PAYMENT_COMPLETED &&
        paymentEvent.paymentStatus == PaymentStatus.COMPLETED &&
        paymentEvent.hasPayAmount()
    },
  ),
  CANCEL_MEMBERSHIP(
    taskType = TaskType.CANCEL_MEMBERSHIP_POINTS,
    canGenerateTask = { paymentEvent ->
      paymentEvent.type == PaymentEventType.PAYMENT_REFUNDED &&
        paymentEvent.paymentStatus == PaymentStatus.REFUNDED &&
        paymentEvent.hasPayAmount() &&
        paymentEvent.hasRefundReference()
    },
  ),
  EARN_SERVICE_REWARD(
    taskType = TaskType.EARN_SERVICE_REWARDS,
    canGenerateTask = { paymentEvent ->
      paymentEvent.type == PaymentEventType.PAYMENT_COMPLETED &&
        paymentEvent.paymentStatus == PaymentStatus.COMPLETED &&
        paymentEvent.hasPayAmount()
    },
  ),
  CANCEL_SERVICE_REWARD(
    taskType = TaskType.CANCEL_SERVICE_REWARDS,
    canGenerateTask = { paymentEvent ->
      paymentEvent.type == PaymentEventType.PAYMENT_REFUNDED &&
        paymentEvent.paymentStatus == PaymentStatus.REFUNDED &&
        paymentEvent.hasPayAmount() &&
        paymentEvent.hasRefundReference()
    },
  );

  companion object {
    fun fromTaskType(taskType: TaskType): ProcessingTaskRule {
      return entries.find { it.taskType == taskType }
        ?: throw IllegalArgumentException("No ProcessingTaskRule found for taskType: $taskType")
    }
  }
}
