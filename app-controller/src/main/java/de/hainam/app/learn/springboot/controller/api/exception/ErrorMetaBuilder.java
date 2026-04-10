package de.hainam.app.learn.springboot.controller.api.exception;

import de.hainam.app.learn.springboot.controller.api.exception.policy.ErrorLoggingPolicy;
import de.hainam.app.learn.springboot.model.enums.ErrorCode;
import de.hainam.app.learn.springboot.model.response.ErrorMeta;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class ErrorMetaBuilder {
  private final ErrorLoggingPolicy loggingPolicy;

  public ErrorMeta build(
      final ErrorCode errorCode, final Exception ex, final List<String> errorList) {
    String errorId = UUID.randomUUID().toString();
    final List<String> errors = safe(errorList);
    final ErrorMeta errorMeta =
        ErrorMeta.builder().errorId(errorId).errorCode(errorCode).errors(errors).build();
    generateLog(errorMeta, ex);
    return errorMeta;
  }

  private void generateLog(final ErrorMeta meta, final Exception ex) {
    final ErrorLoggingPolicy.ErrorLogger logger = loggingPolicy.resolve(meta.getErrorCode());

    final String message = "ErrorId=" + meta.getErrorId() + " errorCode=" + meta.getErrorCode();

    logger.log(message, ex);
  }

  private List<String> safe(List<String> errors) {
    return (errors == null) ? List.of() : List.copyOf(errors);
  }
}
