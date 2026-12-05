package dev.teamuts.point.domain.vertical.port.infra

import dev.teamuts.point.domain.vertical.model.MembershipEligibility
import java.time.ZonedDateTime

interface MembershipApiPort {
  fun getMembershipEligibility(memberId: Long, transactedAt: ZonedDateTime): MembershipEligibility
}
