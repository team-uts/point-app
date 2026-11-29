package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.TaskType
import org.springframework.stereotype.Service

@Service
class MembershipCancelPointTaskGenerator :
  BaseProcessingTaskGenerator(TaskType.CANCEL_MEMBERSHIP_POINTS) {
  override fun supports(key: PaymentEventType): Boolean {
    return key == PaymentEventType.PAYMENT_REFUNDED
  }

  /** TODO: can implement later */
  override fun cannotGenerateTask(paymentEvent: PaymentEvent): Boolean {
    return false
  }
}
