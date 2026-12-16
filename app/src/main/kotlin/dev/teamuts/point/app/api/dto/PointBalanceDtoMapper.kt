package dev.teamuts.point.app.api.dto

import dev.teamuts.point.domain.balance.dto.app.PointBalanceQuery
import dev.teamuts.point.domain.balance.model.PointBalanceUnique
import dev.teamuts.shared.domain.model.Point
import org.mapstruct.InjectionStrategy
import org.mapstruct.Mapper
import org.mapstruct.MappingConstants
import org.mapstruct.ReportingPolicy

@Mapper(
  componentModel = MappingConstants.ComponentModel.SPRING,
  injectionStrategy = InjectionStrategy.CONSTRUCTOR,
  unmappedTargetPolicy = ReportingPolicy.ERROR,
  imports = [Point::class],
)
interface PointBalanceDtoMapper {
  fun of(param: GetPointBalanceTransactionParam): PointBalanceQuery.GetPointBalanceTransaction

  fun of(path: PointBalancePath): PointBalanceUnique
}
