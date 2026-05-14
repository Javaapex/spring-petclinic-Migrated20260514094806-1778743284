# API Gateway

Central entry point for all microservices.

Routes all requests to appropriate services based on URL patterns.

## Features

- Service discovery integration
- Load balancing
- Rate limiting
- Request/Response filtering
- Circuit breaking (optional)

## Running

```bash
mvn spring-boot:run
```

Gateway runs on http://localhost:8080
