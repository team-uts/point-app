package dev.teamuts.point.domain.payment.model

import dev.teamuts.point.domain.payment.constant.PaymentStatus
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Money
import dev.teamuts.shared.domain.model.Point
import java.time.ZonedDateTime

interface PaymentDetails {
  val paymentId: Long
  val memberId: Long
  val orderId: Long
  val refundId: Long?
  val extOrderNum: String
  val serviceType: String
  val paymentType: String
  val paymentStatus: PaymentStatus
  val payAmount: Money
  val pointAmount: Point
  val payMethodType: String
  val extPayProvider: String
  val payCompletedAt: ZonedDateTime?

  val currency: Currency
    get() = payAmount.currency
}
