package com.valhala.userservice.service.impl;

import com.valhala.userservice.dto.request.WatchlistRequest;
import com.valhala.userservice.dto.response.WatchlistResponse;
import com.valhala.userservice.entites.User;
import com.valhala.userservice.entites.Watchlist;
import com.valhala.userservice.exception.ResourceNotFoundException;
import com.valhala.userservice.mapper.WatchlistMapper;
import com.valhala.userservice.repository.UserRepository;
import com.valhala.userservice.repository.WatchlistRepository;
import com.valhala.userservice.service.WatchlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class WatchlistServiceImpl implements WatchlistService {

    private final WatchlistRepository watchlistRepository;
    private final UserRepository userRepository;
    private final WatchlistMapper watchlistMapper;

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
}
