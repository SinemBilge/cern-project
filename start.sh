#!/bin/bash

echo "🚀 Starting Todo List Application..."

docker-compose up --build

echo "✅ Todo List Application started!"
echo "📱 Frontend: http://localhost:3000"
echo "🔧 Backend API: http://localhost:8099/api"
echo "💾 H2 Console: http://localhost:8099/api/h2-console"
