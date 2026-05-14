package com.microservices.system-service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.microservices.system-service.dto.*;
import java.util.List;

/**
 * Feign client for Vet Service microservice.
 * Auto-generated for inter-service communication.
 */
@FeignClient(
    name = "vet-service-service",
    fallback = VetServiceClientFallback.class
)
public interface VetServiceClient {

    // TODO: Add service-specific methods here
    // Example:
    // @GetMapping("/vet-service/api/resource/{id}")
    // ResourceDto getResource(@PathVariable Long id);
    
    // @PostMapping("/vet-service/api/resource")
    // ResourceDto createResource(@RequestBody ResourceDto dto);

}
