package de.hainam.app.learn.springboot.controller.api.exception.handler;

import de.hainam.app.learn.springboot.controller.api.exception.ErrorMetaBuilder;
import de.hainam.app.learn.springboot.controller.api.response.ApiResponseBuilder;
import de.hainam.app.learn.springboot.model.enums.ErrorCode;
import de.hainam.app.learn.springboot.model.exceptions.BadRequestException;
import de.hainam.app.learn.springboot.model.exceptions.NotFoundException;
import de.hainam.app.learn.springboot.model.response.ApiResponse;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@Slf4j
@RequiredArgsConstructor
@RestControllerAdvice
public class HainamAppExceptionHandler {
  private final ApiResponseBuilder apiResponseBuilder;
  private final ErrorMetaBuilder errorMetaBuilder;

  @ExceptionHandler(NotFoundException.class)
  public ResponseEntity<ApiResponse<Object>> handleNotFoundException(final NotFoundException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(
            this.apiResponseBuilder.error(
                ex.getMessage(), this.errorMetaBuilder.build(ErrorCode.NOT_FOUND, ex, List.of())));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiResponse<Object>> handleMethodArgumentNotValid(
      final MethodArgumentNotValidException ex) {
    final List<String> errorList =
        ex.getBindingResult().getAllErrors().stream()
            .map(DefaultMessageSourceResolvable::getDefaultMessage)
            .toList();
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(
            this.apiResponseBuilder.error(
                "Validation failed",
                this.errorMetaBuilder.build(ErrorCode.METHOD_ARGUMENT_NOT_VALID, ex, errorList)));
  }

  @ExceptionHandler(BadRequestException.class)
  public ResponseEntity<ApiResponse<Object>> handleBadRequest(final BadRequestException ex) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(
            this.apiResponseBuilder.error(
                "Bad request",
                this.errorMetaBuilder.build(ErrorCode.BAD_REQUEST, ex, List.of(ex.getMessage()))));
  }

  @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
  public ResponseEntity<ApiResponse<Object>> handleHttpRequestMethodNotSupported(
      final HttpRequestMethodNotSupportedException ex) {
    return ResponseEntity.status(HttpStatus.METHOD_NOT_ALLOWED)
        .body(
            this.apiResponseBuilder.error(
                "Method not allowed",
                this.errorMetaBuilder.build(
                    ErrorCode.HTTP_REQUEST_METHOD_NOT_SUPPORTED, ex, List.of(ex.getMessage()))));
  }

  @ExceptionHandler(NoResourceFoundException.class)
  public ResponseEntity<ApiResponse<Object>> handleNoResourceFound(
      final NoResourceFoundException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(
            this.apiResponseBuilder.error(
                "Resource not found",
                this.errorMetaBuilder.build(
                    ErrorCode.NO_RESOURCE_FOUND,
                    ex,
                    List.of("Requested endpoint does not exist"))));
  }

  @ExceptionHandler(DataIntegrityViolationException.class)
  public ResponseEntity<ApiResponse<Object>> handleDataIntegrityViolation(
      final DataIntegrityViolationException ex) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(
            apiResponseBuilder.error(
                "Database constraint violation",
                this.errorMetaBuilder.build(
                    ErrorCode.DATA_INTEGRITY_VIOLATION, ex, List.of("Duplicate or invalid data"))));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiResponse<Object>> handleGeneralException(final Exception ex) {
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(
            this.apiResponseBuilder.error(
                "Internal server error",
                this.errorMetaBuilder.build(
                    ErrorCode.GENERAL, ex, List.of("Unexpected error. Contact support!"))));
  }
}
