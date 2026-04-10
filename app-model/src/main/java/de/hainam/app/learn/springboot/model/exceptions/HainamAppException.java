package de.hainam.app.learn.springboot.model.exceptions;

public class HainamAppException extends RuntimeException {
  public HainamAppException(final String message, final Object... args) {
    super(String.format(message, args));
  }

  public HainamAppException(final String message, final Throwable cause, final Object... args) {
    super(String.format(message, args), cause);
  }
}
