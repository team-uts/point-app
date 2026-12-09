package dev.teamuts.point.app.api

import dev.teamuts.point.app.api.dto.PointBalanceDtoMapper
import dev.teamuts.point.app.api.dto.PointUsageValidationRequestParam
import dev.teamuts.point.domain.balance.dto.app.PointBalanceInfo
import dev.teamuts.point.domain.balance.usecase.GetPointBalanceUsageValidationUseCase
import dev.teamuts.shared.http.response.ApiCommonResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@Tag(name = "Point Balance API", description = "Point Balance Domain")
@RestController
@RequestMapping("/v1/point-balances")
class PointBalanceApiController(
  private val getPointBalanceUsageValidationUseCase: GetPointBalanceUsageValidationUseCase,
  private val pointBalanceDtoMapper: PointBalanceDtoMapper,
) {

  @Operation(
    summary = "Get Point Usage Validation",
    description = "Get point usage validation information for a member",
  )
  @GetMapping("/usage/validation")
  fun getPointUsageValidation(
    @ModelAttribute param: PointUsageValidationRequestParam,
  ): ApiCommonResponse<PointBalanceInfo.PointUsageValidation> {
    val command = pointBalanceDtoMapper.of(param)

    val result = getPointBalanceUsageValidationUseCase.execute(command)

    return ApiCommonResponse.success(result)
  }
}
