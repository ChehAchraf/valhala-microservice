package com.valhala.videoservice.dto.request;

import com.valhala.videoservice.entites.enums.VideoCategory;
import com.valhala.videoservice.entites.enums.VideoType;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VideoRequest {

    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
    private String title;

    @Size(max = 5000, message = "Description must not exceed 5000 characters")
    private String description;

    private String thumbnailUrl;

    /**
     * Must be a YouTube embed URL in the format:
     * https://www.youtube.com/embed/{videoId}
     * Example: https://www.youtube.com/embed/dQw4w9WgXcQ
     */
    @Pattern(
        regexp = "^https://www\\.youtube\\.com/embed/[\\w-]+$",
        message = "trailerUrl must be a valid YouTube embed URL (e.g. https://www.youtube.com/embed/videoId)"
    )
    private String trailerUrl;

    @Min(value = 1, message = "Duration must be at least 1 minute")
    @Max(value = 1000, message = "Duration must not exceed 1000 minutes")
    private Integer duration;

    @Min(value = 1888, message = "Release year must be 1888 or later (first film ever made)")
    @Max(value = 2100, message = "Release year seems unrealistic")
    private Integer releaseYear;

    @NotNull(message = "Video type is required")
    private VideoType type;

    @NotNull(message = "Video category is required")
    private VideoCategory category;

    @DecimalMin(value = "0.0", message = "Rating must be at least 0.0")
    @DecimalMax(value = "10.0", message = "Rating must not exceed 10.0")
    private Double rating;

    @Size(max = 255, message = "Director name must not exceed 255 characters")
    private String director;

    private String cast;
}
