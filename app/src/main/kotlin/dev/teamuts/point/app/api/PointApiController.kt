package dev.teamuts.point.app.api

import dev.teamuts.point.app.api.dto.PointDtoMapper
import dev.teamuts.point.app.api.dto.PointRedeemRequestDto
import dev.teamuts.point.domain.point.dto.PointInfo
import dev.teamuts.point.domain.point.usecase.RedeemPointsUseCase
import dev.teamuts.shared.http.response.ApiCommonResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(name = "Point API", description = "Point Domain")
@RestController
@RequestMapping("/v1/points")
class PointApiController(
  private val redeemPointsUseCase: RedeemPointsUseCase,
  private val pointDtoMapper: PointDtoMapper,
) {
  @Operation(
    summary = "Redeem Points",
    description = "Redeem points for a member to use",
  )
  @PostMapping("/redeem")
  fun redeemPoints(
    @RequestBody request: PointRedeemRequestDto,
  ): ApiCommonResponse<PointInfo.PointRedeemedCompleted> {
    val command = pointDtoMapper.of(request)

    val result = redeemPointsUseCase.execute(command)

    return ApiCommonResponse.success(result)
  }
}
