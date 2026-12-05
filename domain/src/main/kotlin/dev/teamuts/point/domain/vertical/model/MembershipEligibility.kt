package dev.teamuts.point.domain.vertical.model

import dev.teamuts.shared.auth.constant.RoleType
import java.time.ZonedDateTime

class MembershipEligibility(
  val memberId: Long,
  val roleType: RoleType,
  val planName: String?,
  val planCode: String?,
  val transactedAt: ZonedDateTime,
  val eligible: Boolean,
)
