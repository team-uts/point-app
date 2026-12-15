package dev.teamuts.point.domain.balance.model.sub

import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal
import kotlin.reflect.KProperty1

/** Immutable class representing the amount of points. */
class PointBalanceAmount
private constructor(
  override val cashAmount: Point,
  override val expAmount: Point,
  override val adjustAmount: Point,
) : PointBalanceAmountDetails {
  override val currency: Currency
    get() = cashAmount.currency

  init {
    check(cashAmount.isGreaterThanOrEqualToZero && expAmount.isGreaterThanOrEqualToZero)
  }

  companion object {
    val CASH_AMOUNT_PROPERTY: KProperty1<PointBalanceAmount, Point> = PointBalanceAmount::cashAmount
    val EXP_AMOUNT_PROPERTY: KProperty1<PointBalanceAmount, Point> = PointBalanceAmount::expAmount
    val ADJUST_AMOUNT_PROPERTY: KProperty1<PointBalanceAmount, Point> =
      PointBalanceAmount::adjustAmount

    fun zero(currency: Currency): PointBalanceAmount {
      return PointBalanceAmount(
        cashAmount = Point.zero(currency),
        expAmount = Point.zero(currency),
        adjustAmount = Point.zero(currency),
      )
    }

    fun of(
      cashAmount: BigDecimal,
      expAmount: BigDecimal,
      adjustAmount: BigDecimal,
      currency: Currency,
    ): PointBalanceAmount {
      return PointBalanceAmount(
        cashAmount = Point.of(cashAmount, currency),
        expAmount = Point.of(expAmount, currency),
        adjustAmount = Point.of(adjustAmount, currency),
      )
    }

    fun of(
      cashAmount: Point,
      expAmount: Point,
      adjustAmount: Point,
    ): PointBalanceAmount {
      require(cashAmount.currency == expAmount.currency) {
        "Cash amount and exp amount must have the same currency."
      }
      require(cashAmount.currency == adjustAmount.currency) {
        "Cash amount and adjust amount must have the same currency."
      }
      return PointBalanceAmount(
        cashAmount = cashAmount,
        expAmount = expAmount,
        adjustAmount = adjustAmount,
      )
    }
  }

  fun credit(amount: PointBalanceAmount): PointBalanceAmount {
    return PointBalanceAmount(
      cashAmount = this.cashAmount.plus(amount.cashAmount),
      expAmount = this.expAmount.plus(amount.expAmount),
      adjustAmount = this.adjustAmount.plus(amount.adjustAmount),
    )
  }

  fun debit(amount: PointBalanceAmount): PointBalanceAmount {
    return PointBalanceAmount(
      cashAmount = this.cashAmount.minus(amount.cashAmount),
      expAmount = this.expAmount.minus(amount.expAmount),
      adjustAmount = this.adjustAmount.minus(amount.adjustAmount),
    )
  }

  fun getTotalPoint(): Point {
    return cashAmount.plus(expAmount)
  }

  fun hasNegativeAmount(): Boolean {
    return cashAmount.isLessThanZero || expAmount.isLessThanZero || adjustAmount.isLessThanZero
  }

  /** Overrides PointBalanceAmount for comparison based on cashAmount and expAmount values. */
  override fun equals(other: Any?): Boolean {
    if (this === other) return true
    if (other !is PointBalanceAmount) return false

    if (cashAmount != other.cashAmount) return false
    if (expAmount != other.expAmount) return false
    if (adjustAmount != other.adjustAmount) return false

    return true
  }

  override fun hashCode(): Int {
    var result = cashAmount.hashCode()
    result = 31 * result + expAmount.hashCode()
    result = 31 * result + adjustAmount.hashCode()
    return result
  }

  override fun toString(): String {
    return "BalanceAmount(cashAmount=$cashAmount, expAmount=$expAmount, adjustAmount=$adjustAmount)"
  }
}
