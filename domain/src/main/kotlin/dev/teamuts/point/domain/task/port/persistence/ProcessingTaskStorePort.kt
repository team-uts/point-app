package dev.teamuts.point.domain.task.port.persistence

import dev.teamuts.point.domain.task.model.ProcessingTask

interface ProcessingTaskStorePort {
  fun store(processingTask: ProcessingTask): ProcessingTask
}
