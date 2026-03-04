package com.valhala.videoservice.mapper;

import com.valhala.videoservice.dto.request.VideoRequest;
import com.valhala.videoservice.dto.response.VideoResponse;
import com.valhala.videoservice.entites.Video;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface VideoMapper {

    VideoResponse toResponse(Video video);

    @Mapping(target = "id", ignore = true)
    Video toEntity(VideoRequest request);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromRequest(VideoRequest request, @MappingTarget Video video);
}
