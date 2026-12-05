package dev.teamuts.point.infra.membership.adapter

import dev.teamuts.point.domain.vertical.model.MembershipEligibility
import dev.teamuts.point.domain.vertical.port.infra.MembershipApiPort
import dev.teamuts.point.infra.membership.client.MembershipApiClient
import dev.teamuts.shared.domain.annotation.InfraAdapter
import java.time.ZonedDateTime

@InfraAdapter
class MembershipApiAdapter(
  private val membershipApiClient: MembershipApiClient,
) : MembershipApiPort {
  override fun getMembershipEligibility(
    memberId: Long,
    transactedAt: ZonedDateTime,
  ): MembershipEligibility {
    return membershipApiClient
      .getEligibleMembership(memberId = memberId, transactedAt = transactedAt)
      .toDomainModel()
  }
}
