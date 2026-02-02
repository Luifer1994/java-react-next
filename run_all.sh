#!/bin/bash
echo "🚀 Starting SaaS Ecosystem via Docker Compose..."

# Stop any existing containers to avoid conflicts
echo "🛑 Cleaning up old containers..."
docker-compose down --remove-orphans

echo "🔨 Building and Starting Containers..."
# Build images and start in background
docker-compose up --build -d

echo "✅ Ecosystem started! Tailing logs..."
docker-compose logs -f
