package de.hainam.app.learn.springboot.model.response;

import de.hainam.app.learn.springboot.model.enums.ResponseStatus;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
  private ResponseStatus status;
  private String message;
  private T data;
  private LocalDateTime timestamp;
  private ErrorMeta error;
  private String path;
  private PageMeta meta;
}
