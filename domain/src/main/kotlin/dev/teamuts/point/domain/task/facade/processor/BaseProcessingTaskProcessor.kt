package dev.teamuts.point.domain.task.facade.processor

import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.point.domain.task.model.ProcessingTask
import dev.teamuts.shared.data.annotation.AppTransactional
import dev.teamuts.shared.utils.provider.ProviderService
import org.springframework.transaction.annotation.Propagation

interface BaseProcessingTaskProcessor : ProviderService<TaskType> {
  /**
   * [Propagation.REQUIRES_NEW] - prevents the processing task from being unexpectedly rolled back.
   */
  @AppTransactional(propagation = Propagation.REQUIRES_NEW)
  fun processTask(processingTask: ProcessingTask)
}
