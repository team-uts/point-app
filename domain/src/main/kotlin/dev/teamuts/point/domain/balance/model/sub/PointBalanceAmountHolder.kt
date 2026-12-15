package dev.teamuts.point.domain.balance.model.sub

import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Point

interface PointBalanceAmountHolder : PointBalanceAmountDetails {
  val balanceAmount: PointBalanceAmount

  override val cashAmount: Point
    get() = balanceAmount.cashAmount

  override val expAmount: Point
    get() = balanceAmount.expAmount

  override val adjustAmount: Point
    get() = balanceAmount.adjustAmount

  override val currency: Currency
    get() = balanceAmount.currency
}
