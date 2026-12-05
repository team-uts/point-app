package dev.teamuts.point.infra.common.config

import java.time.Duration
import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "services")
data class ServiceClientProperties(
  val vertical: ClientProperties,
) {
  data class ClientProperties(
    val baseUrl: String,
    val connectTimeout: Duration? = null,
    val readTimeout: Duration? = null,
  )
}
