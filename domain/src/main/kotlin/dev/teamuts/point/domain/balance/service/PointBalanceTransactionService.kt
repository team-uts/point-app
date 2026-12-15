package dev.teamuts.point.domain.balance.service

import dev.teamuts.point.domain.balance.constant.BalanceTransactionType
import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.point.domain.balance.port.PointBalanceTransactionReaderPort
import dev.teamuts.point.domain.balance.port.PointBalanceTransactionStorePort
import dev.teamuts.point.domain.exppoint.model.PointEarningDetails
import dev.teamuts.point.domain.exppoint.model.PointTemplate
import dev.teamuts.point.domain.payment.dto.PaymentInPointView
import dev.teamuts.point.domain.payment.model.PaymentDetails
import dev.teamuts.shared.data.annotation.AppTransactional
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.stereotype.Service

private val log = KotlinLogging.logger {}

@Service
@AppTransactional
class PointBalanceTransactionService(
  private val pointBalanceTransactionStorePort: PointBalanceTransactionStorePort,
  private val pointBalanceTransactionReaderPort: PointBalanceTransactionReaderPort,
) {
  @AppTransactional
  fun createEarnTransaction(
    pointBalance: PointBalance,
    pointTemplate: PointTemplate,
    payment: PaymentDetails,
    pointEarning: PointEarningDetails,
  ): PointBalanceTransaction {
    // Calculate exp points based on the point earning.
    val earningPoint = pointEarning.calculatePoint(payment.payAmount)

    // Calculate issuance points based on the point template
    val issuancePoint =
      pointTemplate.calculateIssuancePoint(
        baseAmount = payment.payAmount,
        dateTime = requireNotNull(payment.pgCompletedAt),
      )

    if (issuancePoint != earningPoint) {
      // Alert the difference to channel.
      log.error {
        "issuancePoint ($issuancePoint) and earningPoint ($earningPoint) are different, so earningPoint will be used."
      }
    }

    // retrieve the latest tx for the point balance to calculate the after balance amount
    val latestTransaction =
      pointBalanceTransactionReaderPort.retrieveLatestOneOrNullByBalanceId(pointBalance.id)

    val earnPointTransaction =
      PointBalanceTransaction.earnExpPoints(
        pointBalance = pointBalance,
        earningPoint = earningPoint,
        paymentType = payment.paymentType,
        payTransactionId = payment.paymentId.toString(),
        latestTransaction = latestTransaction,
      )

    return pointBalanceTransactionStorePort.store(earnPointTransaction)
  }

  @AppTransactional
  fun createRedeemTransaction(
    pointBalance: PointBalance,
    payment: PaymentInPointView,
  ): PointBalanceTransaction {
    // retrieve the latest tx for the point balance to calculate the after balance amount
    val latestTransaction =
      pointBalanceTransactionReaderPort.retrieveLatestOneOrNullByBalanceId(pointBalance.id)

    val redeemPointTransaction =
      PointBalanceTransaction.redeemPoints(
        pointBalance = pointBalance,
        payment = payment,
        latestTransaction = latestTransaction,
      )

    return pointBalanceTransactionStorePort.store(redeemPointTransaction)
  }

  fun getPointTransaction(
    balance: PointBalance,
    transactionType: BalanceTransactionType,
    payTransactionId: String,
  ): PointBalanceTransaction? {
    return pointBalanceTransactionReaderPort.retrieveOrNullByBalanceIdAndParams(
      balanceId = balance.id,
      transactionType = transactionType,
      payTransactionId = payTransactionId,
    )
  }

  fun getPointTransaction(
    transactionId: Long,
  ): PointBalanceTransaction? {
    return pointBalanceTransactionReaderPort.retrieveOrNullById(transactionId)
  }
}
