package dev.teamuts.point.app.api

import dev.teamuts.point.app.api.dto.GetPointBalanceTransactionParam
import dev.teamuts.point.app.api.dto.PointBalanceDtoMapper
import dev.teamuts.point.app.api.dto.PointBalancePath
import dev.teamuts.point.domain.balance.dto.app.PointBalanceInfo
import dev.teamuts.point.domain.balance.dto.app.PointBalanceTransactionInfo
import dev.teamuts.point.domain.balance.usecase.GetPointBalanceTransactionUseCase
import dev.teamuts.point.domain.balance.usecase.GetPointBalanceUsageValidationUseCase
import dev.teamuts.shared.domain.model.Point
import dev.teamuts.shared.http.response.ApiCommonResponse
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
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
    path: PointBalancePath,
    @RequestParam("pointAmount") pointAmount: BigDecimal,
  ): ApiCommonResponse<PointBalanceInfo.PointUsageValidation> {
    val pointBalanceUnique = pointBalanceDtoMapper.of(path)

    val result =
      getPointBalanceUsageValidationUseCase.execute(
        pointBalanceUnique = pointBalanceUnique,
        pointAmount = Point.of(pointAmount, path.currency),
      )

    return ApiCommonResponse.success(result)
  }

  @Operation(
    summary = "Get Point Transaction",
    description = "Get point transaction information for a member",
  )
  @GetMapping("/{memberId}/{ownerType}/{currency}/transactions")
  fun getPointTransaction(
    path: PointBalancePath,
    @Valid @ModelAttribute param: GetPointBalanceTransactionParam,
  ): ApiCommonResponse<PointBalanceTransactionInfo.GetPointBalanceTransaction> {
    val pointBalanceUnique = pointBalanceDtoMapper.of(path)
    val query = pointBalanceDtoMapper.of(param)

    val result =
      getPointBalanceTransactionUseCase.execute(
        pointBalanceUnique = pointBalanceUnique,
        query = query,
      )

    return ApiCommonResponse.success(result)
  }

  @Operation(
    summary = "Get Point Transaction by Tx ID",
    description = "Get point transaction information for a member By transaction id",
  )
  @GetMapping("/{memberId}/{ownerType}/{currency}/transactions/{transactionId}")
  fun getPointTransactionByTransactionId(
    path: PointBalancePath,
    @PathVariable("transactionId") transactionId: Long,
  ): ApiCommonResponse<PointBalanceTransactionInfo.GetPointBalanceTransaction> {
    val pointBalanceUnique = pointBalanceDtoMapper.of(path)

    val result =
      getPointBalanceTransactionUseCase.execute(
        pointBalanceUnique = pointBalanceUnique,
        transactionId = transactionId,
      )

    return ApiCommonResponse.success(result)
  }
}
