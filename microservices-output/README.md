# Microservices Architecture - Auto-Generated Conversion

This directory contains a complete microservices architecture generated from a monolithic Java application using JavaAPEX Migration Framework.

## Generated Services

- **Owner Service** (`owner-service`) - Port 8100
- **Vet Service** (`vet-service`) - Port 8200
- **Model Service** (`model-service`) - Port 8300
- **System Service** (`system-service`) - Port 8400
- **Org Service** (`org-service`) - Port 8500

## Infrastructure Services

- **API Gateway**: Central entry point for all services (Port 8080)
- **Eureka Server**: Service discovery and registry (Port 8761)
- **Config Server**: Centralized configuration management (Port 8888)
- **PostgreSQL Databases**: Individual database per service (Ports 5432+)

## Quick Start - Docker Compose (Recommended)

### Prerequisites

- Docker Desktop installed
- At least 4GB RAM available for Docker
- Ports 8080, 8761, 8888, 5432-5435 available

### Steps

```bash
# Navigate to the microservices directory
cd microservices-output

# Build all services (this will take 5-10 minutes on first run)
docker-compose build

# Start all services in background
docker-compose up -d

# Check if all services are running
docker-compose ps

# View logs for all services
docker-compose logs -f

# View logs for a specific service
docker-compose logs -f <service-name>-service

# Stop all services
docker-compose down

# Stop and remove all data (including databases)
docker-compose down -v
```

### Access Points After Docker Start

- **API Gateway**: http://localhost:8080
- **Eureka Dashboard**: http://localhost:8761
- **Service 1**: http://localhost:8100/service1
- **Service 2**: http://localhost:8200/service2
- **Service N**: http://localhost:81XX/serviceN

### Verify Services Are Running

```bash
# Check Eureka dashboard - should show all services registered
curl http://localhost:8761

# Check API Gateway health
curl http://localhost:8080/actuator/health

# Check individual service health
curl http://localhost:8100/actuator/health
```

## Quick Start - Local Maven Development

### Prerequisites

- JDK 17+ installed
- Maven 3.9+ installed
- PostgreSQL 15+ installed locally
- Ports 8100-8200, 8761, 8888, 5432-5435 available

### Steps

1. **Start PostgreSQL**
   ```bash
   # Ensure PostgreSQL is running and create databases
   psql -U postgres -c "CREATE DATABASE owner_db;"
   psql -U postgres -c "CREATE DATABASE vet_db;"
   psql -U postgres -c "CREATE DATABASE model_db;"
   # ... create databases for all services
   ```

2. **Start Eureka Server**
   ```bash
   cd eureka-server
   mvn spring-boot:run
   ```

3. **Start Config Server (in new terminal)**
   ```bash
   cd config-server
   mvn spring-boot:run
   ```

4. **Start API Gateway (in new terminal)**
   ```bash
   cd api-gateway
   mvn spring-boot:run
   ```

5. **Start Each Microservice (in separate terminals)**
   ```bash
   cd <service-name>
   mvn spring-boot:run
   ```

## Kubernetes Deployment

### Prerequisites

- kubectl installed and configured
- Kubernetes cluster (minikube, kind, or cloud provider)
- Docker images pushed to registry

### Steps

```bash
# Create namespace
kubectl apply -f kubernetes/namespace.yaml

# Deploy all services
kubectl apply -f kubernetes/

# Verify deployments
kubectl get deployments -n microservices
kubectl get pods -n microservices
kubectl get services -n microservices

# Port forward to API Gateway
kubectl port-forward svc/api-gateway 8080:80 -n microservices

# View logs
kubectl logs -f deployment/<service-name>-deployment -n microservices

# Scale a service
kubectl scale deployment/<service-name>-deployment --replicas=3 -n microservices
```

## Architecture Overview

