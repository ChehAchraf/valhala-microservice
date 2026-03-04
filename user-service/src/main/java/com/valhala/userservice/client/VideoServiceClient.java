package com.valhala.userservice.client;

import com.valhala.userservice.dto.VideoDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/**
 * Feign client for the video-service.
 * Service name "video-service" must match the spring.application.name
 * registered in Eureka by the video-service.
 */
@FeignClient(name = "video-service")
public interface VideoServiceClient {

    @GetMapping("/api/v1/videos/{id}")
    VideoDto getVideoById(@PathVariable("id") Long id);
}
