package com.valhala.userservice.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class WatchHistoryRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Video ID is required")
    private Long videoId;

    @Min(value = 0, message = "Progress time cannot be negative")
    private Integer progressTime;

    private Boolean completed;
}
