package dev.teamuts.point.app.api.dto

import jakarta.validation.constraints.NotBlank

data class GetPointBalanceTransactionParam(
  val paymentType: String,
  @field:NotBlank val payTransactionId: String,
)
