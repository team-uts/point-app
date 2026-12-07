package dev.teamuts.point.domain.payment.model

import dev.teamuts.point.domain.payment.constant.PaymentEventStatus
import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.point.domain.payment.constant.PaymentStatus
import dev.teamuts.point.domain.payment.message.PaymentEventMessage
import dev.teamuts.shared.domain.annotation.DomainModel
import dev.teamuts.shared.domain.constant.Currency
import dev.teamuts.shared.domain.constant.ModelSourceType
import dev.teamuts.shared.domain.model.BaseIdentifiableModel
import dev.teamuts.shared.domain.model.Money
import java.math.BigDecimal
import java.time.ZonedDateTime

@DomainModel
class PaymentEvent
private constructor(
  id: Long = 0L,
  sourceType: ModelSourceType,
  val producerEventId: Long,
  val msgQueueMetadata: MsgQueueMetadata,
  val type: PaymentEventType,
  status: PaymentEventStatus,
  override val paymentId: Long,
  override val memberId: Long,
  override val orderId: Long,
  override val refundId: Long?,
  override val extOrderNum: String,
  override val serviceType: String,
  override val paymentType: String,
  override val paymentStatus: PaymentStatus,
  override val payAmount: Money,
  override val pointAmount: Money,
  override val payMethodType: String,
  override val pgProvider: String,
  override val pgCompletedAt: ZonedDateTime?,
) : BaseIdentifiableModel<Long>(id, sourceType), PaymentDetails {
  val currency: Currency = payAmount.currency

  var status: PaymentEventStatus = status
    private set

  companion object {
    fun init(message: PaymentEventMessage, qMetadata: MsgQueueMetadata): PaymentEvent {
      return PaymentEvent(
        sourceType = ModelSourceType.LOGIC,
        producerEventId = message.identifier,
        status = PaymentEventStatus.INIT,
        type = message.resolveEventType(),
        msgQueueMetadata = qMetadata,
        paymentId = message.paymentId,
        memberId = message.memberId,
        orderId = message.orderId,
        refundId = null,
        extOrderNum = message.extOrderNum,
        serviceType = message.serviceType,
        paymentType = message.paymentType,
        paymentStatus = message.resolvePaymentStatus(),
        payAmount = Money.of(message.payAmount, message.currency),
        pointAmount = Money.of(message.pointAmount, message.currency),
        payMethodType = message.payMethodType,
        pgProvider = message.pgProvider,
        pgCompletedAt = message.pgCompletedAt,
      )
    }

    fun fromDatabase(
      id: Long,
      producerEventId: Long,
      msgQueueMetadata: MsgQueueMetadata,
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
      pgProvider: String,
      pgCompletedAt: ZonedDateTime?,
    ): PaymentEvent {
      return PaymentEvent(
        id = id,
        sourceType = ModelSourceType.DATABASE,
        producerEventId = producerEventId,
        msgQueueMetadata = msgQueueMetadata,
        status = status,
        type = type,
        paymentId = paymentId,
        memberId = memberId,
        orderId = orderId,
        refundId = null,
        extOrderNum = extOrderNum,
        serviceType = serviceType,
        paymentType = paymentType,
        paymentStatus = paymentStatus,
        payAmount = Money.of(payAmount, currency),
        pointAmount = Money.of(pointAmount, currency),
        payMethodType = payMethodType,
        pgProvider = pgProvider,
        pgCompletedAt = pgCompletedAt,
      )
    }
  }

  fun isAlreadyTaskStored(): Boolean {
    return status == PaymentEventStatus.TASK_STORED
  }

  fun hasPayAmount(): Boolean {
    return payAmount.isGreaterThanZero
  }

  fun hasRefundReference(): Boolean {
    return refundId != null && refundId > 0L
  }

  fun isEligibleForMembershipPointEarn(): Boolean {
    return type == PaymentEventType.PAYMENT_COMPLETED &&
      paymentStatus == PaymentStatus.COMPLETED &&
      hasPayAmount() &&
      !hasRefundReference()
  }

  fun skipped() {
    checkPersisted()
    this.status = PaymentEventStatus.SKIPPED
  }

  fun failed() {
    checkPersisted()
    this.status = PaymentEventStatus.FAILED
  }

  fun taskStored() {
    checkPersisted()
    this.status = PaymentEventStatus.TASK_STORED
  }

  fun completed() {
    checkPersisted()
    this.status = PaymentEventStatus.COMPLETED
  }

  fun copy(): PaymentEvent {
    return PaymentEvent(
      id = this.id,
      sourceType = this.sourceType,
      producerEventId = this.producerEventId,
      msgQueueMetadata = this.msgQueueMetadata,
      type = this.type,
      status = this.status,
      paymentId = this.paymentId,
      memberId = this.memberId,
      orderId = this.orderId,
      refundId = this.refundId,
      extOrderNum = this.extOrderNum,
      serviceType = this.serviceType,
      paymentType = this.paymentType,
      paymentStatus = this.paymentStatus,
      payAmount = this.payAmount,
      pointAmount = this.pointAmount,
      payMethodType = this.payMethodType,
      pgProvider = this.pgProvider,
      pgCompletedAt = this.pgCompletedAt,
    )
  }
}
