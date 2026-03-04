package com.valhala.userservice.service;

import com.valhala.userservice.dto.request.WatchHistoryRequest;
import com.valhala.userservice.dto.response.WatchHistoryDetailedResponse;
import com.valhala.userservice.dto.response.WatchHistoryResponse;

import java.util.List;

public interface WatchHistoryService {

    WatchHistoryResponse recordWatchHistory(WatchHistoryRequest request);

    List<WatchHistoryResponse> getHistoryByUser(Long userId);

    WatchHistoryResponse updateProgress(Long historyId, Integer progressTime, Boolean completed);

    List<WatchHistoryDetailedResponse> getDetailedHistoryByUser(Long userId);
}

