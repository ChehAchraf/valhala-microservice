package com.valhala.userservice.dto.response;

import com.valhala.userservice.dto.VideoDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class WatchlistDetailedResponse {

    private Long id;
    private Long userId;
    private Long videoId;
    private LocalDateTime addedAt;

    /**
     * Populated via Feign call to video-service.
     * Null if the video-service is unavailable or the video no longer exists.
     */
    private VideoDto video;
}
