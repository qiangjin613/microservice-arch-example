FROM openjdk:17-alpine

MAINTAINER qiangjin

ENV SPRING_OUTPUT_ANSI_ENABLED=ALWAYS \
    JAVA_OPTS="" \
    PORT=7744 \
    CONFIG_PORT=8888 \
    AUTH_PORT=8301 \
    PROFILES="default"

ADD /target/*.jar /bug-stack.jar

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /bug-stack.jar --spring.profiles.active=$PROFILES"]

EXPOSE $PORT
