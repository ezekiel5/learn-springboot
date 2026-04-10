package de.hainam.app.learn.springboot.model.exceptions;

public class NotFoundException extends HainamAppException {
  public NotFoundException(String message, Object... args) {
    super(message, args);
  }

  public NotFoundException(String message, Throwable cause, Object... args) {
    super(message, cause, args);
  }
}
