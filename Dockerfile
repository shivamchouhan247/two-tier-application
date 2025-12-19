#Multistage docker build
#--------------------------Build Stage--------
#first load the dependency and build jar 

FROM maven:3.9.9-amazoncorretto-17 AS build

WORKDIR /app

COPY message/pom.xml ./message/pom.xml
RUN  mvn -f message/pom.xml dependency:go-offline

COPY message ./message
RUN mvn -f message/pom.xml clean package -DskipTests

#Stage 2-> Now just run the jar using lite jdk
#---------------------Runtime Stage-----------
FROM gcr.io/distroless/java17-debian12
WORKDIR /app

COPY --from=build /app/message/target/message-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

CMD ["app.jar"]

