FROM eclipse-temurin:17-jdk                        
WORKDIR /app 
COPY target/com.myntra-0.0.1-SNAPSHOT.jar newapp.jar 
EXPOSE 8080 
ENTRYPOINT ["java","-jar","newapp.jar"]