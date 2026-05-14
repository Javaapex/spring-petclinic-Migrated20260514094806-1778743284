# Owner Service Microservice

This microservice was auto-generated during the monolith-to-microservices migration.

## Service Details

- **Service Name**: owner-service-service
- **Port**: 8100
- **Package**: org.springframework.samples.petclinic.owner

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
docker build -t owner-service-service .
docker run -p 8100:8100 owner-service-service
```

## API Endpoints

All REST endpoints are prefixed with `/owner-service`.

Example:
- GET `/owner-service/api/resources`
- POST `/owner-service/api/resources`

## Service Discovery

This service registers with Eureka Service Discovery at startup.

Configuration: See `application.yml`

## Database

PostgreSQL database: `owner-service_db`

## Testing

```bash
mvn test
```

## Scaling Signals



## Related Services

Communicates with: (defined in application.yml and Feign clients)
