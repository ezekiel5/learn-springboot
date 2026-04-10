package de.hainam.app.learn.springboot.service.user.mapper;

import de.hainam.app.learn.springboot.database.entity.UserEntity;
import de.hainam.app.learn.springboot.model.request.user.CreateUserRequest;
import de.hainam.app.learn.springboot.model.request.user.ModifyUserRequest;
import de.hainam.app.learn.springboot.model.response.user.UserResponse;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring", builder = @org.mapstruct.Builder(disableBuilder = true))
public interface UserMapper {
  UserResponse toResponse(final UserEntity entity);

  UserEntity toEntity(final CreateUserRequest request);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
  @Mapping(target = "id", ignore = true)
  UserEntity updateEntity(final ModifyUserRequest request, final @MappingTarget UserEntity entity);
}
