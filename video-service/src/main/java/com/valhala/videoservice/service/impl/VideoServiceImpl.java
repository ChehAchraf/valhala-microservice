package com.valhala.videoservice.service.impl;

import com.valhala.videoservice.dto.request.VideoRequest;
import com.valhala.videoservice.dto.response.VideoResponse;
import com.valhala.videoservice.entites.Video;
import com.valhala.videoservice.entites.enums.VideoCategory;
import com.valhala.videoservice.entites.enums.VideoType;
import com.valhala.videoservice.exception.ResourceNotFoundException;
import com.valhala.videoservice.mapper.VideoMapper;
import com.valhala.videoservice.repository.VideoRepository;
import com.valhala.videoservice.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class VideoServiceImpl implements VideoService {

    private final VideoRepository videoRepository;
    private final VideoMapper videoMapper;

    @Override
    public VideoResponse createVideo(VideoRequest request) {
        Video video = videoMapper.toEntity(request);
        Video saved = videoRepository.save(video);
        return videoMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public VideoResponse getVideoById(Long id) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video", "id", id));
        return videoMapper.toResponse(video);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponse> getAllVideos() {
        return videoRepository.findAll()
                .stream()
                .map(videoMapper::toResponse)
                .toList();
    }

    @Override
    public VideoResponse updateVideo(Long id, VideoRequest request) {
        Video video = videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video", "id", id));
        videoMapper.updateEntityFromRequest(request, video);
        Video updated = videoRepository.save(video);
        return videoMapper.toResponse(updated);
    }

    @Override
    public void deleteVideo(Long id) {
        if (!videoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Video", "id", id);
        }
        videoRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponse> getVideosByType(VideoType type) {
        return videoRepository.findByType(type)
                .stream()
                .map(videoMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponse> getVideosByCategory(VideoCategory category) {
        return videoRepository.findByCategory(category)
                .stream()
                .map(videoMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponse> searchVideosByTitle(String keyword) {
        return videoRepository.findByTitleContainingIgnoreCase(keyword)
                .stream()
                .map(videoMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponse> getVideosByTypeAndCategory(VideoType type, VideoCategory category) {
        return videoRepository.findByTypeAndCategory(type, category)
                .stream()
                .map(videoMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<VideoResponse> getTopRatedVideos(Double minRating) {
        return videoRepository.findByRatingGreaterThanEqual(minRating)
                .stream()
                .map(videoMapper::toResponse)
                .toList();
    }
}
