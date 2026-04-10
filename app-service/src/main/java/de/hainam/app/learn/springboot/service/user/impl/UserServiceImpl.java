package de.hainam.app.learn.springboot.service.user.impl;

import de.hainam.app.learn.springboot.database.entity.UserEntity;
import de.hainam.app.learn.springboot.database.repository.UserRepository;
import de.hainam.app.learn.springboot.model.exceptions.BadRequestException;
import de.hainam.app.learn.springboot.model.exceptions.NotFoundException;
import de.hainam.app.learn.springboot.model.request.user.CreateUserRequest;
import de.hainam.app.learn.springboot.model.request.user.ModifyUserRequest;
import de.hainam.app.learn.springboot.model.response.user.UserResponse;
import de.hainam.app.learn.springboot.service.user.UserService;
import de.hainam.app.learn.springboot.service.user.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {
  private final UserRepository repository;
  private final UserMapper userMapper;

  @Override
  @Transactional
  public UserResponse create(final CreateUserRequest request) {
    log.info("Creating user with email={}", request.getEmail());

    if (this.repository.existsByEmail(request.getEmail())) {
      throw new BadRequestException("Email already exists: %s", request.getEmail());
    }

    final UserEntity saved = this.repository.save(this.userMapper.toEntity(request));
    final UserResponse userResponse = this.userMapper.toResponse(saved);
    log.info("User successfully created");
    return userResponse;
  }

  @Override
  public Page<UserResponse> getAll(final Pageable pageable) {
    return this.repository.findAll(pageable).map(this.userMapper::toResponse);
  }

  @Override
  public UserResponse getUser(final Long id) {
    return this.userMapper.toResponse(getUserEntity(id));
  }

  @Override
  @Transactional
  public UserResponse deleteUser(final Long id) {
    log.info("Deleting user id={}", id);
    final UserEntity toDelete = getUserEntity(id);
    this.repository.delete(toDelete);

    final UserResponse userResponse = this.userMapper.toResponse(toDelete);
    log.info("User successfully deleted");
    return userResponse;
  }

  @Override
  @Transactional
  public UserResponse modifyUser(final Long id, final ModifyUserRequest modifyUserRequest) {
    log.info("Modify user id={}", id);

    if (modifyUserRequest.getEmail() != null
        && repository.existsByEmailAndIdNot(modifyUserRequest.getEmail(), id)) {
      throw new BadRequestException("Email already exists: %s", modifyUserRequest.getEmail());
    }

    final UserEntity modifiedUserEntity =
        this.userMapper.updateEntity(modifyUserRequest, getUserEntity(id));

    final UserResponse userResponse =
        this.userMapper.toResponse(this.repository.save(modifiedUserEntity));
    log.info("User successfully updated");
    return userResponse;
  }

  private UserEntity getUserEntity(final Long id) {
    return this.repository
        .findById(id)
        .orElseThrow(
            () -> {
              log.warn("User not found id={}", id);
              return new NotFoundException("User not found with id %d", id);
            });
  }
}
