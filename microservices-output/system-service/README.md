# System Service Microservice

This microservice was auto-generated during the monolith-to-microservices migration.

## Service Details

- **Service Name**: system-service-service
- **Port**: 8400
- **Package**: org.springframework.samples.petclinic.system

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
docker build -t system-service-service .
docker run -p 8400:8400 system-service-service
```

## API Endpoints

All REST endpoints are prefixed with `/system-service`.

Example:
- GET `/system-service/api/resources`
- POST `/system-service/api/resources`

## Service Discovery

This service registers with Eureka Service Discovery at startup.

Configuration: See `application.yml`

## Database

PostgreSQL database: `system-service_db`

## Testing

```bash
mvn test
```

## Scaling Signals

- IO-intensive work

## Related Services

Communicates with: (defined in application.yml and Feign clients)
