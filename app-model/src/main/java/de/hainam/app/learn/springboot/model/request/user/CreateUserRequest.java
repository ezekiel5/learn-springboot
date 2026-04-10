package de.hainam.app.learn.springboot.model.request.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
public class CreateUserRequest {
  @NotBlank(message = "Name cannot be empty")
  private String name;

  @Email(message = "Email is not valid")
  @NotBlank(message = "Email cannot be empty")
  private String email;
}
