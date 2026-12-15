package dev.teamuts.point.app.api.dto

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.dto.app.PointBalanceCommand
import dev.teamuts.shared.domain.model.Point
import org.mapstruct.*

@Mapper(
  componentModel = MappingConstants.ComponentModel.SPRING,
  injectionStrategy = InjectionStrategy.CONSTRUCTOR,
  unmappedTargetPolicy = ReportingPolicy.ERROR,
  imports = [Point::class],
)
interface PointBalanceDtoMapper {
  @Mapping(
    target = "pointAmount",
    expression = "java(Point.of(request.getPointAmount(), request.getCurrency()))",
  )
  fun of(
    memberId: Long,
    ownerType: OwnerType,
    request: PointUsageValidationRequestParam,
  ): PointBalanceCommand.PointUsageValidation
}
