package com.example.cookbookapi.exception

import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.http.HttpStatusCode
import org.springframework.http.ProblemDetail
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.security.access.AccessDeniedException
import org.springframework.security.core.AuthenticationException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.context.request.WebRequest
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler
import java.time.OffsetDateTime

@RestControllerAdvice
class ApiExceptionHandler : ResponseEntityExceptionHandler() {

    @ExceptionHandler(NotFoundException::class)
    fun handleNotFound(
        ex: NotFoundException,
        request: WebRequest
    ): ResponseEntity<Any>? {
        val status = HttpStatus.NOT_FOUND
        val problem = ProblemDetail.forStatusAndDetail(
            status,
            ex.message ?: "Not found"
        )
        return handleExceptionInternal(
            ex,
            problem,
            HttpHeaders(),
            status,
            request
        )
    }

    @ExceptionHandler(ForbiddenException::class)
    fun handleForbidden(
        ex: ForbiddenException,
        request: WebRequest
    ): ResponseEntity<Any>? {
        val status = HttpStatus.FORBIDDEN
        val problem = ProblemDetail.forStatusAndDetail(
            status,
            ex.message ?: "Forbidden"
        )
        return handleExceptionInternal(
            ex,
            problem,
            HttpHeaders(),
            status,
            request
        )
    }

    @ExceptionHandler(DataIntegrityViolationException::class)
    fun handleConflict(
        ex: DataIntegrityViolationException,
        request: WebRequest
    ): ResponseEntity<Any>? {
        val status = HttpStatus.CONFLICT
        val problem = ProblemDetail.forStatusAndDetail(
            status,
            "The operation conflicts with existing data"
        )
        return handleExceptionInternal(
            ex,
            problem,
            HttpHeaders(),
            status,
            request
        )
    }

    @ExceptionHandler(AuthenticationException::class)
    fun handleBadCredentials(
        ex: AuthenticationException,
        request: WebRequest
    ): ResponseEntity<Any>? {
        val status = HttpStatus.UNAUTHORIZED
        val problem = ProblemDetail.forStatusAndDetail(
            status,
            "Invalid e-mail or password"
        )
        return handleExceptionInternal(
            ex,
            problem,
            HttpHeaders(),
            status,
            request
        )
    }

    @ExceptionHandler(AccessDeniedException::class)
    fun handleAccessDenied(
        ex: AccessDeniedException,
        request: WebRequest
    ): ResponseEntity<Any>? {
        val status = HttpStatus.FORBIDDEN
        val problem = ProblemDetail.forStatusAndDetail(
            status,
            "You do not have permission to modify this recipe"
        )
        return handleExceptionInternal(
            ex = ex,
            body = problem,
            headers = HttpHeaders(),
            statusCode = status,
            request
        )
    }

    override fun handleMethodArgumentNotValid(
        ex: MethodArgumentNotValidException,
        headers: HttpHeaders,
        status: HttpStatusCode,
        request: WebRequest
    ): ResponseEntity<Any>? {
        val problem = ProblemDetail.forStatusAndDetail(
            status,
            "One or more fields are invalid"
        ).apply {
            setProperty(
                "errors",
                ex.bindingResult.fieldErrors.associate {
                    it.field to it.defaultMessage
                }
            )
        }
        return handleExceptionInternal(
            ex,
            problem,
            headers,
            status,
            request
        )
    }

    override fun handleHttpMessageNotReadable(
        ex: HttpMessageNotReadableException,
        headers: HttpHeaders,
        status: HttpStatusCode,
        request: WebRequest
    ): ResponseEntity<Any>? {
        val problem = ProblemDetail.forStatusAndDetail(
            status,
            "Malformed JSON or missing required field"
        )
        return handleExceptionInternal(
            ex,
            problem,
            headers,
            status,
            request
        )
    }

    override fun handleExceptionInternal(
        ex: Exception,
        body: Any?,
        headers: HttpHeaders,
        statusCode: HttpStatusCode,
        request: WebRequest
    ): ResponseEntity<Any>? {
        val response = super.handleExceptionInternal(
            ex,
            body,
            headers,
            statusCode,
            request
        )

        if (response != null) {
            val responseBody = response.body

            if (responseBody is ProblemDetail) {
                responseBody.setProperty(
                    "timestamp", OffsetDateTime.now()
                )
            }
        }

        return response
    }
}