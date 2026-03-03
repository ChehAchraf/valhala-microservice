package com.valhala.userservice.mapper;

import com.valhala.userservice.dto.request.UserRequest;
import com.valhala.userservice.dto.response.UserResponse;
import com.valhala.userservice.entites.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface UserMapper {

    UserResponse toResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "watchlists", ignore = true)
    @Mapping(target = "watchHistories", ignore = true)
    User toEntity(UserRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "watchlists", ignore = true)
    @Mapping(target = "watchHistories", ignore = true)
    void updateEntityFromRequest(UserRequest request, @MappingTarget User user);
}
