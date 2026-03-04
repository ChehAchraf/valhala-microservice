package com.valhala.userservice.dto;

/**
 * Lightweight DTO mirroring the video-service VideoResponse.
 * Only the fields needed for display in watchlist / history are included.
 */
public record VideoDto(
        Long id,
        String title,
        String thumbnailUrl,
        String trailerUrl,
        String type,
        String category,
        Double rating,
        String director
) {}
