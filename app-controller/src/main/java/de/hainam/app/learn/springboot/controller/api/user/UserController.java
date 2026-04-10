package de.hainam.app.learn.springboot.controller.api.user;

import de.hainam.app.learn.springboot.controller.api.response.ApiResponseBuilder;
import de.hainam.app.learn.springboot.model.request.user.CreateUserRequest;
import de.hainam.app.learn.springboot.model.request.user.ModifyUserRequest;
import de.hainam.app.learn.springboot.model.response.ApiResponse;
import de.hainam.app.learn.springboot.model.response.PageMeta;
import de.hainam.app.learn.springboot.model.response.user.UserResponse;
import de.hainam.app.learn.springboot.service.user.UserService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {
  private final UserService service;
  private final ApiResponseBuilder apiResponseBuilder;

  @PostMapping
  public ResponseEntity<ApiResponse<UserResponse>> create(
      final @RequestBody @Valid CreateUserRequest request) {
    final UserResponse data = this.service.create(request);

    return ResponseEntity.status(HttpStatus.CREATED)
        .body(apiResponseBuilder.success("User created", data));
  }

  @GetMapping
  public ResponseEntity<ApiResponse<List<UserResponse>>> getAll(final Pageable pageable) {
    final Page<UserResponse> pageData = this.service.getAll(pageable);

    final PageMeta meta =
        PageMeta.builder()
            .page(pageData.getNumber())
            .size(pageData.getSize())
            .totalElements(pageData.getTotalElements())
            .totalPages(pageData.getTotalPages())
            .build();

    return ResponseEntity.ok(
        this.apiResponseBuilder.success("Success get users", pageData.getContent(), meta));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<UserResponse>> getUser(final @PathVariable("id") Long id) {
    final UserResponse data = this.service.getUser(id);

    return ResponseEntity.ok(this.apiResponseBuilder.success("Success get user " + id, data));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<UserResponse>> modifyUser(
      final @PathVariable("id") Long id, final @RequestBody @Valid ModifyUserRequest requestBody) {
    final UserResponse data = this.service.modifyUser(id, requestBody);

    return ResponseEntity.ok(this.apiResponseBuilder.success("User updated", data));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ApiResponse<UserResponse>> deleteUser(final @PathVariable("id") Long id) {
    final UserResponse data = this.service.deleteUser(id);
    return ResponseEntity.ok(this.apiResponseBuilder.success("User deleted", data));
  }
}
