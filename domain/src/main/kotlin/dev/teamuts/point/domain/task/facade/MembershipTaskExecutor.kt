package dev.teamuts.point.domain.task.facade

import dev.teamuts.point.domain.exppoint.facade.PointEarningProcessor
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.domain.vertical.model.MembershipEligibility
import dev.teamuts.shared.data.annotation.AppTransactional
import org.springframework.stereotype.Service

@Service
class MembershipTaskExecutor(
  private val pointEarningProcessor: PointEarningProcessor,
) {
  /**
   * Creates new processing task for membership point earning with point earning record.
   *
   * It executes this operation in a separate transactional boundary because of network latency
   * (membership eligibility request).
   */
  @AppTransactional
  fun createMembershipPointEarningTask(
    createTask: () -> ProcessingTask,
    membershipEligibility: MembershipEligibility,
  ): ProcessingTask {
    // execute the processing task creation operation
    val storedProcessingTask = createTask()

    // create point earnings record
    val membershipPointEarning =
      pointEarningProcessor.recordMembershipPointEarning(
        processingTask = storedProcessingTask,
        membershipEligibility = membershipEligibility,
      )

    // associate the created earnings record with processing task
    return storedProcessingTask.also {
      it.associatePointEarning(membershipPointEarning)
    }
  }
}
