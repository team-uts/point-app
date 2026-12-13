package dev.teamuts.point.app.api.dto

import dev.teamuts.point.domain.payment.model.PaymentData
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
  fun of(request: PointRedeemRequest): PointCommand.RedeemPoints {
    return PointCommand.RedeemPoints(
      memberId = request.memberId,
      ownerType = request.ownerType,
      payment = toPaymentData(request),
    )
  }

  @Mappings(
    Mapping(target = "refundId", ignore = true),
    Mapping(
      target = "payAmount",
      expression = "java(Money.of(request.getPayAmount(), request.getCurrency()))",
    ),
    Mapping(
      target = "pointAmount",
      expression = "java(Point.of(request.getPointAmount(), request.getCurrency()))",
    ),
  )
  fun toPaymentData(request: PointRedeemRequest): PaymentData
}
