package dev.teamuts.point.domain.payment.dto

import dev.teamuts.shared.domain.model.Money
import dev.teamuts.shared.domain.model.Point

class PaymentData(
  override val paymentId: Long,
  override val memberId: Long,
  override val paymentType: String,
  override val payAmount: Money,
  override val pointAmount: Point,
) : PaymentInPointView
