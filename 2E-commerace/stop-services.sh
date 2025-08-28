#!/bin/bash

echo "🛑 Stopping E-commerce Microservices Architecture..."
echo "=================================================="

# Stop all Java services
if [ -f service-pids.txt ]; then
    echo "📱 Stopping Java services..."
    for pid in $(cat service-pids.txt); do
        if kill -0 $pid 2>/dev/null; then
            echo "   Stopping service with PID: $pid"
            kill $pid
        fi
    done
    rm service-pids.txt
    echo "✅ Java services stopped"
else
    echo "ℹ️ No service PIDs found, stopping Java processes manually..."
    pkill -f "spring-boot:run" || true
    pkill -f "gradlew bootRun" || true
fi

# Stop Docker containers
echo "🐳 Stopping Docker containers..."
docker-compose down

echo ""
echo "🎉 All services stopped successfully!"
echo "=================================================="
