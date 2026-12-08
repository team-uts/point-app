package dev.teamuts.point.domain.exppoint.port

import dev.teamuts.point.domain.exppoint.model.PointEarning

interface PointEarningReaderPort {
  fun retrieveByProcessingTaskId(processingTaskId: Long): PointEarning
}
