package com.microservices.system-service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.microservices.system-service.dto.*;
import java.util.List;

/**
 * Feign client for Model Service microservice.
 * Auto-generated for inter-service communication.
 */
@FeignClient(
    name = "model-service-service",
    fallback = ModelServiceClientFallback.class
)
public interface ModelServiceClient {

    // TODO: Add service-specific methods here
    // Example:
    // @GetMapping("/model-service/api/resource/{id}")
    // ResourceDto getResource(@PathVariable Long id);
    
    // @PostMapping("/model-service/api/resource")
    // ResourceDto createResource(@RequestBody ResourceDto dto);

}
