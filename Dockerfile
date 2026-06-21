# Stage 1: Build file JAR
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY . .
# Chạy lệnh build (dành cho Maven). Nếu bạn dùng Gradle, thay bằng ./gradlew build -x test
RUN ./mvnw clean package -DskipTests

# Stage 2: Chạy ứng dụng
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
# Copy file jar đã build từ bước 1 sang
COPY --from=build /app/target/*.jar app.jar
# Chạy app
ENTRYPOINT ["java", "-jar", "app.jar"]