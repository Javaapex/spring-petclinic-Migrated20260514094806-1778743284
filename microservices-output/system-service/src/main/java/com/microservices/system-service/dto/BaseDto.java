package com.microservices.system-service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Base DTO for inter-service communication.
 * All service DTOs should extend this class.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BaseDto {

    private Long id;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;
    private String updatedBy;

}
