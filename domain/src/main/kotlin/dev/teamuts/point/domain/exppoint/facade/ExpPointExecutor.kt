package dev.teamuts.point.domain.exppoint.facade

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.facade.PointBalanceFacade
import dev.teamuts.point.domain.balance.service.PointBalanceService
import dev.teamuts.point.domain.balance.service.PointBalanceTransactionService
import dev.teamuts.point.domain.exppoint.model.PointEarningDetails
import dev.teamuts.point.domain.exppoint.service.ExpPointRecordService
import dev.teamuts.point.domain.exppoint.service.PointTemplateService
import dev.teamuts.point.domain.payment.model.PaymentDetails
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.error.exception.ApiInternalException
import org.springframework.stereotype.Service

@Service
class ExpPointExecutor(
  private val pointBalanceService: PointBalanceService,
  private val pointBalanceFacade: PointBalanceFacade,
  private val pointTemplateService: PointTemplateService,
  private val pointBalanceTransactionService: PointBalanceTransactionService,
  private val expPointRecordService: ExpPointRecordService,
) {
  @AppTransactional
  @Throws(ApiInternalException::class)
  fun issueEarningPoints(
    memberId: Long,
    ownerType: OwnerType,
    paymentDetails: PaymentDetails,
    pointEarningDetails: PointEarningDetails,
  ) {
    // 1. Retrieve point balance
    val pointBalance =
      pointBalanceFacade.getOrCreatePointBalanceWithLock(
        memberId = memberId,
        ownerType = ownerType,
        currency = paymentDetails.payAmount.currency,
      )

    // 2. Retrieve point template
    val pointTemplate =
      pointTemplateService.getPointTemplate(id = pointEarningDetails.pointTemplateId)

    // 3. Create new point transaction (EARN)
    val pointTransaction =
      pointBalanceTransactionService.createEarnTransaction(
        pointBalance = pointBalance,
        pointTemplate = pointTemplate,
        payment = paymentDetails,
        pointEarning = pointEarningDetails,
      )

    // 4. Create exp point record.
    expPointRecordService.createNewPointRecord(
      pointTransaction = pointTransaction,
      pointTemplate = pointTemplate,
    )

    // 5. Update point balance
    pointBalanceService.updateBalanceAfterPointProcess(
      pointBalance = pointBalance,
      pointTransaction = pointTransaction,
    )
  }
}
