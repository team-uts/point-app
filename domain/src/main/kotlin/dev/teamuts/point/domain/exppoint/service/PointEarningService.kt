package dev.teamuts.point.domain.exppoint.service

import dev.teamuts.point.domain.exppoint.model.PointEarning
import dev.teamuts.point.domain.exppoint.model.PointTemplate
import dev.teamuts.point.domain.exppoint.port.PointEarningStorePort
import dev.teamuts.point.domain.task.model.ProcessingTask
import org.springframework.stereotype.Service

@Service
class PointEarningService(private val pointEarningStorePort: PointEarningStorePort) {
  fun createForMembershipEarning(
    processingTask: ProcessingTask,
    pointTemplate: PointTemplate,
  ): PointEarning {
    val membershipPointEarning =
      PointEarning.membership(
        processingTask = processingTask,
        pointTemplate = pointTemplate,
      )

    return pointEarningStorePort.store(membershipPointEarning)
  }
}
