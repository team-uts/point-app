package dev.teamuts.point.domain.payment.model

import dev.teamuts.shared.utils.AppTimeUtils
import java.time.Instant
import java.time.LocalDateTime

class MsgQueueMetadata
private constructor(
  val topic: String,
  val kafkaPartition: Int?,
  val kafkaOffset: Long?,
  val eventRecordAt: LocalDateTime?,
) {
  companion object {
    fun fromKafka(topic: String, partition: Int, offset: Long, timestamp: Long): MsgQueueMetadata {
      return MsgQueueMetadata(
        topic = topic,
        kafkaPartition = partition,
        kafkaOffset = offset,
        // convert into UTC time.
        eventRecordAt =
          LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), AppTimeUtils.GLOBAL_ZONE_OFFSET),
      )
    }

    fun fromDatabase(
      topic: String,
      partition: Int?,
      offset: Long?,
      timestamp: LocalDateTime?,
    ): MsgQueueMetadata {
      return MsgQueueMetadata(
        topic = topic,
        kafkaPartition = partition,
        kafkaOffset = offset,
        eventRecordAt = timestamp,
      )
    }
  }
}
