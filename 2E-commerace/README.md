# E-commerce Microservices Platform

A comprehensive microservices-based e-commerce platform built with Spring Boot, React, and modern cloud-native technologies.

## 🏗️ Architecture Overview

```
┌─────────────────┐    ┌─────────────────┐    ┌─────────────────┐
│   React App     │    │   API Gateway   │    │   Eureka Server │
│   (Port 3000)   │◄──►│   (Port 8080)   │◄──►│   (Port 8761)   │
└─────────────────┘    └─────────────────┘    └─────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│                    Microservices                                │
├─────────────────┬─────────────────┬─────────────────────────────┤
│  Auth Service   │ Wishlist Service│    Search Service           │
│  (Port 8081)    │ (Port 8082)     │    (Port 8083)             │
├─────────────────┼─────────────────┼─────────────────────────────┤
│Location Service │Recommendation   │    Other Services           │
│(Port 8084)      │Service (8085)   │                            │
└─────────────────┴─────────────────┴─────────────────────────────┘
                                │
                                ▼
┌─────────────────────────────────────────────────────────────────┐
│                Infrastructure Services                           │
├─────────────────┬─────────────────┬─────────────────────────────┤
│   PostgreSQL    │     Redis       │    Elasticsearch            │
│   (Port 5432)   │   (Port 6379)   │    (Port 9200)             │
├─────────────────┼─────────────────┼─────────────────────────────┤
│     Kibana      │     Kafka       │    Kafka UI                 │
│   (Port 5601)   │   (Port 9092)   │    (Port 8086)             │
└─────────────────┴─────────────────┴─────────────────────────────┘
```

## 🚀 Quick Start

### Prerequisites
- Java 21+
- Maven 3.8+
- Docker & Docker Compose
- Node.js 16+
- npm or yarn

### 1. Start Infrastructure Services
```bash
cd 2E-commerace
docker-compose up -d
```

### 2. Start All Microservices
```bash
# Windows
start-services.bat

# Linux/Mac
./start-services.sh
```

### 3. Start Frontend
```bash
# Windows
cd frontend
start-frontend.bat

# Linux/Mac
cd frontend
./start-frontend.sh
```

## 📱 Service URLs

### Core Services
- **Eureka Server**: http://localhost:8761
- **API Gateway**: http://localhost:8080
- **Auth Service**: http://localhost:8081
- **Wishlist Service**: http://localhost:8082
- **Search Service**: http://localhost:8083
- **Location Availability Service**: http://localhost:8084
- **Recommendation Service**: http://localhost:8085

### Infrastructure Services
- **PostgreSQL**: localhost:5432
- **Redis**: localhost:6379
- **Elasticsearch**: http://localhost:9200
- **Kibana**: http://localhost:5601
- **Kafka**: localhost:9092
- **Kafka UI**: http://localhost:8086

### Frontend
- **React App**: http://localhost:3000

## 🔧 Configuration

### Database Configuration
The platform automatically creates the following databases:
- `ecommerce_auth` - Authentication service
- `ecommerce_location` - Location availability service
- `ecommerce_search` - Search service
- `ecommerce_wishlist` - Wishlist service
- `ecommerce_recommendation` - Recommendation service

### Environment Variables
- `REACT_APP_API_URL`: Backend API URL (default: http://localhost:8080)
- `POSTGRES_USER`: PostgreSQL username (default: postgres)
- `POSTGRES_PASSWORD`: PostgreSQL password (default: postgres)

## 🛠️ Development

### Building Services
```bash
# Build all services
mvn clean compile

# Build specific service
cd auth-service
mvn clean compile
```

### Running Tests
```bash
# Run all tests
mvn test

# Run specific service tests
cd auth-service
mvn test
```

## 📊 Monitoring & Health Checks

### Health Check Script
Use the provided health check script to verify all services:
```bash
# Windows
health-check.bat

# Linux/Mac
./health-check.sh
```

### Actuator Endpoints
Each service exposes health and metrics endpoints:
- Health: `http://localhost:{port}/actuator/health`
- Metrics: `http://localhost:{port}/actuator/metrics`
- Info: `http://localhost:{port}/actuator/info`

## 🐛 Troubleshooting

### Common Issues

1. **Port Conflicts**: Ensure no other services are using the required ports
2. **Database Connection**: Verify PostgreSQL is running and accessible
3. **Service Discovery**: Check Eureka Server is running before starting other services
4. **Docker Issues**: Ensure Docker Desktop is running and has sufficient resources

### Logs
- Check individual service logs in their respective directories
- Docker logs: `docker logs {container-name}`
- Application logs: Check `logs/` directories in each service

## 🚀 Deployment

### Production Considerations
- Use external databases instead of Docker containers
- Configure proper security settings
- Set up monitoring and alerting
- Use environment-specific configurations
- Implement proper logging and error handling

### Docker Deployment
```bash
# Build and run with Docker Compose
docker-compose -f docker-compose.yml up -d

# Scale services
docker-compose up -d --scale auth-service=3
```

## 📚 API Documentation

All services include Swagger/OpenAPI documentation:
- **API Gateway**: http://localhost:8080/{service-name}/swagger-ui/
- **Individual Services**: http://localhost:{port}/swagger-ui/

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🆘 Support

For support and questions:
- Check the troubleshooting section
- Review service logs
- Use the health check script
- Open an issue on GitHub
