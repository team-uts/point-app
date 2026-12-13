package dev.teamuts.point.persistence.balance.adapter

import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.PointBalanceTransaction
import dev.teamuts.point.domain.balance.port.PointBalanceTransactionReaderPort
import dev.teamuts.point.persistence.balance.mapper.PointBalanceTransactionConverter
import dev.teamuts.point.persistence.balance.repository.PointBalanceRepository
import dev.teamuts.point.persistence.balance.repository.PointBalanceTransactionRepository
import dev.teamuts.shared.data.PersistenceException
import dev.teamuts.shared.domain.annotation.PersistenceAdapter
import org.springframework.data.repository.findByIdOrNull

@PersistenceAdapter
class PointBalanceTransactionReaderAdapter(
  private val pointBalanceRepository: PointBalanceRepository,
  private val pointBalanceTransactionRepository: PointBalanceTransactionRepository,
  private val pointBalanceTransactionConverter: PointBalanceTransactionConverter,
) : PointBalanceTransactionReaderPort {
  override fun retrieveLatestOneOrNullByBalanceId(balanceId: Long): PointBalanceTransaction? {
    val balanceEntity =
      pointBalanceRepository.findByIdOrNull(balanceId)
        ?: throw PersistenceException.notFound(
          PointBalance::class.java,
          balanceId,
        )

    return pointBalanceTransactionRepository
      .findTopByBalanceOrderByCreatedAtDesc(
        balance = balanceEntity,
      )
      ?.let { entity ->
        return pointBalanceTransactionConverter.convertToDomainModel(entity)
      }
  }
}
