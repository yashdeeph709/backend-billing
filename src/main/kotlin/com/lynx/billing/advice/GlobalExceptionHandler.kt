package com.lynx.billing.advice

import com.lynx.billing.exceptions.DoctorUnavailableException
import com.lynx.billing.exceptions.ResourceNotFoundException
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ControllerAdvice
import org.springframework.web.bind.annotation.ExceptionHandler
import java.net.URI
import java.time.Instant

@ControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleMethodArgumentNotValidException(ex: MethodArgumentNotValidException ): ProblemDetail {
        val fieldErrors = ex.bindingResult.fieldErrors.associate { error -> error.field to (error.defaultMessage ?: "Invalid Value")}
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation failed for one or more fields").apply {
            title = "Validation Errors"
            setProperty("timestamp", Instant.now())
            setProperty("errors", fieldErrors)
        }
    }

    @ExceptionHandler(ResourceNotFoundException::class)
    fun handleResourceNotFoundException(ex: ResourceNotFoundException): ProblemDetail{
        return ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND,
            ex.message ?: "Resource not found"
        ).apply {
            title = "Resource Not Found"
            type = URI.create("https://billing.com")
            setProperty("timestamp", Instant.now())
        }
    }

    @ExceptionHandler(DoctorUnavailableException::class)
        fun handleDoctorUnavailableException(ex: DoctorUnavailableException): ProblemDetail{
            return ProblemDetail.forStatusAndDetail(
                HttpStatus.CONFLICT,
                ex.message ?: "Doctor Unavailable"
            ).apply {
                title = "Doctor Unavailable"
                type = URI.create("https://billing.com")
                setProperty("timestamp", Instant.now())
            }
        }

}