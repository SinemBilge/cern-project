# Todo List Application

A full-stack todo application built with Angular frontend and Spring Boot backend, containerized with Docker.

## 🚀 Quick Start

### Prerequisites
- Docker and Docker Compose installed on your system

### Run the Application
```bash
# Start all services
docker-compose up -d

# Or with build
docker-compose up --build -d

# Using the convenience script
./start.sh
```

### Stop the Application
```bash
docker-compose down
```

## 📊 Services

| Service | URL | Description |
|---------|-----|-------------|
| **Frontend** | http://localhost:3000 | Angular application with Nginx |
| **Backend** | http://localhost:8099 | Spring Boot REST API |
| **API Endpoints** | http://localhost:8099/api/todos | Todo CRUD operations |
| **Health Check** | http://localhost:8099/api/actuator/health | Application health status |
| **H2 Console** | http://localhost:8099/api/h2-console | Database console |

## 🛠 Technology Stack

### Frontend
- **Angular 12** - Modern web framework
- **Nginx** - Web server for serving static files
- **Docker** - Containerization

### Backend
- **Spring Boot 2.3** - Java web framework
- **Spring Data JPA** - Data persistence
- **H2 Database** - In-memory database
- **Spring Boot Actuator** - Application monitoring
- **Docker** - Containerization

## 📁 Project Structure

```
todo-list/
├── docker-compose.yml              # Docker orchestration
├── start.sh                       # Convenience startup script
├── todo-list-frontend/            # Angular application
│   ├── Dockerfile                 # Frontend container
│   ├── nginx.conf                 # Nginx configuration
│   └── src/                       # Angular source code
└── todo-list-backend/             # Spring Boot application
    ├── Dockerfile                 # Backend container
    ├── build.gradle               # Gradle build configuration
    └── src/                       # Java source code
```

## 🔧 Development

### Local Development
For local development without Docker:

#### Backend
```bash
cd todo-list-backend
./gradlew bootRun
```
Access at: http://localhost:8099

#### Frontend
```bash
cd todo-list-frontend
npm install
ng serve
```
Access at: http://localhost:4200

### API Testing
```bash
# Get all todos
curl http://localhost:8099/api/todos

# Health check
curl http://localhost:8099/api/actuator/health
```

## 🔍 Features

- ✅ Full CRUD operations for todos
- ✅ RESTful API design
- ✅ Containerized deployment
- ✅ Health monitoring
- ✅ In-memory database with sample data
- ✅ CORS configuration
- ✅ Production-ready builds

## 🐳 Docker Configuration

The application uses multi-stage Docker builds for optimized production images:

- **Frontend**: Node.js build stage + Nginx runtime
- **Backend**: OpenJDK build stage + JRE runtime
- **Networking**: Internal Docker network for service communication
- **Data**: H2 in-memory database (no external dependencies)
