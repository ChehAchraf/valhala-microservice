package com.valhala.videoservice.service;

import com.valhala.videoservice.dto.request.VideoRequest;
import com.valhala.videoservice.dto.response.VideoResponse;
import com.valhala.videoservice.entites.enums.VideoCategory;
import com.valhala.videoservice.entites.enums.VideoType;

import java.util.List;

public interface VideoService {

    VideoResponse createVideo(VideoRequest request);

    VideoResponse getVideoById(Long id);

    List<VideoResponse> getAllVideos();

    VideoResponse updateVideo(Long id, VideoRequest request);

    void deleteVideo(Long id);

    List<VideoResponse> getVideosByType(VideoType type);

    List<VideoResponse> getVideosByCategory(VideoCategory category);

    List<VideoResponse> searchVideosByTitle(String keyword);

    List<VideoResponse> getVideosByTypeAndCategory(VideoType type, VideoCategory category);

    List<VideoResponse> getTopRatedVideos(Double minRating);
}
