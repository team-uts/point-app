package dev.teamuts.point.domain.point.constant

import dev.teamuts.point.domain.balance.model.sub.PointBalanceAmount
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.model.Point
import java.math.BigDecimal
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatIllegalStateException
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class PointDebitOrderRuleTest {
  @ParameterizedTest
  @CsvSource(
    // exp, adjust, cash, debit, expected exp, expected adjust, expected cash
    "500, 300, 400, 0,      0,   0,    0",
    "500, 300, 400, 200,    200, 0,    0",
    "500, 300, 400, 500,    500, 0,    0",
    "500, 300, 400, 500.01, 500, 0.01, 0",
    "500, 300, 400, 800,    500, 300,  0",
    "500, 300, 400, 1000,   500, 300,  200",
    "500, 300, 400, 1200,   500, 300,  400",
    "500, 300, 100, 1000,   500, 400,  100",
    "0,   0,   0,   100,    0,   100,  0",
    "0,   -50, 100, 75,     0,   0,    75",
    "0,   -50, 100, 125,    0,   25,   100",
  )
  fun `BASIC debits exp then adjust then cash and assigns any shortfall to adjust`(
    exp: BigDecimal,
    adjust: BigDecimal,
    cash: BigDecimal,
    debit: BigDecimal,
    expectedExp: BigDecimal,
    expectedAdjust: BigDecimal,
    expectedCash: BigDecimal,
  ) {
    val balance =
      PointBalanceAmount.of(
        cashAmount = cash,
        expAmount = exp,
        adjustAmount = adjust,
        currency = Currency.AUD,
      )

    val result =
      PointDebitOrderRule.BASIC.calculateDebitBalanceAmount(balance, Point.of(debit, Currency.AUD))

    val expected =
      PointBalanceAmount.of(
        cashAmount = expectedCash,
        expAmount = expectedExp,
        adjustAmount = expectedAdjust,
        currency = Currency.AUD,
      )
    assertThat(result).isEqualTo(expected)
  }

  @Test
  fun `BASIC rejects a debit in a different currency`() {
    val balance = PointBalanceAmount.zero(Currency.AUD)
    val debit = Point.of(BigDecimal.ONE, Currency.USD)

    assertThatIllegalStateException().isThrownBy {
      PointDebitOrderRule.BASIC.calculateDebitBalanceAmount(balance, debit)
    }
  }
}
