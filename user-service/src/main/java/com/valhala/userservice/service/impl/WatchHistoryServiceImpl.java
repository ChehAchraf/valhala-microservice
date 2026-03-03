package com.valhala.userservice.service.impl;

import com.valhala.userservice.dto.request.WatchHistoryRequest;
import com.valhala.userservice.dto.response.WatchHistoryResponse;
import com.valhala.userservice.entites.User;
import com.valhala.userservice.entites.WatchHistory;
import com.valhala.userservice.exception.ResourceNotFoundException;
import com.valhala.userservice.mapper.WatchHistoryMapper;
import com.valhala.userservice.repository.UserRepository;
import com.valhala.userservice.repository.WatchHistoryRepository;
import com.valhala.userservice.service.WatchHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class WatchHistoryServiceImpl implements WatchHistoryService {

    private final WatchHistoryRepository watchHistoryRepository;
    private final UserRepository userRepository;
    private final WatchHistoryMapper watchHistoryMapper;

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
}
