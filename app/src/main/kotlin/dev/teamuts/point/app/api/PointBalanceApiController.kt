package dev.teamuts.point.app.api

import dev.teamuts.point.app.api.dto.PointBalanceDtoMapper
import dev.teamuts.point.domain.balance.constant.BalanceTransactionType
import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.point.domain.balance.dto.app.PointBalanceInfo
import dev.teamuts.point.domain.balance.dto.app.PointBalanceTransactionInfo
import dev.teamuts.point.domain.balance.usecase.GetPointBalanceTransactionUseCase
import dev.teamuts.point.domain.balance.usecase.GetPointBalanceUsageValidationUseCase
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.http.response.ApiCommonResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import java.math.BigDecimal
import org.springframework.web.bind.annotation.*

@Tag(name = "Point Balance API", description = "Point Balance Domain")
@RestController
@RequestMapping("/v1/point-balances")
class PointBalanceApiController(
  private val getPointBalanceUsageValidationUseCase: GetPointBalanceUsageValidationUseCase,
  private val getPointBalanceTransactionUseCase: GetPointBalanceTransactionUseCase,
  private val pointBalanceDtoMapper: PointBalanceDtoMapper,
) {
  @Operation(
    summary = "Get Point Usage Validation",
    description = "Get point usage validation information for a member",
  )
  @GetMapping("/{memberId}/{ownerType}/{currency}/usage/validation")
  fun getPointUsageValidation(
    @PathVariable("memberId") memberId: Long,
    @PathVariable("ownerType") ownerType: OwnerType,
    @PathVariable("currency") currency: Currency,
    @RequestParam("pointAmount") pointAmount: BigDecimal,
  ): ApiCommonResponse<PointBalanceInfo.PointUsageValidation> {
    val command =
      pointBalanceDtoMapper.of(
        memberId = memberId,
        ownerType = ownerType,
        currency = currency,
        pointAmount = pointAmount,
      )

    val result = getPointBalanceUsageValidationUseCase.execute(command)

    return ApiCommonResponse.success(result)
  }

  @Operation(
    summary = "Get Point Transaction",
    description = "Get point transaction information for a member",
  )
  @GetMapping("/{memberId}/{ownerType}/{currency}/transactions")
  fun getPointTransaction(
    @PathVariable("memberId") memberId: Long,
    @PathVariable("ownerType") ownerType: OwnerType,
    @PathVariable("currency") currency: Currency,
    @RequestParam(name = "transactionId", required = false) transactionId: String?,
    @RequestParam("transactionType") transactionType: BalanceTransactionType,
    @RequestParam("payTransactionId") payTransactionId: String,
  ): ApiCommonResponse<PointBalanceTransactionInfo.GetPointBalanceTransaction> {
    val result =
      getPointBalanceTransactionUseCase.execute(
        memberId = memberId,
        ownerType = ownerType,
        currency = currency,
        transactionId = transactionId?.toLong(),
        transactionType = transactionType,
        payTransactionId = payTransactionId,
      )

    return ApiCommonResponse.success(result)
  }
}
