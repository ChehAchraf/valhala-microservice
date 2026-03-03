package com.valhala.userservice.mapper;

import com.valhala.userservice.dto.request.WatchHistoryRequest;
import com.valhala.userservice.dto.response.WatchHistoryResponse;
import com.valhala.userservice.entites.WatchHistory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WatchHistoryMapper {

    @Mapping(source = "user.id", target = "userId")
    WatchHistoryResponse toResponse(WatchHistory watchHistory);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "watchedAt", ignore = true)
    WatchHistory toEntity(WatchHistoryRequest request);
}
