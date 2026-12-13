package dev.teamuts.point.domain.point.constant

import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmount
import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmount.Companion.ADJUST_AMOUNT_PROPERTY
import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmount.Companion.CASH_AMOUNT_PROPERTY
import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmount.Companion.EXP_AMOUNT_PROPERTY
import dev.teamuts.shared.domain.model.Point
import dev.teamuts.shared.utils.AbstractMoneyUtils
import kotlin.reflect.KProperty1

enum class PointDebitOrderRule(
  private val order: List<KProperty1<PointBalanceAmount, Point>>,
) {
  BASIC(
    order =
      listOf(
        EXP_AMOUNT_PROPERTY,
        ADJUST_AMOUNT_PROPERTY,
        CASH_AMOUNT_PROPERTY,
      ),
  );

  /**
   * Calculate each debit balance amount according to the rule's order.
   *
   * (e.g., [BASIC] order: exp -> adjust -> cash)
   */
  fun calculateDebitBalanceAmount(
    currentBalanceAmount: PointBalanceAmount,
    totalDebitPoint: Point,
  ): PointBalanceAmount {
    check(currentBalanceAmount.currency == totalDebitPoint.currency)

    var remainingPoint = totalDebitPoint
    val debitPoints = mutableMapOf<KProperty1<PointBalanceAmount, Point>, Point>()
    val zero = Point.zero(remainingPoint.currency)

    // total debit point: 1000
    // current balance: cash 400, exp 500, adjust 300
    // order: exp -> adjust -> cash
    // debitPoints: exp 500, adjust 300, cash 200
    this.order.forEach { property ->
      val available = property.get(currentBalanceAmount)
      val debitPoint =
        AbstractMoneyUtils.min(available, remainingPoint).let {
          if (it.isLessThanZero) zero else it
        }

      debitPoints[property] = debitPoint
      remainingPoint = remainingPoint.minus(debitPoint)
    }

    // if remainingPoint is still greater than zero, adjustAmount will be used for debit point
    // total debit point: 1000
    // current balance: cash 100, exp 500, adjust 300
    // order: exp -> adjust -> cash
    // debitPoints: exp 500, adjust 300 + 100(remaining), cash 100
    debitPoints[ADJUST_AMOUNT_PROPERTY] =
      debitPoints.getOrDefault(ADJUST_AMOUNT_PROPERTY, zero).plus(remainingPoint)

    return PointBalanceAmount.of(
      cashAmount = debitPoints.getOrDefault(CASH_AMOUNT_PROPERTY, zero),
      expAmount = debitPoints.getOrDefault(EXP_AMOUNT_PROPERTY, zero),
      adjustAmount = debitPoints.getOrDefault(ADJUST_AMOUNT_PROPERTY, zero),
    )
  }
}
