package dev.teamuts.point.infra.membership.response

import dev.teamuts.point.domain.vertical.model.MembershipEligibility
import dev.teamuts.shared.auth.constant.RoleType
import java.time.ZonedDateTime

data class MembershipEligibilityResponse(
  val memberId: Long,
  val roleType: RoleType,
  val planName: String?,
  val code: String?,
  val eligible: Boolean,
  val transactedAt: ZonedDateTime,
) {
  fun toDomainModel(): MembershipEligibility {
    return MembershipEligibility(
      memberId = memberId,
      roleType = roleType,
      planName = planName,
      planCode = code,
      eligible = eligible,
      transactedAt = transactedAt,
    )
  }
}
