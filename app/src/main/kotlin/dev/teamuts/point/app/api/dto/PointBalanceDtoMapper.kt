package dev.teamuts.point.app.api.dto

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.dto.app.PointBalanceCommand
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal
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
    expression = "java(Point.of(pointAmount, currency))",
  )
  fun of(
    memberId: Long,
    ownerType: OwnerType,
    currency: Currency,
    pointAmount: BigDecimal,
  ): PointBalanceCommand.PointUsageValidation
}
