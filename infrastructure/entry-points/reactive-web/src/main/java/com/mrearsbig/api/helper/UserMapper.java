package com.mrearsbig.api.helper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.mrearsbig.api.dto.UserRequest;
import com.mrearsbig.api.dto.UserResponse;
import com.mrearsbig.model.user.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    User toModel(UserRequest request);
    
    UserResponse toResponse(User user);
}
