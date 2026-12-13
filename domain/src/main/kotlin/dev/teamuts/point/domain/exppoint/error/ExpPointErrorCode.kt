package dev.teamuts.point.domain.exppoint.error

import dev.teamuts.shared.error.constant.KtErrorCode
import org.springframework.http.HttpStatus

enum class ExpPointErrorCode(
  override val code: String,
  override val httpStatus: HttpStatus,
) : KtErrorCode {
  POINT_TEMPLATE_ISSUANCE_INVALID("EXPP-020", HttpStatus.BAD_REQUEST),
  POINT_TEMPLATE_EXPIRATION_INVALID("EXPP-021", HttpStatus.BAD_REQUEST),
  //
  POINT_ISSUANCE_AMOUNT_FAILED("EXPP-100", HttpStatus.BAD_REQUEST),
  POINT_ISSUANCE_DATETIME_FAILED("EXPP-101", HttpStatus.BAD_REQUEST),
  POINT_TEMPLATE_INACTIVE("EXPP-102", HttpStatus.BAD_REQUEST),
  //
  EXP_POINT_RECORD_CANNOT_UPDATE_AMOUNT("EXPP-200", HttpStatus.BAD_REQUEST),
  //
  MEMBERSHIP_EARNING_GENERATION_FAILED("EXPP-500", HttpStatus.BAD_REQUEST);

  override val messageKey: String = "exp_point.$name"
}
