# Etapa 1: Compilación
FROM eclipse-temurin:21-jdk AS builder
WORKDIR /app

# Copiar el código fuente
COPY src/ src/

# Compilar todos los archivos .java
RUN javac -d out -encoding UTF-8 $(find src -name "*.java")

# Etapa 2: Ejecución
FROM eclipse-temurin:21-jre
WORKDIR /app


# Copiar las clases compiladas desde la etapa builder
COPY --from=builder /app/out /app/out
COPY logo.png /app/logo.png

# Configurar el punto de entrada
# Por defecto se lanza en modo consola (--cli) para evitar errores de X11 en Docker
# Si se desea lanzar la GUI, se requiere configuración de XServer en el host y mapeo de variables
ENTRYPOINT ["java", "-cp", "out", "com.gardentwelve.app.Main"]
CMD ["--cli"]
