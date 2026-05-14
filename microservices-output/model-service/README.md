# Model Service Microservice

This microservice was auto-generated during the monolith-to-microservices migration.

## Service Details

- **Service Name**: model-service-service
- **Port**: 8300
- **Package**: org.springframework.samples.petclinic.model

## Building

```bash
mvn clean package
```

## Running

```bash
mvn spring-boot:run
```

## Docker

Build and run with Docker:

```bash
docker build -t model-service-service .
docker run -p 8300:8300 model-service-service
```

## API Endpoints

All REST endpoints are prefixed with `/model-service`.

Example:
- GET `/model-service/api/resources`
- POST `/model-service/api/resources`

## Service Discovery

This service registers with Eureka Service Discovery at startup.

Configuration: See `application.yml`

## Database

PostgreSQL database: `model-service_db`

## Testing

```bash
mvn test
```

## Scaling Signals



## Related Services

Communicates with: (defined in application.yml and Feign clients)
