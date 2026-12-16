package dev.teamuts.point.persistence.balance.adapter

import dev.teamuts.point.domain.balance.model.PointBalance
import dev.teamuts.point.domain.balance.model.PointBalanceUnique
import dev.teamuts.point.domain.balance.port.PointBalanceReaderPort
import dev.teamuts.point.persistence.balance.mapper.PointBalanceConverter
import dev.teamuts.point.persistence.balance.repository.PointBalanceRepository
import dev.teamuts.shared.data.PersistenceErrorCode
import dev.teamuts.shared.data.PersistenceException
import dev.teamuts.shared.domain.annotation.PersistenceAdapter

@PersistenceAdapter
class PointBalanceReaderAdapter(
  private val pointBalanceRepository: PointBalanceRepository,
  private val pointBalanceConverter: PointBalanceConverter,
) : PointBalanceReaderPort {
  override fun retrieveOrNullByUnique(pointBalanceUnique: PointBalanceUnique): PointBalance? {
    return pointBalanceRepository
      .findByMemberIdAndOwnerTypeAndCurrency(
        memberId = pointBalanceUnique.memberId,
        ownerType = pointBalanceUnique.ownerType,
        currency = pointBalanceUnique.currency,
      )
      ?.let { entity ->
        pointBalanceConverter.convertToDomainModel(entity)
      }
  }

  override fun retrieveByIdWithLock(balanceId: Long): PointBalance {
    return pointBalanceRepository.findWithLockById(balanceId)?.let { entity ->
      pointBalanceConverter.convertToDomainModel(entity)
    } ?: throw PersistenceException.notFound(PointBalance::class.java, balanceId)
  }

  override fun retrieveByUnique(pointBalanceUnique: PointBalanceUnique): PointBalance {
    return pointBalanceRepository
      .findByMemberIdAndOwnerTypeAndCurrency(
        memberId = pointBalanceUnique.memberId,
        ownerType = pointBalanceUnique.ownerType,
        currency = pointBalanceUnique.currency,
      )
      ?.let { entity ->
        pointBalanceConverter.convertToDomainModel(entity)
      }
      ?: throw PersistenceException.of(
        PersistenceErrorCode.NOT_FOUND,
        "PointBalance not found for unique: $pointBalanceUnique",
      )
  }
}
