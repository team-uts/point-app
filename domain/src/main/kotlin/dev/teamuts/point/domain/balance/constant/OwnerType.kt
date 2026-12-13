package dev.teamuts.point.domain.balance.constant

import dev.teamuts.point.domain.point.constant.PointDebitOrderRule

/**
 * @property allowNegative whether the balance can have a negative value for this owner type. It
 *   depends on the business rules of each company.
 * @property debitRule the rule for debiting points for this owner type. It defines how points are
 *   debited.
 */
enum class OwnerType(
  val allowNegative: Boolean,
  val debitRule: PointDebitOrderRule = PointDebitOrderRule.BASIC,
) {
  USER(allowNegative = false),
  TAXI(allowNegative = true),
  DRIVER(allowNegative = true),
}
