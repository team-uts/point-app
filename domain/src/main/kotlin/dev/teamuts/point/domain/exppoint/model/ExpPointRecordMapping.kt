package dev.teamuts.point.domain.exppoint.model

import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal

@DomainModel
class ExpPointRecordMapping
private constructor(
  id: Long,
  sourceType: ModelSourceType,
  val pointTransactionId: Long,
  val expPointRecordId: Long,
  val amount: Point,
) : BaseIdentifiableModel<Long>(id, sourceType) {
  companion object {
    fun newMapping(
      expPointRecord: ExpPointRecord,
      pointTransaction: PointBalanceTransaction,
      point: Point,
    ): ExpPointRecordMapping {
      return ExpPointRecordMapping(
        id = 0L,
        sourceType = ModelSourceType.LOGIC,
        pointTransactionId = pointTransaction.id,
        expPointRecordId = expPointRecord.id,
        amount = point,
      )
    }

    fun fromDatabase(
      id: Long,
      pointTransactionId: Long,
      expPointRecordId: Long,
      amount: BigDecimal,
      currency: Currency,
    ): ExpPointRecordMapping {
      return ExpPointRecordMapping(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        pointTransactionId = pointTransactionId,
        expPointRecordId = expPointRecordId,
        amount = Point.of(amount, currency),
      )
    }
  }
}
