package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import org.springframework.stereotype.Service

@Service
class ServiceRewardCancelTaskGenerator :
  BaseProcessingTaskGenerator(TaskType.CANCEL_SERVICE_REWARDS) {
  override fun supports(key: PaymentEventType?): Boolean {
    return false
  }

  override fun generateTask(paymentEvent: PaymentEvent): ProcessingTask? {
    TODO("Not yet implemented")
  }
}
