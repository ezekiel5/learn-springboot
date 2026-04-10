package de.hainam.app.learn.springboot.model.exceptions;

public class BadRequestException extends HainamAppException {
  public BadRequestException(String message, Object... args) {
    super(message, args);
  }

  public BadRequestException(String message, Throwable cause, Object... args) {
    super(message, cause, args);
  }
}
