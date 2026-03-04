package com.valhala.userservice.controller;

import com.valhala.userservice.dto.request.WatchHistoryRequest;
import com.valhala.userservice.dto.response.WatchHistoryDetailedResponse;
import com.valhala.userservice.dto.response.WatchHistoryResponse;
import com.valhala.userservice.service.WatchHistoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/watch-history")
@RequiredArgsConstructor
public class WatchHistoryController {

    private final WatchHistoryService watchHistoryService;

    @PostMapping
    public ResponseEntity<WatchHistoryResponse> recordHistory(@Valid @RequestBody WatchHistoryRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(watchHistoryService.recordWatchHistory(request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WatchHistoryResponse>> getHistoryByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(watchHistoryService.getHistoryByUser(userId));
    }

    @GetMapping("/user/{userId}/detailed")
    public ResponseEntity<List<WatchHistoryDetailedResponse>> getDetailedHistoryByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(watchHistoryService.getDetailedHistoryByUser(userId));
    }

    @PatchMapping("/{historyId}/progress")
    public ResponseEntity<WatchHistoryResponse> updateProgress(
            @PathVariable Long historyId,
            @RequestParam(required = false) Integer progressTime,
            @RequestParam(required = false) Boolean completed) {
        return ResponseEntity.ok(watchHistoryService.updateProgress(historyId, progressTime, completed));
    }
}

