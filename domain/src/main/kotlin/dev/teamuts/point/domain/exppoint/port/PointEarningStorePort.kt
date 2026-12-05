package dev.teamuts.point.domain.exppoint.port

import dev.teamuts.point.domain.exppoint.model.PointEarning

interface PointEarningStorePort {
  fun store(pointEarning: PointEarning): PointEarning
}
