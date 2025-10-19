# ---------- BUILD -----------
FROM eclipse-temurin:17-jdk-alpine AS build
WORKDIR /workspace/app

# copy maven files to later resolve dependency 
# multiple copy commands to improve layer caching 
COPY mvnw .
COPY .mvn .mvn
COPY pom.xml .

# usually no need, but jsut to be safe 
RUN chmod +x ./mvnw

# resolve dependencies
RUN ./mvnw dependency:go-offline -B

# now copy source and build
COPY src src
RUN ./mvnw package -DskipTests

# Extract the JAR layers
RUN mkdir -p target/dependency && (cd target/dependency; jar -xf ../*.jar)

# ---------- FINAL IMAGE -----------
FROM eclipse-temurin:17-jre-alpine
VOLUME /tmp
VOLUME /logs
ARG DEPENDENCY=/workspace/app/target/dependency

# copy the dependency layer
COPY --from=build ${DEPENDENCY}/BOOT-INF/lib /app/lib
COPY --from=build ${DEPENDENCY}/META-INF /app/META-INF
COPY --from=build ${DEPENDENCY}/BOOT-INF/classes /app

# run as non-root
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

# Add service port
# this is just a declaration, the port is not auto-exposed when container run 
# still need to `docker run -p 3001:3001 service-grace`
EXPOSE 8080

# Simple health check
HEALTHCHECK --interval=30s --timeout=5s CMD wget -q --spider http://localhost:8080/actuator/health || exit 1

ENTRYPOINT ["java", "-cp", "app:app/lib/*", "com.grace.GraceApplication"]