```
┌────────────────────────────────────────────────────────┐
│                    Client Applications                  │
│            (Web UI, Mobile Apps, 3rd Party)           │
└─────────────────────────┬────────────────────────────┘
                          │ HTTP/REST
                          ▼
        ┌─────────────────────────────┐
        │   API Gateway               │
        │  Spring Cloud Gateway       │
        │   (Port 8080)               │
        │ • Request Routing           │
        │ • Rate Limiting             │
        │ • Load Balancing            │
        └────────┬────────────────────┘
                 │
    ┌────────────┼────────────┐
    │            │            │
    ▼            ▼            ▼
┌──────────┐ ┌──────────┐ ┌──────────┐
│ Service1 │ │ Service2 │ │ ServiceN │
│  (8100)  │ │  (8200)  │ │  (81XX)  │
│          │ │          │ │          │
│ Context  │ │ Context  │ │ Context  │
│  /s1     │ │  /s2     │ │  /sn     │
└────┬─────┘ └────┬─────┘ └────┬─────┘
     │            │            │
     ▼            ▼            ▼
  ┌──────┐    ┌──────┐    ┌──────┐
  │ DB-1 │    │ DB-2 │    │ DB-N │
  │(5433)│    │(5434)│    │(543X)│
  └──────┘    └──────┘    └──────┘

         ┌──────────────────┐
         │ Eureka Server    │
         │  (Port 8761)     │
         │ Service Registry │
         └──────────────────┘

         ┌──────────────────┐
         │ Config Server    │
         │  (Port 8888)     │
         │ Configuration    │
         └──────────────────┘
```

## Service Details

### Database Separation

Each microservice has its own dedicated PostgreSQL database:

- **owner-service_db**: Database for Owner Service service
- **vet-service_db**: Database for Vet Service service
- **model-service_db**: Database for Model Service service
- **system-service_db**: Database for System Service service
- **org-service_db**: Database for Org Service service

Each service connects to its own database instance via environment variables configured in `docker-compose.yml`

### Inter-Service Communication

Services communicate with each other using:

1. **REST/HTTP** via Feign clients
2. **Service Discovery** via Eureka
3. **Asynchronous messaging** (optional - add Kafka/RabbitMQ)

Example Feign client for service-to-service calls:

```java
@FeignClient(name = "owner-service")
public interface OwnerServiceClient {
    @GetMapping("/api/owners/{id}")
    OwnerDTO getOwner(@PathVariable Long id);
}
```

### Health Checks

All services expose health check endpoints:

- **Liveness probe**: `/actuator/health/live`
- **Readiness probe**: `/actuator/health/ready`
- **Full health**: `/actuator/health`

Health checks are used by Docker Compose and Kubernetes for service management.

## Migration Checklist

Recommended steps to complete the microservices migration:

### Phase 1: Validation & Testing
- [ ] All services start successfully in Docker
- [ ] Eureka shows all services registered
- [ ] API Gateway routes requests correctly
- [ ] Database connectivity verified for each service
- [ ] Unit tests pass in each service

### Phase 2: Integration & Communication
- [ ] Inter-service REST communication working
- [ ] Feign clients configured and tested
- [ ] Error handling and timeouts configured
- [ ] Circuit breakers implemented (Resilience4j)
- [ ] Retry logic configured

### Phase 3: Data & State Management
- [ ] Database schemas migrated per service
- [ ] Data isolation verified
- [ ] Transactions handled correctly across services
- [ ] Eventual consistency patterns implemented
- [ ] Saga pattern for distributed transactions (if needed)

### Phase 4: Operations & Monitoring
- [ ] Centralized logging configured (ELK, Loki, etc.)
- [ ] Distributed tracing enabled (Sleuth, Jaeger)
- [ ] Prometheus metrics exported
- [ ] Alerting rules configured
- [ ] Dashboard created in Grafana

### Phase 5: Security
- [ ] API Gateway authentication/authorization
- [ ] Service-to-service mTLS (optional)
- [ ] Secrets management (Vault, Kubernetes Secrets)
- [ ] CORS policies configured
- [ ] Rate limiting enabled

### Phase 6: Production Readiness
- [ ] Load testing completed
- [ ] Performance tuning done
- [ ] Disaster recovery plan
- [ ] Backup/restore procedures tested
- [ ] Documentation complete
- [ ] CI/CD pipeline operational

## Common Operations

### Adding a New Service

1. **Scaffold new service** (copy from existing):
   ```bash
   cp -r <existing-service> <new-service>
   cd <new-service>
   ```

2. **Update pom.xml**:
   - Change `<artifactId>` to new service name
   - Change `<name>` to display name

