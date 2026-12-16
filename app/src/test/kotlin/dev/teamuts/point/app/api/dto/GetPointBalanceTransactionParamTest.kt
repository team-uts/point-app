package dev.teamuts.point.app.api.dto

import jakarta.validation.Validation
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class GetPointBalanceTransactionParamTest {
  @Test
  fun `requires a non-blank payment transaction ID`() {
    val param =
      GetPointBalanceTransactionParam(
        paymentType = "TAXI_FARE",
        payTransactionId = "pay-123",
      )
    Validation.buildDefaultValidatorFactory().use { factory ->
      val validator = factory.validator
      assertTrue(validator.validate(param).isEmpty())
      for (id in listOf("", " ", "\t")) {
        val violations = validator.validate(param.copy(payTransactionId = id))
        assertEquals("payTransactionId", violations.single().propertyPath.toString())
      }
    }
  }
}
