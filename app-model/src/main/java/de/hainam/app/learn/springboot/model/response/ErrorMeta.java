package de.hainam.app.learn.springboot.model.response;

import de.hainam.app.learn.springboot.model.enums.ErrorCode;
import java.util.List;
import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class ErrorMeta {
  private String errorId;
  private ErrorCode errorCode;
  private List<String> errors;
}
