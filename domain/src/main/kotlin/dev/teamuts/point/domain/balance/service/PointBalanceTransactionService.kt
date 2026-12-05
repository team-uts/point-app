package dev.teamuts.point.domain.balance.service

import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.point.domain.balance.port.PointBalanceTransactionStorePort
import dev.teamuts.point.domain.exppoint.model.PointEarningDetails
import dev.teamuts.point.domain.exppoint.model.PointTemplate
import dev.teamuts.point.domain.payment.model.PaymentDetails
import dev.teamuts.shared.data.annotation.AppTransactional
import io.github.oshai.kotlinlogging.KotlinLogging
import org.springframework.stereotype.Service

private val log = KotlinLogging.logger {}

@Service
@AppTransactional
class PointBalanceTransactionService(
  private val pointBalanceTransactionStorePort: PointBalanceTransactionStorePort,
) {
  // FIXME
  fun createEarnTransaction(
    pointBalance: PointBalance,
    pointTemplate: PointTemplate,
    payment: PaymentDetails,
    pointEarning: PointEarningDetails,
  ): PointBalanceTransaction {
    // Calculate exp points
    val earningPoint =
      pointEarning.calculatePoint(payment.payAmount).also {
        val issuancePoint =
          pointTemplate.calculateIssuancePoint(
            baseAmount = payment.payAmount,
            dateTime = requireNotNull(payment.pgCompletedAt),
          )

        if (issuancePoint != it) {
          // Alert the difference to channel.
          log.error {
            "issuancePoint ($issuancePoint) and earningPoint ($it) are different, so earningPoint will be used."
          }
        }
      }

    val earnPointTransaction =
      PointBalanceTransaction.earnPoints(
        pointBalance = pointBalance,
        earningPoint = earningPoint,
        paymentType = payment.paymentType,
        payTransactionId = payment.paymentId.toString(),
      )

    return pointBalanceTransactionStorePort.store(earnPointTransaction)
  }
}
