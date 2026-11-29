package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.TaskType
import org.springframework.stereotype.Service

@Service
class MembershipEarnPointTaskGenerator :
  BaseProcessingTaskGenerator(TaskType.EARN_MEMBERSHIP_POINTS) {
  override fun supports(key: PaymentEventType): Boolean {
    return key == PaymentEventType.PAYMENT_COMPLETED
  }

  override fun cannotGenerateTask(paymentEvent: PaymentEvent): Boolean {
    // TODO: need to check if they have another refund PaymentEvent.

    // check the membership information about member.

    return false
  }
}
