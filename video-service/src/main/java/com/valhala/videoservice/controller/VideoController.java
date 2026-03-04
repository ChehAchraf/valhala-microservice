package com.valhala.videoservice.controller;

import com.valhala.videoservice.dto.request.VideoRequest;
import com.valhala.videoservice.dto.response.VideoResponse;
import com.valhala.videoservice.entites.enums.VideoCategory;
import com.valhala.videoservice.entites.enums.VideoType;
import com.valhala.videoservice.service.VideoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    // -------------------------
    //  Core CRUD Endpoints
    // -------------------------

    @PostMapping
    public ResponseEntity<VideoResponse> createVideo(@Valid @RequestBody VideoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(videoService.createVideo(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideoResponse> getVideoById(@PathVariable Long id) {
        return ResponseEntity.ok(videoService.getVideoById(id));
    }

    @GetMapping
    public ResponseEntity<List<VideoResponse>> getAllVideos() {
        return ResponseEntity.ok(videoService.getAllVideos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<VideoResponse> updateVideo(@PathVariable Long id,
                                                     @Valid @RequestBody VideoRequest request) {
        return ResponseEntity.ok(videoService.updateVideo(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.noContent().build();
    }

    // -------------------------
    //  Filter / Search Endpoints
    // -------------------------

    @GetMapping("/type/{type}")
    public ResponseEntity<List<VideoResponse>> getVideosByType(@PathVariable VideoType type) {
        return ResponseEntity.ok(videoService.getVideosByType(type));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<VideoResponse>> getVideosByCategory(@PathVariable VideoCategory category) {
        return ResponseEntity.ok(videoService.getVideosByCategory(category));
    }

    @GetMapping("/search")
    public ResponseEntity<List<VideoResponse>> searchVideosByTitle(@RequestParam String keyword) {
        return ResponseEntity.ok(videoService.searchVideosByTitle(keyword));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<VideoResponse>> getVideosByTypeAndCategory(
            @RequestParam VideoType type,
            @RequestParam VideoCategory category) {
        return ResponseEntity.ok(videoService.getVideosByTypeAndCategory(type, category));
    }

    @GetMapping("/top-rated")
    public ResponseEntity<List<VideoResponse>> getTopRatedVideos(
            @RequestParam(defaultValue = "7.0") Double minRating) {
        return ResponseEntity.ok(videoService.getTopRatedVideos(minRating));
    }
}
