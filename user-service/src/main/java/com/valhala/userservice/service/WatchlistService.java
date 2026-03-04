package com.valhala.userservice.service;

import com.valhala.userservice.dto.request.WatchlistRequest;
import com.valhala.userservice.dto.response.WatchlistDetailedResponse;
import com.valhala.userservice.dto.response.WatchlistResponse;

import java.util.List;

public interface WatchlistService {

    WatchlistResponse addToWatchlist(WatchlistRequest request);

    void removeFromWatchlist(Long watchlistId);

    List<WatchlistResponse> getWatchlistByUser(Long userId);

    List<WatchlistDetailedResponse> getDetailedWatchlistByUser(Long userId);
}

