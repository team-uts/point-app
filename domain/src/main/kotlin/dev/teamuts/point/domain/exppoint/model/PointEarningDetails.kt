package dev.teamuts.point.domain.exppoint.model

import dev.teamuts.point.domain.exppoint.constant.PointEarningType
import dev.teamuts.point.domain.exppoint.model.sub.IssuanceAmountDetails

interface PointEarningDetails : IssuanceAmountDetails {
  val memberId: Long
  val earningType: PointEarningType
  val pointTemplateId: Long
}
