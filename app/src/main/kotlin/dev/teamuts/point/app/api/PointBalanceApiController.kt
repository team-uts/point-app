package dev.teamuts.point.app.api

import dev.teamuts.point.app.api.dto.PointBalanceDtoMapper
import dev.teamuts.point.app.api.dto.PointUsageValidationRequestParam
import dev.teamuts.point.domain.balance.dto.app.PointBalanceInfo
import dev.teamuts.point.domain.balance.usecase.GetPointBalanceUsageValidationUseCase
import dev.teamuts.shared.http.response.ApiCommonResponse
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/v1/point-balances")
class PointBalanceApiController(
  private val getPointBalanceUsageValidationUseCase: GetPointBalanceUsageValidationUseCase,
  private val pointBalanceDtoMapper: PointBalanceDtoMapper,
) {

  @GetMapping("/usage/validation")
  fun getPointUsageValidation(
    @ModelAttribute param: PointUsageValidationRequestParam,
  ): ApiCommonResponse<PointBalanceInfo.PointUsageValidation> {
    val command = pointBalanceDtoMapper.of(param)

    val result = getPointBalanceUsageValidationUseCase.execute(command)

    return ApiCommonResponse.success(result)
  }
}
