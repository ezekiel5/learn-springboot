package de.hainam.app.learn.springboot.service.user;

import de.hainam.app.learn.springboot.model.request.user.CreateUserRequest;
import de.hainam.app.learn.springboot.model.request.user.ModifyUserRequest;
import de.hainam.app.learn.springboot.model.response.user.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {
  UserResponse create(final CreateUserRequest request);

  Page<UserResponse> getAll(final Pageable pageable);

  UserResponse getUser(final Long id);

  UserResponse deleteUser(final Long id);

  UserResponse modifyUser(final Long id, final ModifyUserRequest modifyUserRequest);
}
