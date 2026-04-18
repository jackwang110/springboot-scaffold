FROM eclipse-temurin:17-jre-alpine

LABEL maintainer="support@yourcompany.com"
LABEL description="SpringBoot Multi-Module Project"

WORKDIR /app

COPY project-api/target/project-api-*.jar app.jar

ENV JAVA_OPTS="-Xms512m -Xmx1024m -XX:+UseG1GC"
ENV SPRING_PROFILES_ACTIVE=prod

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar --spring.profiles.active=$SPRING_PROFILES_ACTIVE"]
