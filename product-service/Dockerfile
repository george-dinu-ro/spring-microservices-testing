FROM maven:3.10.2-eclipse-temurin-27 as build
WORKDIR /app
COPY pom.xml .
COPY product-service/pom.xml product-service/
COPY coupon-service/pom.xml coupon-service/
RUN mvn -pl product-service dependency:go-offline -q
COPY product-service/src product-service/src
RUN mvn -pl product-service package -DskipTests -q

FROM eclipse-temurin:27-jre
WORKDIR /app
COPY --from=build /app/product-service/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]