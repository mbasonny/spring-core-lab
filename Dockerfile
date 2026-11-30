# syntax=docker/dockerfile:1
# ---- build stage: Maven + JDK 11 ----
FROM maven:3.9-eclipse-temurin-11 AS build
WORKDIR /workspace
ENV MAVEN_OPTS="-Xmx512m"
COPY pom.xml .
COPY lab-core/pom.xml lab-core/
COPY lab-coupling/pom.xml lab-coupling/
COPY lab-ioc/pom.xml lab-ioc/
COPY lab-injection/pom.xml lab-injection/
COPY lab-web/pom.xml lab-web/
COPY lab-core/src lab-core/src
COPY lab-coupling/src lab-coupling/src
COPY lab-ioc/src lab-ioc/src
COPY lab-injection/src lab-injection/src
COPY lab-web/src lab-web/src
RUN mvn -B -q package -DskipTests

# ---- runtime stage: JRE 11 only ----
FROM eclipse-temurin:11-jre
RUN groupadd --system lab && useradd --system --gid lab lab
WORKDIR /app
COPY --from=build /workspace/lab-web/target/spring-core-lab.jar app.jar
USER lab
ENV SERVER_PORT=8115 \
    JAVA_TOOL_OPTIONS="-Xmx384m -XX:+UseSerialGC"
EXPOSE 8115
HEALTHCHECK --interval=15s --timeout=3s --start-period=40s --retries=5 \
  CMD wget -qO- "http://localhost:${SERVER_PORT}/actuator/health" > /dev/null || exit 1
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
