package dev.teamuts.point.domain.exppoint.facade

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.exppoint.error.ExpPointErrorCode
import dev.teamuts.point.domain.exppoint.error.ExpPointException
import dev.teamuts.point.domain.exppoint.model.PointEarning
import dev.teamuts.point.domain.exppoint.service.PointEarningService
import dev.teamuts.point.domain.exppoint.service.PointTemplateService
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.vertical.model.MembershipEligibility
import dev.teamuts.shared.data.annotation.AppTransactional
import org.springframework.stereotype.Service

@Service
class PointEarningProcessor(
  private val pointTemplateService: PointTemplateService,
  private val pointEarningService: PointEarningService,
) {
  @AppTransactional
  fun recordMembershipPointEarning(
    processingTask: ProcessingTask,
    membershipEligibility: MembershipEligibility,
  ): PointEarning {
    // 1. get point template for membership point earning
    val pointTemplate =
      pointTemplateService.getPointTemplate(
        extTemplateId = requireNotNull(membershipEligibility.planCode),
        ownerType = OwnerType.USER,
      )

    // validate point template issuance eligibility
    check(pointTemplate.canIssuePointsAt(membershipEligibility.transactedAt)) {
      throw ExpPointException.of(
        errorCode = ExpPointErrorCode.MEMBERSHIP_EARNING_GENERATION_FAILED,
        processingTask.id,
      )
    }

    // 2. record new point earning for membership
    return pointEarningService.createForMembershipEarning(
      processingTask = processingTask,
      pointTemplate = pointTemplate,
    )
  }
}
