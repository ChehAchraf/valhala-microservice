package com.valhala.userservice.service.impl;

import com.valhala.userservice.client.VideoServiceClient;
import com.valhala.userservice.dto.VideoDto;
import com.valhala.userservice.dto.request.WatchlistRequest;
import com.valhala.userservice.dto.response.WatchlistDetailedResponse;
import com.valhala.userservice.dto.response.WatchlistResponse;
import com.valhala.userservice.entites.User;
import com.valhala.userservice.entites.Watchlist;
import com.valhala.userservice.exception.ResourceNotFoundException;
import com.valhala.userservice.mapper.WatchlistMapper;
import com.valhala.userservice.repository.UserRepository;
import com.valhala.userservice.repository.WatchlistRepository;
import com.valhala.userservice.service.WatchlistService;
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
public class WatchlistServiceImpl implements WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final UserRepository userRepository;
    private final WatchlistMapper watchlistMapper;
    private final VideoServiceClient videoServiceClient;

    @Override
    public WatchlistResponse addToWatchlist(WatchlistRequest request) {
        if (watchlistRepository.existsByUserIdAndVideoId(request.getUserId(), request.getVideoId())) {
            throw new IllegalStateException("Video " + request.getVideoId() + " is already in the watchlist for user " + request.getUserId());
        }
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", request.getUserId()));

        Watchlist watchlist = Watchlist.builder()
                .user(user)
                .videoId(request.getVideoId())
                .addedAt(LocalDateTime.now())
                .build();

        return watchlistMapper.toResponse(watchlistRepository.save(watchlist));
    }

    @Override
    public void removeFromWatchlist(Long watchlistId) {
        if (!watchlistRepository.existsById(watchlistId)) {
            throw new ResourceNotFoundException("Watchlist entry", "id", watchlistId);
        }
        watchlistRepository.deleteById(watchlistId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WatchlistResponse> getWatchlistByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User", "id", userId);
        }
        return watchlistRepository.findByUserId(userId)
                .stream()
                .map(watchlistMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<WatchlistDetailedResponse> getDetailedWatchlistByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User", "id", userId);
        }
        return watchlistRepository.findByUserId(userId)
                .stream()
                .map(entry -> {
                    VideoDto video = fetchVideoSafely(entry.getVideoId());
                    return WatchlistDetailedResponse.builder()
                            .id(entry.getId())
                            .userId(userId)
                            .videoId(entry.getVideoId())
                            .addedAt(entry.getAddedAt())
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
