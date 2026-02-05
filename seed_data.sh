#!/bin/bash

# Esperar a que MongoDB esté listo (simple sleep)
# En un entorno real se usaría wait-for-it o healthcheck
echo "Esperando 5s para asegurar conexión con Mongo..."
sleep 5

echo "Insertando datos de prueba en MongoDB (Microservice Three)..."

# Insertar datos usando mongosh dentro del contenedor
docker compose exec -T mongodb mongosh db_three --eval 'db.process_data.insertMany([
  { "_id": "seed1", "result": "Datos Iniciales 1" },
  { "_id": "seed2", "result": "Datos Iniciales 2" },
  { "_id": "seed3", "result": "Datos desde Script Bash" }
])'

echo "Datos insertados correctamente."
