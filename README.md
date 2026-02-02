# SaaS Ecosystem - Monorepo

Arquitectura de microservicios con **Spring Boot** y frontend en **Next.js**.

## 📦 Estructura del Proyecto

```
saas-ecosystem/
├── api-gateway/        # Gateway (Spring Boot)
├── main-service/       # Servicio principal (Spring Boot)
├── tenant-service/     # Servicio de tenants (Spring Boot)
├── front/              # Frontend (Next.js)
└── docker-compose.yml
```

## 🚀 Inicio Rápido

### Prerequisitos
- Docker & Docker Compose

### 1. Construir las imágenes

```bash
docker-compose build
```

### 2. Levantar los servicios

```bash
docker-compose up
```

O en modo detached (background):

```bash
docker-compose up -d
```

### 3. Acceder a los servicios

| Servicio       | URL                      |
|----------------|--------------------------|
| Frontend       | http://localhost:3000    |
| API Gateway    | http://localhost:8080    |
| Main Service   | http://localhost:8081    |
| Tenant Service | http://localhost:8082    |
| PostgreSQL     | localhost:5432           |

### 4. Ver logs

```bash
docker-compose logs -f
```

### 5. Detener servicios

```bash
docker-compose down
```

Para eliminar también los volúmenes (⚠️ borra datos de BD):

```bash
docker-compose down -v
```

## 🔧 Desarrollo

### Reconstruir un servicio específico

```bash
docker-compose build main-service
docker-compose up -d main-service
```

### Reiniciar todos los servicios

```bash
docker-compose restart
```
