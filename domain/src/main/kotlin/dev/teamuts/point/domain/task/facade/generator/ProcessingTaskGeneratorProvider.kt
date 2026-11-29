package dev.teamuts.point.domain.task.facade.generator

import dev.teamuts.point.domain.payment.constant.PaymentEventType
import dev.teamuts.shared.utils.provider.Provider
import org.springframework.stereotype.Component

@Component
class ProcessingTaskGeneratorProvider(
  generators: List<BaseProcessingTaskGenerator>,
) : Provider<PaymentEventType, BaseProcessingTaskGenerator>(generators) {}
