package com.valhala.userservice.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WatchHistoryResponse {

    private Long id;
    private Long userId;
    private Long videoId;
    private LocalDateTime watchedAt;
    private Integer progressTime;
    private Boolean completed;
}
