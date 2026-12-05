package dev.teamuts.point.domain.exppoint.model.sub

import dev.teamuts.point.domain.exppoint.constant.PointIssuanceAmountType
import dev.teamuts.point.domain.exppoint.error.ExpPointErrorCode
import dev.teamuts.point.domain.exppoint.error.ExpPointException
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Money
import dev.teamuts.shared.domain.model.Percentage
import dev.teamuts.shared.domain.model.Point

interface IssuanceAmountDetails {
  val issuanceAmountType: PointIssuanceAmountType

  val issuancePercentage: Percentage?

  val issuanceAmount: Point

  val issuanceCurrency: Currency

  val maxIssuanceAmount: Point

  /**
   * Calculates the issuance point amount based on the baseAmount and the issuance template
   * configuration.
   */
  fun calculatePoint(baseAmount: Money): Point {
    val basePoint = Point.fromMoney(baseAmount)

    // validate baseAmount and currency consistency
    check(
      baseAmount.isGreaterThanZero &&
        issuanceAmount.hasSameCurrency(basePoint) &&
        maxIssuanceAmount.hasSameCurrency(basePoint),
    ) {
      throw ExpPointException.of(
        errorCode = ExpPointErrorCode.POINT_ISSUANCE_AMOUNT_FAILED,
        issuanceAmount,
        maxIssuanceAmount,
        baseAmount,
      )
    }

    // calculate issuance amount based on issuanceAmountType
    val result =
      when (issuanceAmountType) {
        PointIssuanceAmountType.FIXED -> issuanceAmount
        PointIssuanceAmountType.PERCENTAGE -> {
          basePoint.multiplyByPercentage(requireNotNull(issuancePercentage))
        }
      }

    // check the maximum issuance amount
    if (result.isGreaterThan(maxIssuanceAmount)) {
      return maxIssuanceAmount
    }

    return result
  }
}
