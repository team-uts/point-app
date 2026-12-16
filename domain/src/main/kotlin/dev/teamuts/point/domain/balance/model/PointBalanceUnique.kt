package dev.teamuts.point.domain.balance.model

import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.shared.domain.constant.Currency

class PointBalanceUnique(
  val memberId: Long,
  val ownerType: OwnerType,
  val currency: Currency,
) {
  companion object {
    fun of(
      memberId: Long,
      ownerType: OwnerType,
      currency: Currency,
    ): PointBalanceUnique {
      return PointBalanceUnique(
        memberId = memberId,
        ownerType = ownerType,
        currency = currency,
      )
    }
  }

  override fun toString(): String {
    return "PointBalanceUnique(memberId=$memberId, ownerType=$ownerType, currency=$currency)"
  }
}
