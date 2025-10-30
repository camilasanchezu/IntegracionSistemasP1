# Ecologistics - Evaluación práctica

Proyecto mínimo que cumple los requisitos: leer `envios.csv`, convertir a JSON y exponer API REST.

Requisitos implementados (resumen):
- Lectura de `envios.csv` (proyecto root). Si no existe, se carga desde classpath.
- Endpoints REST:
  - GET /envios
  - GET /envios/{id}
  - POST /envios
- OpenAPI en `openapi.yaml` y Swagger UI disponible en `/swagger-ui.html` (springdoc).
- Postman collection: `postman_collection.json` (ajustada para uso local: 127.0.0.1:8081).
- Newman run results: `newman-results.json` (resultado de la colección ejecutada localmente).
- Dockerfile incluido para ejecutar el jar con JDK 21.

Stack:
- Java 21 (target)
- Spring Boot 3.2.x
- Maven

Archivos importantes en el repositorio:
- `envios.csv` — archivo de entrada con 3 registros de ejemplo.
- `openapi.yaml` — contrato OpenAPI del API.
- `postman_collection.json` — colección Postman (usa 127.0.0.1:8081 para Newman).
- `newman-results.json` — resultados del run de Newman (local).
- `Dockerfile` — para ejecutar el jar en JDK 21.
- `app-8081.log` — log de la ejecución local (cuando se ejecutó en background).
- `reflexion.pdf` — placeholder de la reflexión (reemplazar por tu documento final).

Cambios recientes y notas finales (importante)
- Puerto por defecto cambiado a 8081: el archivo `src/main/resources/application.properties` configura `server.port=8081`. Esto evita conflictos si el puerto 8080 está ocupado.
- Postman / Newman: la colección fue adaptada para usar `127.0.0.1:8081` (esto evita problemas de resolución con `localhost` en algunos entornos). Se incluyó un archivo `newman-results.json` con la salida de la ejecución local.
- Se añadió `jakarta.annotation-api` en el `pom.xml` para usar `jakarta.annotation.PostConstruct`.
- Se actualizó el test a JUnit 5 para que `mvn test` funcione con Spring Boot moderno.

Instalación y ejecución local (Windows PowerShell)
```powershell
# 1) Asegura JDK 21 instalado y JAVA_HOME apuntando a él (o usa tu JDK de sistema)
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'  # ajustar según tu equipo
$env:PATH = $env:JAVA_HOME + '\bin;' + $env:PATH

cd "c:\CAMILA\UDLA\INTEGRACIÓN DE SISTEMAS\ecologistics-integration"

# 2) Compilar y crear el jar
mvn -U clean package

# 3) Ejecutar el jar (el servicio escuchará en el puerto 8081)
java -jar target\ecologistics-integration-1.0.0.jar

# (opcional) Ejecutar en background y guardar logs
Start-Job -ScriptBlock { Set-Location 'C:\CAMILA\UDLA\INTEGRACIÓN DE SISTEMAS\ecologistics-integration'; & java -jar 'target\ecologistics-integration-1.0.0.jar' > 'app-8081.log' 2>&1 }
```

Probar endpoints (PowerShell / curl)
```powershell
curl http://127.0.0.1:8081/envios
curl http://127.0.0.1:8081/envios/001
curl -X POST http://127.0.0.1:8081/envios -H "Content-Type: application/json" -d '{"id":"004","cliente":"Ana","direccion":"Calle 1","estado":"Pendiente"}'
```

Swagger UI (after start): http://127.0.0.1:8081/swagger-ui.html

Ejecutar la colección Postman con Newman (requiere Node/npm):
```powershell
# instala y ejecuta newman via npx; exporta resultados a newman-results.json
npx --yes newman@5.3.2 run postman_collection.json --reporters cli,json --reporter-json-export newman-results.json
```

Docker (build & run) — ajustado al puerto 8081:
```powershell
mvn -U clean package -DskipTests
docker build -t ecologistics:latest .
# publica el puerto 8081 del contenedor al host
docker run -p 8081:8081 ecologistics:latest
```

Notas finales
- Logs: durante la ejecución en background los logs se guardaron en `app-8081.log` y muestran mensajes como:
  - `[INFO] Archivo cargado con 3 registros.`
  - `[INFO] Datos transformados a formato JSON.`
- Si prefieres usar `localhost` en la colección Postman, puedes revertir `postman_collection.json` a `localhost:8081`, pero Newman en este entorno funcionó mejor con `127.0.0.1`.
- El archivo `reflexion.pdf` es un placeholder; reemplázalo por tu documento de reflexión final.

Contacto / repositorio
- Repo: https://github.com/camilasanchezu/IntegracionSistemasP1

Si quieres, actualizo la README para añadir más detalles (por ejemplo, un script PowerShell `run-newman.ps1`, una GitHub Action que ejecute Maven + Newman, o incluir capturas de los resultados). Dime qué prefieres y lo agrego.
