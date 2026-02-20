# Usamos una imagen ligera con Java 21
FROM eclipse-temurin:21-jdk-alpine

# Crear directorio de trabajo
WORKDIR /app

# Copiar el jar generado por Gradle
COPY infrastructure/build/libs/infrastructure-0.0.1-SNAPSHOT.jar app.jar

# Exponer el puerto (Cloud Run usa 8080)
EXPOSE 8080

# Ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]
