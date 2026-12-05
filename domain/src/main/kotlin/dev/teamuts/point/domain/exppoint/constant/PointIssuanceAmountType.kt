package dev.teamuts.point.domain.exppoint.constant

import dev.teamuts.point.domain.exppoint.model.sub.IssuanceDetails
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Percentage
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal

enum class PointIssuanceAmountType(
  val validate: (template: IssuanceDetails) -> Boolean,
  val getAmountOrZero: (amount: BigDecimal, currency: Currency) -> Point,
  val getPercentageOrNull: (percent: BigDecimal?) -> Percentage?,
) {
  FIXED(
    // issuanceAmount > 0 && issuanceAmount < maxIssuanceAmount
    validate = { t ->
      t.issuanceAmount.isGreaterThanZero && t.issuanceAmount.isLessThan(t.maxIssuanceAmount)
    },
    getAmountOrZero = { a, c -> Point.of(a, c) },
    getPercentageOrNull = { _ -> null },
  ),
  PERCENTAGE(
    validate = { t ->
      // issuancePercentage > 0 && issuancePercentage < 100 (and != null)
      t.issuancePercentage?.run {
        isGreaterThanZero && isLessThan(Percentage.ONE_HUNDRED)
      } ?: false
    },
    getAmountOrZero = { _, c -> Point.zero(c) },
    getPercentageOrNull = { p -> p?.let { Percentage.of(it) } },
  ),
}
