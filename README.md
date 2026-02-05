# Demo Microservicios: Gateway + Service One

Este proyecto demuestra una arquitectura de microservicios simple utilizando Spring Boot 3 y Java 23.

## Estructura
- `api-gateway`: Spring Cloud Gateway (Puerto 8080)
- `microservice-one`: Servicio REST (Puerto 8081)

## Requisitos
- Java 23
- Gradle (o usar el wrapper incluido)

## Ejecución

### 1. Iniciar Microservice One
```bash
cd microservice-one
./gradlew bootRun
```

### 2. Iniciar API Gateway
```bash
cd api-gateway
./gradlew bootRun
```

### 3. Probar
Abrir navegador o terminal:
```bash
curl http://localhost:8080/api/one/hello
```
Debería responder: `{"message":"Hola desde Microservicio One corriendo en Java 23!"}`
