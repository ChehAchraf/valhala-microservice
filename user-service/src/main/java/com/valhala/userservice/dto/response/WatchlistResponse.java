package com.valhala.userservice.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class WatchlistResponse {

    private Long id;
    private Long userId;
    private Long videoId;
    private LocalDateTime addedAt;
}
