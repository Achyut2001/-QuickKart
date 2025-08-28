#!/bin/bash

echo "🚀 Starting E-commerce Microservices Architecture..."
echo "=================================================="

# Check if Docker is running
if ! docker info > /dev/null 2>&1; then
    echo "❌ Docker is not running. Please start Docker first."
    exit 1
fi

# Start infrastructure services
echo "📦 Starting infrastructure services (PostgreSQL, Redis, Elasticsearch, Kafka)..."
docker-compose up -d postgres redis elasticsearch kibana zookeeper kafka kafka-ui

# Wait for PostgreSQL to be ready
echo "⏳ Waiting for PostgreSQL to be ready..."
until docker exec postgres pg_isready -U postgres > /dev/null 2>&1; do
    echo "   Waiting for PostgreSQL..."
    sleep 5
done
echo "✅ PostgreSQL is ready!"

# Wait for Elasticsearch to be ready
echo "⏳ Waiting for Elasticsearch to be ready..."
until curl -s http://localhost:9200 > /dev/null; do
    echo "   Waiting for Elasticsearch..."
    sleep 5
done
echo "✅ Elasticsearch is ready!"

# Wait for Kafka to be ready
echo "⏳ Waiting for Kafka to be ready..."
until docker exec kafka kafka-topics --bootstrap-server localhost:29092 --list > /dev/null 2>&1; do
    echo "   Waiting for Kafka..."
    sleep 5
done
echo "✅ Kafka is ready!"

# Create Kafka topics
echo "📝 Creating Kafka topics..."
docker exec kafka kafka-topics --bootstrap-server localhost:29092 --create --topic search-event --partitions 1 --replication-factor 1 --if-not-exists
docker exec kafka kafka-topics --bootstrap-server localhost:29092 --create --topic wishlist-changed --partitions 1 --replication-factor 1 --if-not-exists
echo "✅ Kafka topics created!"

# Start Eureka Server
echo "🔍 Starting Eureka Server..."
cd eureka-server
mvn clean install -DskipTests > /dev/null 2>&1
mvn spring-boot:run > /dev/null 2>&1 &
EUREKA_PID=$!
cd ..
echo "✅ Eureka Server started (PID: $EUREKA_PID)"

# Wait for Eureka to be ready
echo "⏳ Waiting for Eureka Server to be ready..."
until curl -s http://localhost:8761/eureka > /dev/null; do
    echo "   Waiting for Eureka Server..."
    sleep 5
done
echo "✅ Eureka Server is ready!"

# Start API Gateway
echo "🚪 Starting API Gateway..."
cd api-gateway
mvn clean install -DskipTests > /dev/null 2>&1
mvn spring-boot:run > /dev/null 2>&1 &
GATEWAY_PID=$!
cd ..
echo "✅ API Gateway started (PID: $GATEWAY_PID)"

# Wait for API Gateway to be ready
echo "⏳ Waiting for API Gateway to be ready..."
until curl -s http://localhost:8080/actuator/health > /dev/null; do
    echo "   Waiting for API Gateway..."
    sleep 5
done
echo "✅ API Gateway is ready!"

# Start Auth Service
echo "🔐 Starting Auth Service..."
cd auth-service
mvn clean install -DskipTests > /dev/null 2>&1
mvn spring-boot:run > /dev/null 2>&1 &
AUTH_PID=$!
cd ..
echo "✅ Auth Service started (PID: $AUTH_PID)"

# Start Wishlist Service
echo "❤️ Starting Wishlist Service..."
cd wishlist-service
mvn clean install -DskipTests > /dev/null 2>&1
mvn spring-boot:run > /dev/null 2>&1 &
WISHLIST_PID=$!
cd ..
echo "✅ Wishlist Service started (PID: $WISHLIST_PID)"

# Start Search Service
echo "🔍 Starting Search Service..."
cd search-service
mvn clean install -DskipTests > /dev/null 2>&1
mvn spring-boot:run > /dev/null 2>&1 &
SEARCH_PID=$!
cd ..
echo "✅ Search Service started (PID: $SEARCH_PID)"

# Start Location Availability Service
echo "📍 Starting Location Availability Service..."
cd LocationAvailabilityService/LocationAvailabilityService
./gradlew clean build -x test > /dev/null 2>&1
./gradlew bootRun > /dev/null 2>&1 &
LOCATION_PID=$!
cd ../../..
echo "✅ Location Availability Service started (PID: $LOCATION_PID)"

# Start Recommendation Service
echo "💡 Starting Recommendation Service..."
cd recommendation-service
mvn clean install -DskipTests > /dev/null 2>&1
mvn spring-boot:run > /dev/null 2>&1 &
RECOMMENDATION_PID=$!
cd ..
echo "✅ Recommendation Service started (PID: $RECOMMENDATION_PID)"

# Wait for all services to be ready
echo "⏳ Waiting for all services to be ready..."
sleep 30

echo ""
echo "🎉 All services are now running!"
echo "=================================================="
echo ""
echo "📱 Service URLs:"
echo "   Eureka Server: http://localhost:8761"
echo "   API Gateway: http://localhost:8080"
echo "   Auth Service: http://localhost:8081"
echo "   Wishlist Service: http://localhost:8082"
echo "   Search Service: http://localhost:8083"
echo "   Location Service: http://localhost:8084"
echo "   Recommendation Service: http://localhost:8085"
echo ""
echo "🔧 Infrastructure:"
echo "   PostgreSQL: localhost:5432"
echo "   Redis: localhost:6379"
echo "   Elasticsearch: http://localhost:9200"
echo "   Kibana: http://localhost:5601"
echo "   Kafka: localhost:9092"
echo "   Kafka UI: http://localhost:8080"
echo ""
echo "📚 API Documentation:"
echo "   API Gateway: http://localhost:8080/actuator/gateway"
echo "   Auth Service: http://localhost:8081/swagger-ui/"
echo "   Wishlist Service: http://localhost:8082/swagger-ui/"
echo "   Search Service: http://localhost:8083/swagger-ui/"
echo "   Location Service: http://localhost:8084/swagger-ui/"
echo "   Recommendation Service: http://localhost:8085/swagger-ui/"
echo ""
echo "🛑 To stop all services, run: ./stop-services.sh"
echo ""
echo "🎨 Frontend Application:"
echo "   • React App: http://localhost:3000"
echo "   • To start frontend: cd frontend && ./start-frontend.sh"
echo ""

# Save PIDs to file for easy stopping
echo "$EUREKA_PID $GATEWAY_PID $AUTH_PID $WISHLIST_PID $SEARCH_PID $LOCATION_PID $RECOMMENDATION_PID" > service-pids.txt

echo "Service PIDs saved to service-pids.txt"
echo "Press Ctrl+C to stop all services"
echo ""

# Wait for user interrupt
trap 'echo ""; echo "🛑 Stopping all services..."; ./stop-services.sh; exit' INT
wait
