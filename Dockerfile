FROM maven:3.9-eclipse-temurin-21 AS tools

FROM debian:bookworm-slim

COPY --from=tools /opt/java/openjdk /opt/java/openjdk
COPY --from=tools /usr/share/maven /usr/share/maven

ENV JAVA_HOME=/opt/java/openjdk
ENV PATH="/opt/java/openjdk/bin:/usr/share/maven/bin:${PATH}"

RUN apt-get update && apt-get install -y \
    chromium \
    chromium-driver \
    xvfb \
    xauth \
    ca-certificates \
    fonts-liberation \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn -B clean package -DskipTests

RUN useradd -m tester && chown -R tester:tester /app

USER tester

CMD ["mvn", "-B", \
    "-Dwebdriver.chrome.driver=/usr/bin/chromedriver", \
    "-Dselenide.headless=true", \
    "-Dselenide.browserBinary=/usr/bin/chromium", \
    "-Dchromeoptions.args=--no-sandbox,--disable-dev-shm-usage", \
    "-Dtest=testsuite_129849/**/*Test", \
    "test"]