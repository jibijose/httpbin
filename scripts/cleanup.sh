#!/bin/bash

VERSION=2.0.0-SNAPSHOT

docker stop $(docker ps -aq)
docker rm $(docker ps -aq)

docker rmi jibijose/httpbin:latest

docker rmi jibijose/httpbin:jdk17-latest

docker rmi jibijose/httpbin:jdk17-${VERSION}

./mvnw clean
./gradlew clean