package com.valhala.videoservice.repository;

import com.valhala.videoservice.entites.Video;
import com.valhala.videoservice.entites.enums.VideoCategory;
import com.valhala.videoservice.entites.enums.VideoType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {

    // Find all videos by type (FILM or SERIE)
    List<Video> findByType(VideoType type);

    // Find all videos by category (ACTION, COMEDIE, etc.)
    List<Video> findByCategory(VideoCategory category);

    // Search by title (case-insensitive, partial match)
    List<Video> findByTitleContainingIgnoreCase(String keyword);

    // Find videos by director
    List<Video> findByDirectorIgnoreCase(String director);

    // Find videos by type and category combined
    List<Video> findByTypeAndCategory(VideoType type, VideoCategory category);

    // Find videos by release year
    List<Video> findByReleaseYear(Integer releaseYear);

    // Find top-rated videos (rating >= threshold)
    List<Video> findByRatingGreaterThanEqual(Double minRating);
}
