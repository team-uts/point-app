package dev.teamuts.point.domain.task.facade.processor

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.exppoint.facade.ExpPointExecutor
import dev.teamuts.point.domain.exppoint.service.PointEarningService
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.task.service.ProcessingTaskService
import dev.teamuts.shared.data.annotation.AppTransactional
import org.springframework.stereotype.Component

@Component
class MembershipPointEarnTaskProcessor(
  private val expPointExecutor: ExpPointExecutor,
  private val pointEarningService: PointEarningService,
  processingTaskService: ProcessingTaskService,
) : BaseProcessingTaskProcessor(processingTaskService) {
  override fun supports(key: TaskType): Boolean {
    return key == TaskType.EARN_MEMBERSHIP_POINTS
  }

  @AppTransactional
  override fun processTask(processingTask: ProcessingTask) {
    if (processingTask.hasPointEarning().not()) {
      val pointEarning = pointEarningService.getPointEarning(processingTask)

      processingTask.associatePointEarning(pointEarning)
    }

    expPointExecutor.issueEarningPoints(
      memberId = processingTask.getPaymentEvent().memberId,
      ownerType = OwnerType.USER,
      paymentDetails = processingTask.getPaymentEvent(),
      pointEarningDetails = processingTask.getPointEarning(),
    )
  }
}
