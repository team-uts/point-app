package dev.teamuts.point.domain.balance.model.sub

import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Point

interface PointBalanceAmountDetails {
  val cashAmount: Point
  val expAmount: Point
  val adjustAmount: Point
  val currency: Currency
}
