package dev.teamuts.point.app.common

import dev.teamuts.point.app.api.dto.PointBalancePath
import dev.teamuts.point.domain.balance.constant.OwnerType
import dev.teamuts.shared.domain.constant.Currency
import org.springframework.core.MethodParameter
import org.springframework.web.bind.ServletRequestBindingException
import org.springframework.web.bind.support.WebDataBinderFactory
import org.springframework.web.context.request.NativeWebRequest
import org.springframework.web.context.request.RequestAttributes
import org.springframework.web.method.support.HandlerMethodArgumentResolver
import org.springframework.web.method.support.ModelAndViewContainer
import org.springframework.web.servlet.HandlerMapping

class PointBalancePathResolver : HandlerMethodArgumentResolver {
  override fun supportsParameter(parameter: MethodParameter): Boolean =
    parameter.parameterType == PointBalancePath::class.java

  override fun resolveArgument(
    parameter: MethodParameter,
    mavContainer: ModelAndViewContainer?,
    webRequest: NativeWebRequest,
    binderFactory: WebDataBinderFactory?,
  ): PointBalancePath {
    val variables =
      webRequest.getAttribute(
        HandlerMapping.URI_TEMPLATE_VARIABLES_ATTRIBUTE,
        RequestAttributes.SCOPE_REQUEST,
      ) as Map<*, *>

    fun variable(name: String): String =
      variables[name] as? String
        ?: throw ServletRequestBindingException("Missing path variable: $name")

    return try {
      PointBalancePath(
        memberId = variable("memberId").toLong(),
        ownerType = OwnerType.valueOf(variable("ownerType")),
        currency = Currency.valueOf(variable("currency")),
      )
    } catch (ex: IllegalArgumentException) {
      throw ServletRequestBindingException("Invalid point balance path", ex)
    }
  }
}
