package dev.teamuts.point.persistence.task.entity

import dev.teamuts.point.domain.task.constant.ProcessingTaskStatus
import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.point.persistence.common.entity.BaseAuditableEntity
import dev.teamuts.shared.data.constant.DatabaseNaming.PREFIX_UNIQUE
import jakarta.persistence.*
import java.time.LocalDateTime
import org.hibernate.annotations.JdbcTypeCode
import org.hibernate.type.SqlTypes

private const val TABLE_ABBR = "pe"

@Entity
@Table(
  catalog = "point",
  name = "processing_tasks",
  indexes =
    [
      Index(
        name = "${PREFIX_UNIQUE}_${TABLE_ABBR}_paymenteventid",
        columnList = "payment_event_id",
      ),
    ],
)
class ProcessingTaskJpaEntity
protected constructor(
  status: ProcessingTaskStatus,
  type: TaskType,
  startedAt: LocalDateTime?,
  paymentEventId: Long,
) : BaseAuditableEntity() {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id", nullable = false, columnDefinition = "BIGINT UNSIGNED")
  var id: Long = 0L
    protected set

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  @Column(name = "status", nullable = false, length = 32, comment = "task status")
  var status: ProcessingTaskStatus = status
    protected set

  @Enumerated(EnumType.STRING)
  @JdbcTypeCode(SqlTypes.VARCHAR)
  @Column(name = "task_type", nullable = false, length = 32, comment = "task type")
  var type: TaskType = type
    protected set

  @Column(
    name = "started_at",
    nullable = true,
    columnDefinition = "DATETIME(6)",
    comment = "task started timestamp in UTC",
  )
  var startedAt: LocalDateTime? = startedAt
    protected set

  @Column(name = "payment_event_id", nullable = false, comment = "payment event ID")
  var paymentEventId: Long = paymentEventId
    protected set

  companion object {
    fun newEntity(
      model: ProcessingTask,
    ): ProcessingTaskJpaEntity {
      return ProcessingTaskJpaEntity(
        status = model.status,
        type = model.type,
        startedAt = model.startedAt,
        paymentEventId = model.getPaymentEventId(),
      )
    }
  }
}
