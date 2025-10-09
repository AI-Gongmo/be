# --- Build stage ---
FROM eclipse-temurin:17-jdk AS build
WORKDIR /workspace

# 캐시 최적화: Gradle 캐시 폴더 미리 준비
COPY gradlew .
COPY gradle ./gradle
RUN chmod +x gradlew

# 소스 복사
COPY build.gradle settings.gradle ./
COPY src ./src

# 테스트 & 빌드 (테스트 생략하고 싶으면 test -x)
RUN ./gradlew --no-daemon clean build -x test

# --- Run stage ---
FROM eclipse-temurin:17-jre
WORKDIR /app

# 빌드 산출물 복사 (jar 경로는 프로젝트에 맞게)
COPY --from=build /workspace/build/libs/*-SNAPSHOT.jar /app/app.jar

# 외부에서 바인드 마운트로 주입할 설정 폴더
# /app/config 에 prod properties 들어올 예정
VOLUME ["/app/config", "/app/logs"]

EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
