package com.microservices.system-service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.microservices.system-service.dto.*;
import java.util.List;

/**
 * Feign client for Owner Service microservice.
 * Auto-generated for inter-service communication.
 */
@FeignClient(
    name = "owner-service-service",
    fallback = OwnerServiceClientFallback.class
)
public interface OwnerServiceClient {

    // TODO: Add service-specific methods here
    // Example:
    // @GetMapping("/owner-service/api/resource/{id}")
    // ResourceDto getResource(@PathVariable Long id);
    
    // @PostMapping("/owner-service/api/resource")
    // ResourceDto createResource(@RequestBody ResourceDto dto);

}
