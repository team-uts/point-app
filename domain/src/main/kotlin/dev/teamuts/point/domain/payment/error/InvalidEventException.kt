package dev.teamuts.point.domain.payment.error

import dev.teamuts.shared.error.exception.ApiInternalException

/** non-retryable event exception */
class InvalidEventException(msg: String) : ApiInternalException(msg) {}
