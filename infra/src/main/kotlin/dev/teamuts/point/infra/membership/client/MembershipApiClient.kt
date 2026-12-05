package dev.teamuts.point.infra.membership.client

import dev.teamuts.point.infra.membership.response.MembershipEligibilityResponse
import java.time.ZonedDateTime
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import org.springframework.web.client.body

@Component
class MembershipApiClient(
  private val verticalRestClient: RestClient,
) {
  fun getEligibleMembership(
    memberId: Long,
    transactedAt: ZonedDateTime,
  ): MembershipEligibilityResponse {
    return verticalRestClient
      .get()
      .uri("/v1/membership/eligibility") {
        it.queryParam("memberId", memberId).queryParam("transactedAt", transactedAt).build()
      }
      .retrieve()
      .body<MembershipEligibilityResponse>()
      ?: throw IllegalStateException("Failed to retrieve membership eligibility")
  }
}
