package com.valhala.userservice.controller;

import com.valhala.userservice.dto.request.WatchlistRequest;
import com.valhala.userservice.dto.response.WatchlistDetailedResponse;
import com.valhala.userservice.dto.response.WatchlistResponse;
import com.valhala.userservice.service.WatchlistService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/watchlist")
@RequiredArgsConstructor
public class WatchlistController {

    private final WatchlistService watchlistService;

    @PostMapping
    public ResponseEntity<WatchlistResponse> addToWatchlist(@Valid @RequestBody WatchlistRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(watchlistService.addToWatchlist(request));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<WatchlistResponse>> getWatchlistByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(watchlistService.getWatchlistByUser(userId));
    }

    @GetMapping("/user/{userId}/detailed")
    public ResponseEntity<List<WatchlistDetailedResponse>> getDetailedWatchlistByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(watchlistService.getDetailedWatchlistByUser(userId));
    }

    @DeleteMapping("/{watchlistId}")
    public ResponseEntity<Void> removeFromWatchlist(@PathVariable Long watchlistId) {
        watchlistService.removeFromWatchlist(watchlistId);
        return ResponseEntity.noContent().build();
    }
}

