package dev.teamuts.point.persistence.common.config

import dev.teamuts.point.persistence.common.config.properties.RedissonPoolProperties
import io.lettuce.core.ClientOptions
import io.lettuce.core.SocketOptions
import io.lettuce.core.api.StatefulConnection
import org.apache.commons.pool2.impl.GenericObjectPoolConfig
import org.redisson.Redisson
import org.redisson.api.RedissonClient
import org.redisson.config.Config
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.data.redis.autoconfigure.DataRedisProperties
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.context.annotation.Primary
import org.springframework.data.redis.connection.RedisConnectionFactory
import org.springframework.data.redis.connection.RedisStandaloneConfiguration
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory
import org.springframework.data.redis.connection.lettuce.LettucePoolingClientConfiguration
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.data.redis.serializer.StringRedisSerializer

@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(RedissonPoolProperties::class)
class RedisConfig(
  private val redisProps: DataRedisProperties,
  private val redissonPoolProps: RedissonPoolProperties,
) {
  @Primary
  @Bean
  fun redisTemplate(
    @Qualifier("lettuceConnectionFactory") connectionFactory: RedisConnectionFactory,
  ): RedisTemplate<String, Any> {
    val stringSerializer = StringRedisSerializer()

    return RedisTemplate<String, Any>().apply {
      this.connectionFactory = connectionFactory
      this.keySerializer = stringSerializer
      this.valueSerializer = stringSerializer
      this.hashKeySerializer = stringSerializer
      this.hashValueSerializer = stringSerializer
      // synchronize app transaction with redis transaction.
      this.setEnableTransactionSupport(true)
    }
  }

  @Bean("lockRedisTemplate")
  fun lockRedisTemplate(
    @Qualifier("lettuceConnectionFactory") connectionFactory: RedisConnectionFactory,
  ): StringRedisTemplate {
    return StringRedisTemplate(connectionFactory).apply {
      this.setEnableTransactionSupport(false)
    }
  }

  @Primary
  @Bean("lettuceConnectionFactory")
  fun lettuceConnectionFactory(): RedisConnectionFactory {
    val redisConfig =
      RedisStandaloneConfiguration(redisProps.host, redisProps.port).apply {
        this.username = redisProps.username
        this.setPassword(redisProps.password)
        this.database = redisProps.database
      }

    val clientConfig =
      LettucePoolingClientConfiguration.builder()
        .clientName("payment-redis-pool")
        .commandTimeout(requireNotNull(redisProps.timeout))
        .clientOptions(
          ClientOptions.builder()
            .socketOptions(
              SocketOptions.builder()
                .connectTimeout(requireNotNull(redisProps.connectTimeout))
                .build(),
            )
            .build(),
        )
        .poolConfig(
          // pool configuration for lettuce
          GenericObjectPoolConfig<StatefulConnection<*, *>>().apply {
            val pool: DataRedisProperties.Pool = redisProps.lettuce.pool
            this.maxTotal = pool.maxActive
            this.maxIdle = pool.maxIdle
            this.minIdle = pool.minIdle
            this.setMaxWait(pool.maxWait)
          },
        )
        .build()

    return LettuceConnectionFactory(
        /* standaloneConfiguration = */ redisConfig,
        /* clientConfiguration = */ clientConfig,
      )
      .apply {
        // TODO: check this option for optimization in terms of redis connection management.
        this.shareNativeConnection = true
      }
  }

  @ConditionalOnProperty(
    name = ["spring.data.redis.redisson.enabled"],
    havingValue = "true",
    matchIfMissing = true,
  )
  @Bean
  fun redissonClient(): RedissonClient {
    return Redisson.create(
      Config().setUsername(redisProps.username).setPassword(redisProps.password).apply {
        useSingleServer()
          .setAddress("redis://${redisProps.host}:${redisProps.port}")
          .setDatabase(redisProps.database)
          .setTimeout(requireNotNull(redisProps.timeout).toMillis().toInt())
          .setConnectTimeout(requireNotNull(redisProps.connectTimeout).toMillis().toInt())
          .setDnsMonitoringInterval(-1) // in case of Redis server failover (-1: disable monitoring)
          .setConnectionPoolSize(redissonPoolProps.pool.maxActive)
          .setConnectionMinimumIdleSize(redissonPoolProps.pool.minIdle)
      },
    )
  }
}
