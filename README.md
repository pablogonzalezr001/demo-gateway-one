# Sistema de Microservicios Demo

Este proyecto demuestra una arquitectura de microservicios utilizando Spring Boot 3, Java 23 (Preview Features), y Spring Cloud Gateway.

## Tecnologías
- **Java 23** (con `--enable-preview`)
- **Spring Boot 3.3.4**
- **Spring Cloud Gateway**
- **MongoDB**
- **Docker & Docker Compose**
- **Arquitectura Hexagonal** (Microservice Three)
- **Structured Concurrency** (Microservice One)

## Estructura del Proyecto

- **api-gateway** (8080): Punto de entrada.
- **microservice-one** (8081): Orquestador, usa `StructuredTaskScope`.
- **microservice-two** (8082): Servicio simple.
- **microservice-three** (8083): Arquitectura Hexagonal, persistencia en Mongo.
- **microservice-four** (8084): Servicio de datos externo para Three.

---

## 🚀 Opción 1: Ejecución con Docker Compose (Recomendada)

Esta opción levanta todo el ecosistema (Database + 5 Microservicios) automáticamente.

### Prerrequisitos
- Docker y Docker Compose instalados.

### Pasos
0. **Revisar jars**:
./gradlew clean build
docker build -t app .

   
1. **Construir y levantar**:
   ```bash
   docker compose up --build -d
   docker ps
   ```

2. **Poblar datos de prueba** (Opcional):
   Ejecuta el script para insertar datos en MongoDB:
   ```bash
   chmod +x seed_data.sh
   ./seed_data.sh
   ```

3. **Verificar endpoints**:
   - **Composite (One + Two)**:
     `curl http://localhost:8080/api/one/composite`
   - **Proceso (Three + Mongo + Four)**:
     `curl http://localhost:8080/api/three/process`

4. **Detener y limpiar**:
   ```bash
   # -v elimina los volúmenes (borra la BD mongo-data)
   docker compose down -v
   ```

---

## 🛠️ Opción 2: Ejecución Local (Manual)

Si deseas correr cada servicio individualmente para desarrollo o debugging.

### Prerrequisitos
- Java 23 instalado.
- Docker (para MongoDB).

### Pasos

1. **Levantar MongoDB**:
   ```bash
   docker run -d -p 27017:27017 --name local-mongo mongo:latest
   ```

2. **Ejecutar Servicios (en terminales separadas)**:

   Ordren recomendado:
   
   - **Microservice Four**:
     ```bash
     cd microservice-four
     ./gradlew bootRun
     ```
   
   - **Microservice Three**:
     ```bash
     cd microservice-three
     ./gradlew bootRun
     ```
   
   - **Microservice Two**:
     ```bash
     cd microservice-two
     ./gradlew bootRun
     ```
   
   - **Microservice One**:
     ```bash
     cd microservice-one
     ./gradlew bootRun
     ```
   
   - **API Gateway**:
     ```bash
     cd api-gateway
     ./gradlew bootRun
     ```

3. **Probar**:
   Mismos endpoints `curl` que en la opción Docker, apuntando a `localhost:8080`.

---
