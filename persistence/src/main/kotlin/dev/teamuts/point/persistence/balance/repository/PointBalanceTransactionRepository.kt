package dev.teamuts.point.persistence.balance.repository

import dev.teamuts.point.domain.balance.constant.BalanceTransactionType
import dev.teamuts.point.persistence.balance.entity.PointBalanceJpaEntity
import dev.teamuts.point.persistence.balance.entity.PointBalanceTransactionJpaEntity
import org.springframework.data.jpa.repository.JpaRepository

interface PointBalanceTransactionRepository :
  JpaRepository<PointBalanceTransactionJpaEntity, Long> {
  fun findTopByBalanceOrderByCreatedAtDesc(
    balance: PointBalanceJpaEntity,
  ): PointBalanceTransactionJpaEntity?

  fun findByBalanceAndTransactionTypeAndPayTransactionId(
    balance: PointBalanceJpaEntity,
    transactionType: BalanceTransactionType,
    payTransactionId: String,
  ): PointBalanceTransactionJpaEntity?
}
