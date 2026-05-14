package com.microservices.owner-service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.microservices.owner-service.dto.*;
import java.util.List;

/**
 * Feign client for System Service microservice.
 * Auto-generated for inter-service communication.
 */
@FeignClient(
    name = "system-service-service",
    fallback = SystemServiceClientFallback.class
)
public interface SystemServiceClient {

    // TODO: Add service-specific methods here
    // Example:
    // @GetMapping("/system-service/api/resource/{id}")
    // ResourceDto getResource(@PathVariable Long id);
    
    // @PostMapping("/system-service/api/resource")
    // ResourceDto createResource(@RequestBody ResourceDto dto);

}
