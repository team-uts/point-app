package dev.teamuts.point.domain.exppoint.model.sub

import dev.teamuts.point.domain.exppoint.constant.PointIssuanceAmountType
import dev.teamuts.point.domain.exppoint.error.ExpPointErrorCode
import dev.teamuts.point.domain.exppoint.error.ExpPointException
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Percentage
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal
import java.time.ZonedDateTime

class IssuanceTemplate
private constructor(
  override val issuanceStartsAt: ZonedDateTime,
  override val issuanceEndsAt: ZonedDateTime,
  override val issuanceAmountType: PointIssuanceAmountType,
  override val issuancePercentage: Percentage?,
  override val issuanceAmount: Point,
  override val maxIssuanceAmount: Point,
) : IssuanceDetails {
  init {
    // validate instance
    check(
      issuanceStartsAt.isBefore(issuanceEndsAt) &&
        issuanceAmountType.validate(this) &&
        this.maxIssuanceAmount.isGreaterThanZero,
    ) {
      throw ExpPointException.of(
        errorCode = ExpPointErrorCode.POINT_TEMPLATE_ISSUANCE_INVALID,
        issuanceStartsAt,
        issuanceEndsAt,
        issuanceAmountType,
        this.issuanceAmount.value,
        this.issuancePercentage?.value,
        this.maxIssuanceAmount.value,
      )
    }
  }

  override val issuanceCurrency: Currency
    get() = issuanceAmount.currency

  companion object {
    fun of(
      issuanceStartsAt: ZonedDateTime,
      issuanceEndsAt: ZonedDateTime,
      issuanceAmountType: PointIssuanceAmountType,
      issuanceAmount: BigDecimal,
      issuancePercentage: BigDecimal?,
      maxIssuanceAmount: BigDecimal,
      issuanceCurrency: Currency,
    ): IssuanceTemplate {
      return IssuanceTemplate(
        issuanceStartsAt = issuanceStartsAt,
        issuanceEndsAt = issuanceEndsAt,
        issuanceAmountType = issuanceAmountType,
        issuanceAmount = issuanceAmountType.getAmountOrZero(issuanceAmount, issuanceCurrency),
        issuancePercentage = issuanceAmountType.getPercentageOrNull(issuancePercentage),
        maxIssuanceAmount = Point.of(maxIssuanceAmount, issuanceCurrency),
      )
    }
  }
}
