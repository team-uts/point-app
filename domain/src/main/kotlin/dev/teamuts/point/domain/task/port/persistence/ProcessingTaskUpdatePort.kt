package dev.teamuts.point.domain.task.port.persistence

import dev.teamuts.point.domain.task.model.ProcessingTask

interface ProcessingTaskUpdatePort {
  fun updateStatus(processingTask: ProcessingTask)
}
