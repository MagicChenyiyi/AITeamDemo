# English2CN Translator

Demo project: translate English text into Chinese.

Quick start:
1. Install JDK 11+ and Maven.
2. Initialize the Git repository if needed:
```powershell
cd d:\Projects\Learning\AISSD\english2cn-translator
git init
git add .
git commit -m "chore: initialize english2cn-translator project repository"
```
3. From project root run the Spring Boot application:
```bash
mvn spring-boot:run
```

Docker (build and run):

```bash
# build image
docker build -t english2cn-translator:0.0.1 .

# run container (exposes 8080)
docker run -p 8080:8080 --rm --name english2cn english2cn-translator:0.0.1

# health: http://localhost:8080/actuator/health
```

Kubernetes (quick example): create a Deployment from the image above and a Service of type `ClusterIP` or `LoadBalancer`. Use the `/actuator/health` endpoint for readiness/liveness probes.

Project layout and docs are under `docs/`.
