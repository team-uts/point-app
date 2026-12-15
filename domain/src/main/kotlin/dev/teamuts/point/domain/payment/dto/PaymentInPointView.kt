package dev.teamuts.point.domain.payment.dto

import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Money
import dev.teamuts.shared.domain.model.Point

interface PaymentInPointView {
  val paymentId: Long
  val memberId: Long
  val payAmount: Money
  val pointAmount: Point
  val paymentType: String

  val currency: Currency
    get() = payAmount.currency
}
