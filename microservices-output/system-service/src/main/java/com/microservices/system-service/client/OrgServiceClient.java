package com.microservices.system-service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.microservices.system-service.dto.*;
import java.util.List;

/**
 * Feign client for Org Service microservice.
 * Auto-generated for inter-service communication.
 */
@FeignClient(
    name = "org-service-service",
    fallback = OrgServiceClientFallback.class
)
public interface OrgServiceClient {

    // TODO: Add service-specific methods here
    // Example:
    // @GetMapping("/org-service/api/resource/{id}")
    // ResourceDto getResource(@PathVariable Long id);
    
    // @PostMapping("/org-service/api/resource")
    // ResourceDto createResource(@RequestBody ResourceDto dto);

}
