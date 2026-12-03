
# Use a lightweight Java 22 runtime
FROM eclipse-temurin:22-jdk

# Set the working directory
WORKDIR /app

# Copy Maven project files
COPY pom.xml .

# Copy application source code and data
COPY src ./src
COPY data ./data

# Install Maven and build the application
RUN apt-get update && apt-get install -y maven \
    && mvn clean package -DskipTests \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

# Run VoiceGuard
CMD ["mvn", "exec:java"]

