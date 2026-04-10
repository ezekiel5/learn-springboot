package de.hainam.app.learn.springboot.controller.api.exception.policy;

import de.hainam.app.learn.springboot.model.enums.ErrorCode;
import java.util.EnumMap;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class ErrorLoggingPolicy {
  @FunctionalInterface
  public interface ErrorLogger {
    void log(String message, Exception ex);
  }

  private final Map<ErrorCode, ErrorLogger> strategyMap = new EnumMap<>(ErrorCode.class);

  public ErrorLoggingPolicy() {
    strategyMap.put(ErrorCode.NOT_FOUND, this::warn);
    strategyMap.put(ErrorCode.BAD_REQUEST, this::warn);
    strategyMap.put(ErrorCode.METHOD_ARGUMENT_NOT_VALID, this::warn);
    strategyMap.put(ErrorCode.DATA_INTEGRITY_VIOLATION, this::warn);

    strategyMap.put(ErrorCode.GENERAL, this::error);
  }

  public ErrorLogger resolve(final ErrorCode code) {
    return strategyMap.getOrDefault(code, this::error);
  }

  private void warn(final String message, final Exception ex) {
    log.warn(message, ex);
  }

  private void error(final String message, final Exception ex) {
    log.error(message, ex);
  }
}
