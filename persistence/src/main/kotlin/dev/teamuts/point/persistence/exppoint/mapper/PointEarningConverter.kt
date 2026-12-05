package dev.teamuts.point.persistence.exppoint.mapper

import dev.teamuts.point.domain.exppoint.model.PointEarning
import dev.teamuts.point.persistence.exppoint.entity.PointEarningJpaEntity
import org.springframework.stereotype.Component

@Component
class PointEarningConverter {
  fun convertToJpaEntity(model: PointEarning): PointEarningJpaEntity {
    return PointEarningJpaEntity.of(model)
  }

  fun convertToDomainModel(entity: PointEarningJpaEntity): PointEarning {
    return PointEarning.fromDatabase(
      id = entity.id,
      memberId = entity.memberId,
      processingTaskId = entity.processingTaskId,
      earningType = entity.earningType,
      pointTemplateId = entity.pointTemplateId,
      issuanceType = entity.issuanceType,
      percentage = entity.percentage,
      amount = entity.amount,
      maxAmount = entity.maxAmount,
      currency = entity.currency,
    )
  }
}
