package dev.teamuts.point.domain.exppoint.model.sub

import dev.teamuts.point.domain.exppoint.error.ExpPointErrorCode
import dev.teamuts.point.domain.exppoint.error.ExpPointException
import dev.teamuts.shared.domain.model.Money
import dev.teamuts.shared.domain.model.Point
import java.time.ZonedDateTime

interface IssuanceDetails : IssuanceAmountDetails {
  val issuanceStartsAt: ZonedDateTime

  val issuanceEndsAt: ZonedDateTime

  fun calculatePointAt(baseAmount: Money, dateTime: ZonedDateTime): Point {
    // validate issuance period
    check(canIssuePointsAt(dateTime)) {
      throw ExpPointException.of(
        errorCode = ExpPointErrorCode.POINT_ISSUANCE_DATETIME_FAILED,
        issuanceStartsAt,
        issuanceEndsAt,
        dateTime,
      )
    }

    return super.calculatePoint(baseAmount)
  }

  fun canIssuePointsAt(dateTime: ZonedDateTime): Boolean {
    return dateTime.isAfter(issuanceStartsAt) && dateTime.isBefore(issuanceEndsAt)
  }
}
