package dev.teamuts.point.infra.common.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.support.converter.ByteArrayJacksonJsonMessageConverter
import org.springframework.kafka.support.converter.RecordMessageConverter

@Configuration(proxyBeanMethods = false)
class KafkaConfig {
  /**
   * The ConsumerFactory can read the value as bytes, and the converter can use each listener’s
   * [org.springframework.messaging.handler.annotation.Payload] parameter type to choose the Kotlin
   * class.
   *
   * ```yaml
   * spring:
   *   kafka:
   *     consumer:
   *       value-deserializer: org.apache.kafka.common.serialization.ByteArrayDeserializer
   * ```
   */
  @Bean
  fun kafkaRecordMessageConverter(): RecordMessageConverter = ByteArrayJacksonJsonMessageConverter()
}
