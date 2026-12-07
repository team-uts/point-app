package dev.teamuts.point.persistence.exppoint.entity

import dev.teamuts.point.domain.exppoint.constant.PointEarningType
import dev.teamuts.point.domain.exppoint.constant.PointIssuanceAmountType
import dev.teamuts.point.domain.exppoint.model.PointEarning
import dev.teamuts.point.persistence.common.entity.BaseTimeEntity
import dev.teamuts.point.persistence.task.entity.ProcessingTaskJpaEntity
import dev.teamuts.shared.data.constant.DatabaseNaming.PREFIX_INDEX
import dev.teamuts.shared.domain.constant.Currency
import jakarta.persistence.*
import java.math.BigDecimal
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

private const val TABLE_ABBR = "pte"

@Entity
@Table(
  catalog = "point",
  name = "point_earnings",
  indexes =
    [
      Index(
        name = "${PREFIX_INDEX}_${TABLE_ABBR}_processingtaskid",
        columnList = "processing_task_id",
      ),
    ],
)
class PointEarningJpaEntity
protected constructor(
  memberId: Long,
  processingTask: ProcessingTaskJpaEntity,
  earningType: PointEarningType,
  pointTemplateId: Long,
  issuanceType: PointIssuanceAmountType,
  percentage: BigDecimal?,
  amount: BigDecimal,
  maxAmount: BigDecimal,
  currency: Currency,
) : BaseTimeEntity() {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false)
  var id: Long = 0L
    protected set

  @Column(name = "member_id", nullable = false)
  var memberId: Long = memberId
    protected set

  @OneToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "processing_task_id", nullable = false, unique = true)
  var processingTask: ProcessingTaskJpaEntity = processingTask
    protected set

  @Enumerated(EnumType.STRING)
  @Column(name = "earning_type", nullable = false, length = 32)
  var earningType: PointEarningType = earningType
    protected set

  @Column(name = "point_template_id", nullable = false)
  var pointTemplateId: Long = pointTemplateId
    protected set

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  @Column(name = "issuance_type", nullable = false, length = 32)
  var issuanceType: PointIssuanceAmountType = issuanceType
    protected set

  @Column(name = "percentage", precision = 5, scale = 2)
  var percentage: BigDecimal? = percentage
    protected set

  @Column(name = "amount", nullable = false, precision = 15, scale = 2)
  var amount: BigDecimal = amount
    protected set

  @Column(name = "max_amount", nullable = false, precision = 15, scale = 2)
  var maxAmount: BigDecimal = maxAmount
    protected set

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.CHAR)
  @Column(name = "currency", nullable = false, length = 3)
  var currency: Currency = currency
    protected set

  companion object {
    fun of(model: PointEarning, processingTask: ProcessingTaskJpaEntity): PointEarningJpaEntity {
      return PointEarningJpaEntity(
        memberId = model.memberId,
        processingTask = processingTask,
        earningType = model.earningType,
        pointTemplateId = model.pointTemplateId,
        issuanceType = model.issuanceAmountType,
        percentage = model.issuancePercentage.value,
        amount = model.issuanceAmount.value,
        maxAmount = model.maxIssuanceAmount.value,
        currency = model.issuanceCurrency,
      )
    }
  }
}
