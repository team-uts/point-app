package dev.teamuts.point.domain.balance.model.sub

import dev.teamuts.shared.domain.model.Point

interface PointBalanceAmountDetails {
  val cashAmount: Point
  val expAmount: Point
  val adjustAmount: Point
}
