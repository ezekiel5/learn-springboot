package de.hainam.app.learn.springboot.model.response;

import lombok.Builder;
import lombok.Getter;

@Builder
@Getter
public class PageMeta {
  private int page;
  private int size;
  private long totalElements;
  private int totalPages;
}
