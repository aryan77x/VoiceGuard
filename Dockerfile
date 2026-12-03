# Java 22 base image
FROM eclipse-temurin:22-jdk

# Working directory
WORKDIR /app

# Install Maven
RUN apt-get update \
    && apt-get install -y --no-install-recommends maven \
    && rm -rf /var/lib/apt/lists/*

# Copy Maven configuration and source files
COPY pom.xml .
COPY src ./src
COPY data ./data

# Create report directory
RUN mkdir -p output

# Compile, run tests and package the application
RUN mvn -B clean verify

# Run VoiceGuard
CMD ["mvn", "-B", "exec:java"]