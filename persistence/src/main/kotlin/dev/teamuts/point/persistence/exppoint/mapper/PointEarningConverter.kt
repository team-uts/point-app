package dev.teamuts.point.persistence.exppoint.mapper

import dev.teamuts.point.domain.exppoint.model.PointEarning
import dev.teamuts.point.persistence.exppoint.entity.PointEarningJpaEntity
import dev.teamuts.point.persistence.task.entity.ProcessingTaskJpaEntity
import org.springframework.stereotype.Component

@Component
class PointEarningConverter {
  fun convertToJpaEntity(
    model: PointEarning,
    processingTask: ProcessingTaskJpaEntity,
  ): PointEarningJpaEntity {
    return PointEarningJpaEntity.of(model, processingTask)
  }

  fun convertToDomainModel(entity: PointEarningJpaEntity): PointEarning {
    return PointEarning.fromDatabase(
      id = entity.id,
      memberId = entity.memberId,
      processingTaskId = entity.processingTask.id,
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
