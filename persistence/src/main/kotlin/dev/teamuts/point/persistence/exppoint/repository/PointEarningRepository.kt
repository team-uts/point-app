package dev.teamuts.point.persistence.exppoint.repository

import dev.teamuts.point.persistence.exppoint.entity.PointEarningJpaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface PointEarningRepository : JpaRepository<PointEarningJpaEntity, Long> {
  fun findAllByProcessingTaskId(processingTaskId: Long): List<PointEarningJpaEntity>
}
