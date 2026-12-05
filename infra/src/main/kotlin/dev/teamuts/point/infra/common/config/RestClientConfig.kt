package dev.teamuts.point.infra.common.config

import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder
import org.springframework.boot.http.client.HttpClientSettings
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.client.RestClient

@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(ServiceClientProperties::class)
class RestClientConfig(
  private val serviceClientProps: ServiceClientProperties,
  private val httpClientSettings: HttpClientSettings,
  private val requestFactoryBuilder: ClientHttpRequestFactoryBuilder<*>,
) {
  @Bean("verticalRestClient")
  fun verticalRestClient(builder: RestClient.Builder): RestClient {
    return builder
      .baseUrl(serviceClientProps.vertical.baseUrl)
      .applyRequestFactory(serviceClientProps.vertical)
      .build()
  }

  private fun RestClient.Builder.applyRequestFactory(
    clientProps: ServiceClientProperties.ClientProperties,
  ): RestClient.Builder {
    val requestFactory =
      requestFactoryBuilder.build(
        HttpClientSettings.defaults()
          .withConnectTimeout(clientProps.connectTimeout)
          .withReadTimeout(clientProps.readTimeout)
          .orElse(httpClientSettings),
      )

    return this.requestFactory(requestFactory)
  }
}
