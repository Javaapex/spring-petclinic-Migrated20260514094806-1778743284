# Org Service Microservice

This microservice was auto-generated during the monolith-to-microservices migration.

## Service Details

- **Service Name**: org-service-service
- **Port**: 8500
- **Package**: org.springframework.samples.petclinic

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
docker build -t org-service-service .
docker run -p 8500:8500 org-service-service
```

## API Endpoints

All REST endpoints are prefixed with `/org-service`.

Example:
- GET `/org-service/api/resources`
- POST `/org-service/api/resources`

## Service Discovery

This service registers with Eureka Service Discovery at startup.

Configuration: See `application.yml`

## Database

PostgreSQL database: `org-service_db`

## Testing

```bash
mvn test
```

## Scaling Signals

- IO-intensive work

## Related Services

Communicates with: (defined in application.yml and Feign clients)
