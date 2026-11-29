package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.TaskType
import org.springframework.stereotype.Service

@Service
class ServiceEarnRewardTaskGenerator : BaseProcessingTaskGenerator(TaskType.EARN_SERVICE_REWARDS) {
  override fun supports(key: PaymentEventType?): Boolean {
    return false
  }

  override fun cannotGenerateTask(paymentEvent: PaymentEvent): Boolean {
    TODO("Not yet implemented")
  }
}
