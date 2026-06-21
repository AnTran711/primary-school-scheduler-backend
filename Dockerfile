# Stage 1: Build file JAR
FROM eclipse-temurin:21-jdk-alpine AS build
WORKDIR /app
COPY . .

# Thêm dòng này để cấp quyền thực thi cho Maven Wrapper
RUN chmod +x mvnw

# Chạy lệnh build
RUN ./mvnw clean package -DskipTests

# Stage 2: Chạy ứng dụng
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]