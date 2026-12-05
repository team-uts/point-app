package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import org.springframework.stereotype.Service

@Service
class MembershipPointCancelTaskGenerator :
  BaseProcessingTaskGenerator(TaskType.CANCEL_MEMBERSHIP_POINTS) {
  override fun supports(key: PaymentEventType): Boolean {
    return key == PaymentEventType.PAYMENT_REFUNDED
  }

  override fun generateTask(paymentEvent: PaymentEvent): ProcessingTask? {
    TODO("Not yet implemented")
  }
}
