FROM maven:4.0.0-rc-5-eclipse-temurin-25-alpine AS build
LABEL authors="haroldomorais"
WORKDIR /workspace/app
# Referência: `comandos-docker.txt`

# Copia o pom primeiro para aproveitar cache de dependências
COPY pom.xml .
RUN mvn -B -DskipTests dependency:go-offline

# Copia o código e empacota a aplicação
COPY src ./src
RUN mvn -B -DskipTests package

FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
COPY --from=build /workspace/app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]