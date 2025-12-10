# Sample python microservice api for Student enrollemnt

## Spring Boot conversion

A scaffolded Spring Boot project was added at `springboot/`.

Build and run (Windows PowerShell):

```powershell
mvn -q -DskipTests package
java -jar target/democlient-0.0.1-SNAPSHOT.jar
```

The Spring Boot app runs on port `8080` by default and exposes the same endpoints as the Python service:
- `GET /client/user/{userId}`
- `GET /client/users`
- `GET /health`

