package com.microservices.system-service.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * Standard error response DTO for all services.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponseDto {

    private Integer status;
    private String message;
    private String error;
    private LocalDateTime timestamp;
    private String path;
    private String traceId;

}
