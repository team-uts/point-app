package dev.teamuts.point.domain.task.facade.processor

import dev.teamuts.point.domain.task.constant.TaskType
import dev.teamuts.shared.utils.provider.Provider
import org.springframework.stereotype.Component

@Component
class ProcessingTaskProcessorProvider(services: List<BaseProcessingTaskProcessor>) :
  Provider<TaskType, BaseProcessingTaskProcessor>(services) {}
