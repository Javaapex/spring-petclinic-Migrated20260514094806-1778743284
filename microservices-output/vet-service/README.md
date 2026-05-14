# Vet Service Microservice

This microservice was auto-generated during the monolith-to-microservices migration.

## Service Details

- **Service Name**: vet-service-service
- **Port**: 8200
- **Package**: org.springframework.samples.petclinic.vet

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
docker build -t vet-service-service .
docker run -p 8200:8200 vet-service-service
```

## API Endpoints

All REST endpoints are prefixed with `/vet-service`.

Example:
- GET `/vet-service/api/resources`
- POST `/vet-service/api/resources`

## Service Discovery

This service registers with Eureka Service Discovery at startup.

Configuration: See `application.yml`

## Database

PostgreSQL database: `vet-service_db`

## Testing

```bash
mvn test
```

## Scaling Signals



## Related Services

Communicates with: (defined in application.yml and Feign clients)
