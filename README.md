# Ecologistics - Evaluación práctica

Proyecto mínimo que cumple los requisitos: leer `envios.csv`, convertir a JSON y exponer API REST.

Requisitos implementados:
- Lectura de `envios.csv` (proyecto root). Si no existe, se carga desde classpath.
- Endpoints:
  - GET /envios
  - GET /envios/{id}
  - POST /envios
- OpenAPI en `openapi.yaml` y Swagger UI disponible en `/swagger-ui.html` (springdoc).
- Postman collection: `postman_collection.json`.
- Dockerfile incluido para ejecutar el jar con JDK 21.

Stack:
- Java 21 (target)
- Spring Boot 3.2.x
- Maven

Instalación y ejecución local (Windows PowerShell):
```powershell
# Ensure JDK 21 is installed and JAVA_HOME points to it (or use system JDK 21)
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'  # adjust to your path
$env:PATH = $env:JAVA_HOME + '\bin;' + $env:PATH

cd "c:\CAMILA\UDLA\INTEGRACIÓN DE SISTEMAS\ecologistics-integration"
mvn -U clean package
java -jar target/ecologistics-integration-1.0.0.jar
```

Probar endpoints (curl examples):
```powershell
curl http://localhost:8080/envios
curl http://localhost:8080/envios/001
curl -X POST http://localhost:8080/envios -H "Content-Type: application/json" -d '{"id":"004","cliente":"Ana","direccion":"Calle 1","estado":"Pendiente"}'
```

Swagger UI (after start): http://localhost:8080/swagger-ui.html

Docker (build & run):
```powershell
mvn -U clean package -DskipTests
docker build -t ecologistics:latest .
docker run -p 8080:8080 ecologistics:latest
```

Notas:
- El servicio carga `envios.csv` y escribe logs de inicio en consola (información sobre registros cargados y transformaciones).
- Si eliges un stack distinto, revisa las reglas del enunciado y declaralo en este README.
