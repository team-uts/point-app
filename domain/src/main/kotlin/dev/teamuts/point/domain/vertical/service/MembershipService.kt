package dev.teamuts.point.domain.vertical.service

import dev.teamuts.point.domain.vertical.model.MembershipEligibility
import dev.teamuts.point.domain.vertical.port.infra.MembershipApiPort
import java.time.ZonedDateTime
import org.springframework.stereotype.Service

@Service
class MembershipService(
  private val membershipApiPort: MembershipApiPort,
) {
  fun getMembershipEligibility(
    memberId: Long,
    transactedAt: ZonedDateTime,
  ): MembershipEligibility {
    return membershipApiPort.getMembershipEligibility(
      memberId = memberId,
      transactedAt = transactedAt,
    )
  }
}
