package dev.teamuts.point.domain.exppoint.facade

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.facade.PointBalanceFacade
import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.point.domain.balance.model.PointBalanceUnique
import dev.teamuts.point.domain.balance.service.PointBalanceService
import dev.teamuts.point.domain.balance.service.PointBalanceTransactionService
import dev.teamuts.point.domain.exppoint.model.ExpPointRecord
import dev.teamuts.point.domain.exppoint.model.PointEarningDetails
import dev.teamuts.point.domain.exppoint.service.ExpPointRecordMappingService
import dev.teamuts.point.domain.exppoint.service.ExpPointRecordService
import dev.teamuts.point.domain.exppoint.service.PointTemplateService
import dev.teamuts.point.domain.payment.model.PaymentDetails
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.domain.model.Point
import java.time.ZonedDateTime
import org.springframework.stereotype.Service

@Service
class ExpPointExecutor(
  private val pointBalanceService: PointBalanceService,
  private val pointBalanceFacade: PointBalanceFacade,
  private val pointTemplateService: PointTemplateService,
  private val pointBalanceTransactionService: PointBalanceTransactionService,
  private val expPointRecordService: ExpPointRecordService,
  private val expPointRecordMappingService: ExpPointRecordMappingService,
) {
  @AppTransactional
  fun issueEarningPoints(
    memberId: Long,
    ownerType: OwnerType,
    paymentDetails: PaymentDetails,
    pointEarningDetails: PointEarningDetails,
  ) {
    // 1. Retrieve point balance
    val pointBalance =
      pointBalanceFacade.getOrCreatePointBalanceWithLock(
        pointBalanceUnique =
          PointBalanceUnique.of(
            memberId = memberId,
            ownerType = ownerType,
            currency = paymentDetails.payAmount.currency,
          ),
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

  @AppTransactional
  fun recordUseExpPoints(
    pointBalance: PointBalance,
    pointTransaction: PointBalanceTransaction,
    usedAt: ZonedDateTime,
  ) {
    // if the balance didn't use any exp points, then just end.
    if (pointTransaction.hasExpPoints().not()) {
      return
    }

    // get all usable exp point records for the point balance. (with lock)
    val expPointRecords =
      expPointRecordService.getUsableExpPointRecordsWithLock(
        balanceId = pointBalance.id,
        usedAt = usedAt,
      )

    expPointRecords.recordUsedPointForEach(
      usedPoint = pointTransaction.expAmount,
    ) { expPointRecord: ExpPointRecord, eachUsedPoint: Point ->
      // create expirable point record mapping
      expPointRecordMappingService.createNewMapping(
        expPointRecord = expPointRecord,
        pointTransaction = pointTransaction,
        point = eachUsedPoint,
      )

      // update expirable point record
      expPointRecordService.updateRemainingPointAfterUse(
        expPointRecord = expPointRecord,
        usedPoint = eachUsedPoint,
      )
    }
  }
}
