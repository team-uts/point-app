package dev.teamuts.point.app.api

import dev.teamuts.point.app.api.dto.PointBalanceDtoMapper
import dev.teamuts.point.app.api.dto.PointUsageValidationRequestParam
import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.dto.app.PointBalanceInfo
import dev.teamuts.point.domain.balance.usecase.GetPointBalanceUsageValidationUseCase
import dev.teamuts.shared.http.response.ApiCommonResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*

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
  @GetMapping("/{memberId}/{ownerType}/usage/validation")
  fun getPointUsageValidation(
    @PathVariable("memberId") memberId: Long,
    @PathVariable("ownerType") ownerType: OwnerType,
    @ModelAttribute param: PointUsageValidationRequestParam,
  ): ApiCommonResponse<PointBalanceInfo.PointUsageValidation> {
    val command =
      pointBalanceDtoMapper.of(
        memberId = memberId,
        ownerType = ownerType,
        request = param,
      )

    val result = getPointBalanceUsageValidationUseCase.execute(command)

    return ApiCommonResponse.success(result)
  }

  @GetMapping("/{memberId}/{ownerType}/transactions")
  fun getPointTransaction(
    @PathVariable("memberId") memberId: Long,
    @PathVariable("ownerType") ownerType: OwnerType,
    @RequestParam payTransactionId: String,
  ) {}
}
