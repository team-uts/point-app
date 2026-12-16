package dev.teamuts.point.app.api.dto

import dev.teamuts.point.domain.payment.dto.PaymentData
import dev.teamuts.point.domain.point.dto.PointCommand
import dev.teamuts.shared.domain.model.Money
import dev.teamuts.shared.domain.model.Point
import org.mapstruct.*

@Mapper(
  componentModel = MappingConstants.ComponentModel.SPRING,
  injectionStrategy = InjectionStrategy.CONSTRUCTOR,
  unmappedTargetPolicy = ReportingPolicy.ERROR,
  imports = [Money::class, Point::class],
)
interface PointDtoMapper {
  fun of(request: PointRedeemRequestDto): PointCommand.RedeemPoints {
    return PointCommand.RedeemPoints(
      memberId = request.memberId,
      ownerType = request.ownerType,
      payment = toPaymentData(request),
      pgTransactedAt = request.pgTransactedAt,
    )
  }

  @Mappings(
    Mapping(
      target = "payAmount",
      expression = "java(Money.of(request.getPayAmount(), request.getCurrency()))",
    ),
    Mapping(
      target = "pointAmount",
      expression = "java(Point.of(request.getPointAmount(), request.getCurrency()))",
    ),
  )
  fun toPaymentData(request: PointRedeemRequestDto): PaymentData
}
