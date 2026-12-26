package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.facade.MembershipTaskExecutor
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.vertical.service.MembershipService
import org.springframework.stereotype.Service

@Service
class MembershipPointEarnTaskGenerator(
  private val membershipService: MembershipService,
  private val membershipTaskExecutor: MembershipTaskExecutor,
) : BaseProcessingTaskGenerator(TaskType.EARN_MEMBERSHIP_POINTS) {
  override fun supports(key: PaymentEventType): Boolean {
    return key == PaymentEventType.PAYMENT_COMPLETED
  }

  override fun generateTask(paymentEvent: PaymentEvent): ProcessingTask? {
    // 1. request membership eligibility for the member to vertical service.
    val membershipEligibility =
      membershipService.getMembershipEligibility(
        memberId = paymentEvent.memberId,
        transactedAt = requireNotNull(paymentEvent.payCompletedAt),
      )

    // 2. if not eligible for membership point earning, stop generating the task
    if (membershipEligibility.eligible.not()) {
      return null
    }

    // 3. create init processing task for membership point earning and
    // record new point earning for membership and associate it with the processing task
    // **it executes the operation in a separate transaction because of network request.**
    return membershipTaskExecutor.createMembershipPointEarningTask(
      createTask = { super.createInitProcessingTask(paymentEvent) },
      membershipEligibility = membershipEligibility,
    )
  }
}
