package dev.teamuts.point.domain.exppoint.model

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.point.domain.common.model.Point
import dev.teamuts.point.domain.exppoint.constant.ExpPointRecordStatus
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.shared.utils.AppTimeUtils
import java.math.BigDecimal
import java.time.ZonedDateTime

@DomainModel
class ExpPointRecord
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  val balanceId: Long,
  val ownerType: OwnerType,
  val pointTransactionId: Long,
  val pointTemplateId: Long,
  val totalAmount: Point,
  val remainingAmount: Point,
  val expiresAt: ZonedDateTime,
  expiredAt: ZonedDateTime?,
  status: ExpPointRecordStatus,
) : BaseIdentifiableModel<Long>(id, sourceType) {
  var expiredAt: ZonedDateTime? = expiredAt
    private set

  var status: ExpPointRecordStatus = status
    private set

  val currency: Currency = totalAmount.currency

  companion object {
    fun newRecord(
      pointTransaction: PointBalanceTransaction,
      pointTemplate: PointTemplate,
    ): ExpPointRecord {
      return ExpPointRecord(
        sourceType = ModelSourceType.LOGIC,
        balanceId = pointTransaction.balanceId,
        ownerType = pointTransaction.ownerType,
        pointTransactionId = pointTransaction.id,
        pointTemplateId = pointTemplate.id,
        totalAmount = pointTransaction.balanceAmount.expAmount,
        remainingAmount = pointTransaction.balanceAmount.expAmount,
        expiresAt = pointTemplate.calculateExpirationDate(baseDateTime = AppTimeUtils.getNowTime()),
        expiredAt = null,
        status = ExpPointRecordStatus.ACTIVE,
      )
    }

    fun fromDatabase(
      id: Long,
      balanceId: Long,
      ownerType: OwnerType,
      pointTransactionId: Long,
      pointTemplateId: Long,
      totalAmount: BigDecimal,
      remainingAmount: BigDecimal,
      currency: Currency,
      expiresAt: ZonedDateTime,
      expiredAt: ZonedDateTime?,
      status: ExpPointRecordStatus,
    ): ExpPointRecord {
      return ExpPointRecord(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        balanceId = balanceId,
        ownerType = ownerType,
        pointTransactionId = pointTransactionId,
        pointTemplateId = pointTemplateId,
        totalAmount = Point.of(amount = totalAmount, currency = currency),
        remainingAmount = Point.of(amount = remainingAmount, currency = currency),
        expiresAt = expiresAt,
        expiredAt = expiredAt,
        status = status,
      )
    }
  }
}
