package de.hainam.app.learn.springboot.controller.api.response;

import de.hainam.app.learn.springboot.model.enums.ResponseStatus;
import de.hainam.app.learn.springboot.model.response.ApiResponse;
import de.hainam.app.learn.springboot.model.response.ErrorMeta;
import de.hainam.app.learn.springboot.model.response.PageMeta;
import java.time.LocalDateTime;
import java.util.Optional;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Component
public class ApiResponseBuilder {

  public <T> ApiResponse<T> success(String message, T data) {
    return build(ResponseStatus.SUCCESS, message, data, null, null);
  }

  public <T> ApiResponse<T> success(final String message, T data, PageMeta meta) {
    return build(ResponseStatus.SUCCESS, message, data, null, meta);
  }

  public <T> ApiResponse<T> error(final String message, final ErrorMeta error) {
    return build(ResponseStatus.ERROR, message, null, error, null);
  }

  public <T> ApiResponse<T> error(
      final String message, final ErrorMeta error, final PageMeta meta) {
    return build(ResponseStatus.ERROR, message, null, error, meta);
  }

  public <T> ApiResponse<T> warning(final String message, final ErrorMeta error) {
    return build(ResponseStatus.WARNING, message, null, error, null);
  }

  private <T> ApiResponse<T> build(
      final ResponseStatus status,
      final String message,
      final T data,
      final ErrorMeta error,
      PageMeta meta) {
    return ApiResponse.<T>builder()
        .status(status)
        .message(message)
        .data(data)
        .error(error)
        .meta(meta)
        .timestamp(LocalDateTime.now())
        .path(getPath())
        .build();
  }

  private String getPath() {
    final ServletRequestAttributes attrs =
        (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
    return Optional.ofNullable(attrs).map(a -> a.getRequest().getRequestURI()).orElse("");
  }
}
