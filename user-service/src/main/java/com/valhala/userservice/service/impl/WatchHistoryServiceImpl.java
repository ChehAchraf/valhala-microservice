package com.valhala.userservice.service.impl;

import com.valhala.userservice.client.VideoServiceClient;
import com.valhala.userservice.dto.VideoDto;
import com.valhala.userservice.dto.request.WatchHistoryRequest;
import com.valhala.userservice.dto.response.WatchHistoryDetailedResponse;
import com.valhala.userservice.dto.response.WatchHistoryResponse;
import com.valhala.userservice.entites.User;
import com.valhala.userservice.entites.WatchHistory;
import com.valhala.userservice.exception.ResourceNotFoundException;
import com.valhala.userservice.mapper.WatchHistoryMapper;
import com.valhala.userservice.repository.UserRepository;
import com.valhala.userservice.repository.WatchHistoryRepository;
import com.valhala.userservice.service.WatchHistoryService;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class WatchHistoryServiceImpl implements WatchHistoryService {

    private final WatchHistoryRepository watchHistoryRepository;
    private final UserRepository userRepository;
    private final WatchHistoryMapper watchHistoryMapper;
    private final VideoServiceClient videoServiceClient;

    @Override
    public WatchHistoryResponse recordWatchHistory(WatchHistoryRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", request.getUserId()));

        // If a record already exists for this user+video, update it instead of creating a duplicate
        WatchHistory watchHistory = watchHistoryRepository
                .findByUserIdAndVideoId(request.getUserId(), request.getVideoId())
                .map(existing -> {
                    existing.setWatchedAt(LocalDateTime.now());
                    existing.setProgressTime(request.getProgressTime());
                    existing.setCompleted(request.getCompleted());
                    return existing;
                })
                .orElse(WatchHistory.builder()
                        .user(user)
                        .videoId(request.getVideoId())
                        .watchedAt(LocalDateTime.now())
                        .progressTime(request.getProgressTime())
                        .completed(request.getCompleted() != null ? request.getCompleted() : false)
                        .build());

        return watchHistoryMapper.toResponse(watchHistoryRepository.save(watchHistory));
    }

    @Override
    @Transactional(readOnly = true)
    public List<WatchHistoryResponse> getHistoryByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User", "id", userId);
        }
        return watchHistoryRepository.findByUserIdOrderByWatchedAtDesc(userId)
                .stream()
                .map(watchHistoryMapper::toResponse)
                .toList();
    }

    @Override
    public WatchHistoryResponse updateProgress(Long historyId, Integer progressTime, Boolean completed) {
        WatchHistory history = watchHistoryRepository.findById(historyId)
                .orElseThrow(() -> new ResourceNotFoundException("WatchHistory", "id", historyId));

        if (progressTime != null) history.setProgressTime(progressTime);
        if (completed != null)    history.setCompleted(completed);
        history.setWatchedAt(LocalDateTime.now());

        return watchHistoryMapper.toResponse(watchHistoryRepository.save(history));
    }

    @Override
    @Transactional(readOnly = true)
    public List<WatchHistoryDetailedResponse> getDetailedHistoryByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User", "id", userId);
        }
        return watchHistoryRepository.findByUserIdOrderByWatchedAtDesc(userId)
                .stream()
                .map(entry -> {
                    VideoDto video = fetchVideoSafely(entry.getVideoId());
                    return WatchHistoryDetailedResponse.builder()
                            .id(entry.getId())
                            .userId(userId)
                            .videoId(entry.getVideoId())
                            .watchedAt(entry.getWatchedAt())
                            .progressTime(entry.getProgressTime())
                            .completed(entry.getCompleted())
                            .video(video)
                            .build();
                })
                .toList();
    }

    /**
     * Calls video-service via Feign. Returns null on any error
     * (service down, 404, network timeout) instead of propagating the exception.
     */
    private VideoDto fetchVideoSafely(Long videoId) {
        try {
            return videoServiceClient.getVideoById(videoId);
        } catch (FeignException e) {
            log.warn("Could not fetch video details for videoId={}: {} {}", videoId, e.status(), e.getMessage());
            return null;
        }
    }
}
