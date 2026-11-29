package dev.teamuts.point.domain.task.model

import dev.teamuts.shared.domain.model.BaseIdentifiableModelCollection

class ProcessingTasks private constructor(tasks: List<ProcessingTask>) :
  BaseIdentifiableModelCollection<Long, ProcessingTask>(tasks) {
  companion object {
    fun ofOrEmpty(tasks: List<ProcessingTask>): ProcessingTasks {
      return ProcessingTasks(tasks = tasks)
    }
  }
}
