package dev.teamuts.point.domain.exppoint.model

import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.shared.domain.model.Money
import java.math.BigDecimal

@DomainModel
class ExpPointRecordMapping
private constructor(
  id: Long,
  sourceType: ModelSourceType,
  val pointTransactionId: Long,
  val expPointRecordId: Long,
  val amount: Money,
) : BaseIdentifiableModel<Long>(id, sourceType) {
  companion object {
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
        amount = Money.of(amount, currency),
      )
    }
  }
}
