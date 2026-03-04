package com.valhala.videoservice.entites;

import com.valhala.videoservice.entites.enums.VideoCategory;
import com.valhala.videoservice.entites.enums.VideoType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String thumbnailUrl;

    // Must be a YouTube embed URL: https://www.youtube.com/embed/{videoId}
    private String trailerUrl;

    // Duration in minutes
    private Integer duration;

    private Integer releaseYear;

    @Enumerated(EnumType.STRING)
    private VideoType type;

    @Enumerated(EnumType.STRING)
    private VideoCategory category;

    // Rating from 0.0 to 10.0
    private Double rating;

    private String director;

    // Comma-separated list of cast members
    private String cast;
}
