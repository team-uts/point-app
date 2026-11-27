package dev.teamuts.point.persistence.common.config.properties

import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.data.redis.autoconfigure.DataRedisProperties

@ConfigurationProperties(prefix = "spring.data.redis.redisson")
data class RedissonPoolProperties(
  val pool: DataRedisProperties.Pool,
)
