.\mvnw.cmd clean package spotbugs:check fmt:check checkstyle:check pmd:check site
wslc ps -a -q | ForEach-Object { wslc stop $_ }
wslc ps -a -q | ForEach-Object { wslc rm $_ }
#wslc images -a -q | ForEach-Object { wslc rmi $_ }
wslc rmi jibijose/httpbin:jdk17-latest

#wslc build --build-arg MVN_VERSION=3.9.16 -t jibijose/httpbin:jdk17-latest -f docker/jdk17/Dockerfile .
#wslc build --build-arg MVN_VERSION=3.9.16 -t jibijose/httpbin:jdk21-latest -f docker/jdk21/Dockerfile .
#wslc build --build-arg MVN_VERSION=3.9.16 -t jibijose/httpbin:jdk25-latest -f docker/jdk25/Dockerfile .

wslc build --build-arg MVN_VERSION=3.9.16 -t jibijose/httpbin:jdk17-latest -f docker/jdk17/Dockerfile .
wslc tag jibijose/httpbin:jdk17-latest jibijose/httpbin:latest