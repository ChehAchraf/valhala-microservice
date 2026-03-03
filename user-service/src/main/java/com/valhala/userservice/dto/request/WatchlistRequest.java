package com.valhala.userservice.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WatchlistRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Video ID is required")
    private Long videoId;
}
