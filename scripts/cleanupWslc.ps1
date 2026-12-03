$VERSION = "2.0.0-SNAPSHOT"

wslc ps -aq | ForEach-Object { wslc stop $_ }
wslc ps -aq | ForEach-Object { wslc rm $_ }

wslc rmi jibijose/httpbin:latest

wslc rmi jibijose/httpbin:jdk17-latest

wslc rmi "jibijose/httpbin:jdk17-$VERSION"

.\mvnw.cmd clean
.\gradlew.bat clean
