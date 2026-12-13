package dev.teamuts.point.domain.exppoint.model

import dev.teamuts.shared.domain.model.BaseIdentifiableModelCollection
import dev.teamuts.shared.domain.model.Point
import dev.teamuts.shared.utils.AbstractMoneyUtils

class ExpPointRecords(records: List<ExpPointRecord>) :
  BaseIdentifiableModelCollection<Long, ExpPointRecord>(records) {
  companion object {
    fun ofOrEmpty(records: List<ExpPointRecord>): ExpPointRecords {
      return ExpPointRecords(records)
    }
  }

  /**
   * Records the used points for each ExpPointRecord in the collection.
   *
   * >> Total used points: 2,000
   *
   * | id  | totalAmount | remainingAmount | expiresAt  | usedPoint | afterRemaining |
   * |-----|-------------|-----------------|------------|-----------|----------------|
   * | 1   | 1,000       | 1,000           | 2024-01-01 | 1,000     | 0              |
   * | 2   | 1,500       | 1,500           | 2024-02-01 | 1,000     | 500            |
   * | 3   | 500         | 500             | 2024-03-01 | 0         | 500            |
   */
  fun recordUsedPointForEach(
    usedPoint: Point,
    recordProcess: (ExpPointRecord, Point) -> Unit,
  ) {
    // sorting by expiresAt ascending (then by id ascending).
    val sortedList =
      elements()
        .sortedWith(
          compareBy<ExpPointRecord> { it.expiresAt }.thenBy { it.id },
        )

    var remainingUsedPoint = usedPoint

    sortedList.forEach { record ->
      if (remainingUsedPoint.isLessThanOrEqualToZero) {
        return
      }

      // usedPoint > remaining : record remaining and reduce usedPoint
      // usedPoint <= remaining : record usedPoint and set usedPoint to 0
      val eachUsedPoint = AbstractMoneyUtils.min(record.remainingAmount, remainingUsedPoint)

      // create mapping & update remaining amount in the point record
      recordProcess(record, eachUsedPoint)

      // subtract the used point from the remaining used point
      remainingUsedPoint = remainingUsedPoint.minus(eachUsedPoint)
    }
  }
}