3. **Update application.yml**:
   - Change `spring.application.name`
   - Update database URL: `postgres-<new-service>`
   - Update server port (8100, 8200, etc.)

4. **Add to docker-compose.yml**:
   - Add database service
   - Add microservice configuration
   - Add to volumes

5. **Restart services**:
   ```bash
   docker-compose up -d
   ```

### Scaling a Service

**Using Docker Compose**:
```bash
docker-compose up -d --scale <service>-service=3
```

**Using Kubernetes**:
```bash
kubectl scale deployment <service>-deployment --replicas=3 -n microservices
```

### Monitoring Service Logs

**Docker Compose**:
```bash
# All services
docker-compose logs -f

# Specific service
docker-compose logs -f <service>-service

# Last 100 lines
docker-compose logs --tail=100 <service>-service
```

**Kubernetes**:
```bash
# View logs
kubectl logs deployment/<service>-deployment -n microservices

# Follow logs
kubectl logs -f deployment/<service>-deployment -n microservices

# Multiple replicas
kubectl logs -f deployment/<service>-deployment --all-containers=true -n microservices
```

### Accessing Service Databases

**From local machine**:
```bash
# Connect to service database
psql -h localhost -p 5432 -U postgres -d <service>_db

# If using Docker, get the right port:
docker-compose ps | grep postgres
```

**From Kubernetes**:
```bash
# Port forward to database
kubectl port-forward svc/postgres-<service> 5432:5432 -n microservices

# Then connect
psql -h localhost -U postgres -d <service>_db
```

## Troubleshooting

### Services not registering with Eureka

1. Check Eureka server is running:
   ```bash
   curl http://localhost:8761
   ```

2. Check service logs:
   ```bash
   docker-compose logs <service>-service
   ```

3. Verify `EUREKA_CLIENT_SERVICEURL_DEFAULTZONE` is correct

### API Gateway routing not working

1. Check gateway logs:
   ```bash
   docker-compose logs api-gateway
   ```

2. Verify routes in `api-gateway/src/main/resources/application.yml`

3. Check service names match Eureka registration

### Database connection errors

1. Verify database containers are running:
   ```bash
   docker-compose ps | grep postgres
   ```

2. Check database credentials in `docker-compose.yml`

3. Verify database was initialized:
   ```bash
   docker-compose logs postgres-<service>
   ```

### Port already in use

1. Find service using port:
   ```bash
   netstat -ano | findstr :<port>  # Windows
   lsof -i :<port>  # macOS/Linux
   ```

2. Kill the process or use different port

## Performance Tuning

### JVM Settings

Adjust `JAVA_OPTS` in `docker-compose.yml`:

```yaml
environment:
  JAVA_OPTS: -Xmx512m -Xms256m -XX:+UseG1GC -XX:MaxGCPauseMillis=200
```

### Database Connection Pool

Adjust in `application.yml`:

```yaml
spring:
  datasource:
    hikari:
      maximum-pool-size: 20
      minimum-idle: 5
      idle-timeout: 600000
```

### Server Thread Pool

Adjust in `application.yml`:

```yaml
server:
  tomcat:
    threads:
      max: 200
      min-spare: 10
    max-connections: 10000
```

## Next Steps

1. **Customize Services**: Modify service logic to fit your needs
2. **Add Authentication**: Integrate with OAuth2/Keycloak
3. **Implement Caching**: Add Redis for distributed caching
4. **Add Message Queue**: Integrate Kafka/RabbitMQ for async processing
5. **Set Up Monitoring**: Configure Prometheus + Grafana
6. **Enable Tracing**: Add Spring Cloud Sleuth + Jaeger
7. **API Documentation**: Add SpringDoc/Swagger for API docs

## References

- [Spring Cloud Documentation](https://spring.io/projects/spring-cloud)
- [Spring Boot Reference](https://spring.io/projects/spring-boot)
- [Microservices Patterns](https://microservices.io/patterns)
- [Docker Documentation](https://docs.docker.com/)
- [Kubernetes Documentation](https://kubernetes.io/docs/)

## Support & Contributing

For issues or improvements, please refer to the JavaAPEX documentation or contact your system administrator.

---
Generated on 2026-05-14T12:51:20.516888 by JavaAPEX Microservices Generator
