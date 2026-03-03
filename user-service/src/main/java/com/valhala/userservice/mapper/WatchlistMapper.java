package com.valhala.userservice.mapper;

import com.valhala.userservice.dto.request.WatchlistRequest;
import com.valhala.userservice.dto.response.WatchlistResponse;
import com.valhala.userservice.entites.Watchlist;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface WatchlistMapper {

    @Mapping(source = "user.id", target = "userId")
    WatchlistResponse toResponse(Watchlist watchlist);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "addedAt", ignore = true)
    Watchlist toEntity(WatchlistRequest request);
}
