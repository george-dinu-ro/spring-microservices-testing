FROM maven:3.10.2-eclipse-temurin-27 as build
WORKDIR /app
COPY pom.xml .
COPY coupon-service/pom.xml coupon-service/
COPY product-service/pom.xml product-service/
RUN mvn -pl coupon-service dependency:go-offline -q
COPY coupon-service/src coupon-service/src
RUN mvn -pl coupon-service package -DskipTests -q

FROM eclipse-temurin:27-jre
WORKDIR /app
COPY --from=build /app/coupon-service/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]