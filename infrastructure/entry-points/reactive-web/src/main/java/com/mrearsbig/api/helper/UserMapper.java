package com.mrearsbig.api.helper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.mrearsbig.api.dto.user.UserRequest;
import com.mrearsbig.api.dto.user.UserResponse;
import com.mrearsbig.model.role.Role;
import com.mrearsbig.model.user.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    User toDomain(UserRequest request);

    UserResponse toResponse(User user);

    default Role toRole(Integer value) {
        return value != null ? Role.builder().id(value).build() : null;
    }

    default Integer map(Role role) {
        return role != null ? role.getId() : null;
    }
}
