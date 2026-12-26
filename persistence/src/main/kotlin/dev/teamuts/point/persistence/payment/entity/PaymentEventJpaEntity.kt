package dev.teamuts.point.persistence.payment.entity

import dev.teamuts.point.domain.payment.constant.PaymentEventStatus
import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.constant.PaymentStatus
import dev.teamuts.point.domain.payment.model.PaymentEvent
import dev.teamuts.point.persistence.common.entity.BaseTimeEntity
import dev.teamuts.shared.data.constant.DatabaseNaming.PREFIX_UNIQUE
import dev.teamuts.shared.domain.constant.Currency
import jakarta.persistence.*
import java.math.BigDecimal
import java.time.LocalDateTime
import java.time.ZonedDateTime
import org.hibernate.annotations.DynamicUpdate
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

private const val TABLE_ABBR = "pe"

@DynamicUpdate
@Entity
@Table(
  catalog = "point",
  name = "payment_events",
  uniqueConstraints =
    [
      UniqueConstraint(
        name = "${PREFIX_UNIQUE}_${TABLE_ABBR}_producereventid",
        columnNames = ["producer_event_id"],
      ),
    ],
)
class PaymentEventJpaEntity
protected constructor(
  producerEventId: Long,
  topic: String,
  kafkaPartition: Int?,
  kafkaOffset: Long?,
  eventRecordAt: LocalDateTime?,
  status: PaymentEventStatus,
  type: PaymentEventType,
  paymentId: Long,
  memberId: Long,
  orderId: Long,
  extOrderNum: String,
  serviceType: String,
  paymentType: String,
  paymentStatus: PaymentStatus,
  payAmount: BigDecimal,
  pointAmount: BigDecimal,
  currency: Currency,
  payMethodType: String,
  extPayProvider: String,
  payCompletedAt: ZonedDateTime?,
) : BaseTimeEntity() {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false, columnDefinition = "BIGINT UNSIGNED")
  var id: Long = 0L
    protected set

  @Column(
    name = "producer_event_id",
    nullable = false,
    columnDefinition = "BIGINT UNSIGNED",
    comment = "event ID from producer service",
  )
  var producerEventId: Long = producerEventId
    protected set

  @Column(name = "topic", nullable = false, length = 255, comment = "event topic")
  var topic: String = topic
    protected set

  @Column(name = "kafka_partition", nullable = true, comment = "kafka partition")
  var kafkaPartition: Int? = kafkaPartition
    protected set

  @Column(
    name = "kafka_offset",
    nullable = true,
    columnDefinition = "BIGINT UNSIGNED",
    comment = "kafka offset",
  )
  var kafkaOffset: Long? = kafkaOffset
    protected set

  @Column(
    name = "event_record_at",
    nullable = true,
    columnDefinition = "DATETIME(3)",
    comment = "record timestamp in UTC",
  )
  var eventRecordAt: LocalDateTime? = eventRecordAt
    protected set

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  @Column(name = "status", nullable = false, length = 32, comment = "event status")
  var status: PaymentEventStatus = status
    protected set

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  @Column(name = "event_type", nullable = false, length = 32, comment = "event type")
  var type: PaymentEventType = type
    protected set

  @Column(
    name = "payment_id",
    nullable = false,
    columnDefinition = "BIGINT UNSIGNED",
    comment = "payment ID",
  )
  var paymentId: Long = paymentId
    protected set

  @Column(
    name = "member_id",
    nullable = false,
    columnDefinition = "BIGINT UNSIGNED",
    comment = "member ID",
  )
  var memberId: Long = memberId
    protected set

  @Column(
    name = "order_id",
    nullable = false,
    columnDefinition = "BIGINT UNSIGNED",
    comment = "order ID",
  )
  var orderId: Long = orderId
    protected set

  @Column(name = "ext_order_no", nullable = false, length = 64, comment = "external order number")
  var extOrderNum: String = extOrderNum
    protected set

  @Column(name = "service_type", nullable = false, length = 32, comment = "app service type")
  var serviceType: String = serviceType
    protected set

  @Column(name = "payment_type", nullable = false, length = 32, comment = "payment type")
  var paymentType: String = paymentType
    protected set

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  @Column(name = "payment_status", nullable = false, length = 32, comment = "payment status")
  var paymentStatus: PaymentStatus = paymentStatus
    protected set

  @Column(
    name = "pay_amount",
    nullable = false,
    precision = 15,
    scale = 2,
    comment = "actual payment amount through pg",
  )
  var payAmount: BigDecimal = payAmount
    protected set

  @Column(
    name = "point_amount",
    nullable = false,
    precision = 15,
    scale = 2,
    comment = "point payment amount used",
  )
  var pointAmount: BigDecimal = pointAmount
    protected set

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.CHAR)
  @Column(
    name = "currency",
    nullable = false,
    length = 3,
    columnDefinition = "CHAR(3)",
    comment = "currency type",
  )
  var currency: Currency = currency
    protected set

  @Column(name = "payment_method_type", nullable = false, length = 32, comment = "payment method")
  var payMethodType: String = payMethodType
    protected set

  @Column(name = "ext_pay_provider", nullable = false, length = 32, comment = "PG provider")
  var extPayProvider: String = extPayProvider
    protected set

  @Column(
    name = "pay_completed_at",
    nullable = true,
    columnDefinition = "DATETIME(6)",
    comment = "PG completed at",
  )
  var payCompletedAt: ZonedDateTime? = payCompletedAt
    protected set

  companion object {
    fun of(model: PaymentEvent): PaymentEventJpaEntity {
      return PaymentEventJpaEntity(
        producerEventId = model.producerEventId,
        topic = model.msgQueueMetadata.topic,
        kafkaPartition = model.msgQueueMetadata.kafkaPartition,
        kafkaOffset = model.msgQueueMetadata.kafkaOffset,
        eventRecordAt = model.msgQueueMetadata.eventRecordAt,
        status = model.status,
        type = model.type,
        paymentId = model.paymentId,
        memberId = model.memberId,
        orderId = model.orderId,
        extOrderNum = model.extOrderNum,
        serviceType = model.serviceType,
        paymentType = model.paymentType,
        paymentStatus = model.paymentStatus,
        payAmount = model.payAmount.value,
        pointAmount = model.pointAmount.value,
        currency = model.currency,
        payMethodType = model.payMethodType,
        extPayProvider = model.extPayProvider,
        payCompletedAt = model.payCompletedAt,
      )
    }
  }

  fun updateStatus(status: PaymentEventStatus) {
    this.status = status
  }
}
