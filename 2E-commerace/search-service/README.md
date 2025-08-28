# Search Service with Elasticsearch

This service provides advanced product search capabilities using Elasticsearch for the E-commerce microservices architecture.

## Features

- **Advanced Text Search**: Full-text search across product names and descriptions with relevance scoring
- **Filtering**: Filter by category, brand, and price range
- **Sorting**: Sort by relevance, price, or name
- **Real-time Search**: Fast search results using Elasticsearch's inverted index
- **Kafka Integration**: Publishes search events for recommendation service
- **Feign Client**: Communicates with Location Availability Service

## Prerequisites

- Java 21
- Maven 3.8+
- Elasticsearch 8.x
- Kafka (for event publishing)

## Setup

### 1. Install and Start Elasticsearch

```bash
# Download Elasticsearch 8.x
# Start Elasticsearch
./bin/elasticsearch

# Verify it's running
curl http://localhost:9200
```

### 2. Configure Elasticsearch

The service will automatically create the `products` index with proper mappings when it starts.

### 3. Update Configuration

Update `application.yml` if your Elasticsearch is running on a different host or port:

```yaml
spring:
  elasticsearch:
    uris: http://localhost:9200
    connection-timeout: 30s
    socket-timeout: 30s
```

## Running the Service

```bash
# Build the project
mvn clean install

# Run the service
mvn spring-boot:run
```

The service will start on port 8083 and automatically populate Elasticsearch with sample product data.

## API Endpoints

### Search Products
```http
POST /api/search/products
Content-Type: application/json

{
  "query": "iPhone",
  "category": "Electronics",
  "brand": "Apple",
  "minPrice": 500,
  "maxPrice": 1500,
  "sortBy": "price",
  "sortOrder": "asc"
}
```

### Search by Category
```http
GET /api/search/products/category/Electronics
```

### Search by Brand
```http
GET /api/search/products/brand/Apple
```

### Get Product by ID
```http
GET /api/search/products/1
```

## Sample Data

The service automatically creates sample products including:
- Electronics (iPhone, Samsung, MacBook, etc.)
- Footwear (Nike, Adidas)
- Clothing (Levi's, Uniqlo)

## Elasticsearch Features Used

- **Text Analysis**: Standard analyzer for text fields
- **Field Boosting**: Name field has higher relevance than description
- **Keyword Fields**: Category and brand for exact matching
- **Range Queries**: Price filtering
- **Multi-match Queries**: Search across multiple fields
- **Sorting**: By relevance score, price, or name

## Monitoring

- Health check: `http://localhost:8083/actuator/health`
- OpenAPI docs: `http://localhost:8083/swagger-ui/`

## Integration

- **Kafka**: Publishes search events to `search-event` topic
- **Feign Client**: Communicates with Location Availability Service
- **JWT**: Can be integrated with Auth Service for secure endpoints

## Performance

- Search results are limited to 100 products per query
- Uses Elasticsearch's native query DSL for optimal performance
- Supports pagination and sorting for large result sets
