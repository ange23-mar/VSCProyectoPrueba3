# ---- build ----
FROM eclipse-temurin:17-jdk AS build
WORKDIR /app
COPY . .
RUN chmod +x gradlew && ./gradlew clean bootJar -x test --no-daemon
# Si el jar no trae el driver de H2 o MySQL, el build se detiene aquí
RUN ls -la build/libs && jar tf build/libs/*SNAPSHOT.jar | grep -i -E "h2-|mysql-connector"

# ---- run ----
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/build/libs/*SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
