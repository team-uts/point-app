package dev.teamuts.point.domain.balance.constant

enum class BalanceTransactionType(
  private val operationType: BalanceOperationType,
) {
  EARN(operationType = BalanceOperationType.CREDIT),
  REDEEM(operationType = BalanceOperationType.DEBIT),
  ADJUSTMENT(operationType = BalanceOperationType.BOTH);

  fun resolveOperationType(
    requestType: BalanceOperationType = BalanceOperationType.BOTH,
  ): BalanceOperationType {
    if (requestType.isBoth().not()) {
      return requestType
    }

    check(this.operationType.isBoth().not())

    return this.operationType
  }
}
