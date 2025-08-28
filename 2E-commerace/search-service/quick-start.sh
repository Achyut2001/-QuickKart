#!/bin/bash

echo "🚀 Starting Search Service Development Environment..."

# Check if Docker is running
if ! docker info > /dev/null 2>&1; then
    echo "❌ Docker is not running. Please start Docker first."
    exit 1
fi

# Start Elasticsearch and Kafka
echo "📦 Starting Elasticsearch, Kafka, and supporting services..."
docker-compose up -d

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

echo "✅ Kafka topics created!"

# Build and run the Search Service
echo "🔨 Building Search Service..."
mvn clean install -DskipTests

echo "🚀 Starting Search Service..."
mvn spring-boot:run

echo "🎉 Search Service is running!"
echo ""
echo "📱 Service URLs:"
echo "   Search Service: http://localhost:8083"
echo "   Elasticsearch: http://localhost:9200"
echo "   Kibana: http://localhost:5601"
echo "   Kafka UI: http://localhost:8080"
echo ""
echo "📚 API Documentation: http://localhost:8083/swagger-ui/"
echo ""
echo "🛑 To stop all services, run: docker-compose down"
