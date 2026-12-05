package dev.teamuts.point.domain.exppoint.model

import dev.teamuts.point.domain.exppoint.constant.PointEarningType
import dev.teamuts.point.domain.exppoint.constant.PointIssuanceAmountType
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.shared.domain.model.Percentage
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal

/**
 * Represents a point earning record for a member based on a processing task and point template. It
 * is associated with [ProcessingTask].
 *
 * Records a point earning and snapshots the issuance amount settings from its [PointTemplate],
 * because the issuance amount is sensitive to users in terms of service reliability and quality.
 * (It also depends on the business policy.)
 */
@DomainModel
class PointEarning
private constructor(
  id: Long,
  sourceType: ModelSourceType,
  override val memberId: Long,
  val processingTaskId: Long,
  override val earningType: PointEarningType,
  override val pointTemplateId: Long,
  override val issuanceAmountType: PointIssuanceAmountType,
  override val issuancePercentage: Percentage,
  override val issuanceAmount: Point,
  override val maxIssuanceAmount: Point,
) : BaseIdentifiableModel<Long>(id, sourceType), PointEarningDetails {
  override val issuanceCurrency: Currency
    get() = this.issuanceAmount.currency

  companion object {
    fun membership(processingTask: ProcessingTask, pointTemplate: PointTemplate): PointEarning {
      return PointEarning(
        id = 0L,
        sourceType = ModelSourceType.LOGIC,
        memberId = processingTask.getPaymentMemberId(),
        processingTaskId = processingTask.id,
        earningType = PointEarningType.MEMBERSHIP,
        pointTemplateId = pointTemplate.id,
        issuanceAmountType = pointTemplate.issuanceAmountType,
        issuancePercentage = pointTemplate.issuancePercentage ?: Percentage.ZERO,
        issuanceAmount = pointTemplate.issuanceAmount,
        maxIssuanceAmount = pointTemplate.maxIssuanceAmount,
      )
    }

    fun fromDatabase(
      id: Long,
      memberId: Long,
      processingTaskId: Long,
      earningType: PointEarningType,
      pointTemplateId: Long,
      issuanceType: PointIssuanceAmountType,
      percentage: BigDecimal?,
      amount: BigDecimal,
      maxAmount: BigDecimal,
      currency: Currency,
    ): PointEarning {
      return PointEarning(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        memberId = memberId,
        processingTaskId = processingTaskId,
        earningType = earningType,
        pointTemplateId = pointTemplateId,
        issuanceAmountType = issuanceType,
        issuancePercentage = percentage?.let { Percentage.of(it) } ?: Percentage.ZERO,
        issuanceAmount = Point.of(amount, currency),
        maxIssuanceAmount = Point.of(maxAmount, currency),
      )
    }
  }

  fun copy(): PointEarning {
    return PointEarning(
      id = this.id,
      sourceType = this.sourceType,
      memberId = this.memberId,
      processingTaskId = this.processingTaskId,
      earningType = this.earningType,
      pointTemplateId = this.pointTemplateId,
      issuanceAmountType = this.issuanceAmountType,
      issuancePercentage = this.issuancePercentage,
      issuanceAmount = this.issuanceAmount,
      maxIssuanceAmount = this.maxIssuanceAmount,
    )
  }
}
