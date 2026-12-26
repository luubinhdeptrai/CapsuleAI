# syntax=docker/dockerfile:1

# CapsuleAI backend runtime image.
#
# This is a single-stage "package the verified JAR" Dockerfile: Docker never compiles Java. CI first runs
# `mvnw clean verify` (all unit, architecture and integration tests), then builds this image from the
# executable JAR that exact run produced. Locally, run `mvnw clean verify` (or `package`) first.
#
# Build context: the backend directory. backend/.dockerignore lets only target/capsuleai-backend-*.jar in.
#   docker build --file backend/Dockerfile --tag capsuleai-backend:local backend
#
# Runtime configuration (database, JWT signing secret, mail, photo storage, CORS) is NOT baked in: supply it
# with environment variables when the container starts (see ops/teammate/compose.yaml).

# Eclipse Temurin 21 JRE on Ubuntu 24.04 LTS (noble): the same Ubuntu release and libheif packages that the
# CI verify job tests photo processing against. A JRE (not a JDK) keeps compilers out of the runtime image.
FROM eclipse-temurin:21-jre-noble

# HEIC/HEIF support (OPEN-S3-08). HeifDecoder starts libheif's command-line tools as child processes:
# heif-info lists the images, heif-convert decodes them. libheif-plugin-libde265 is the HEVC decoder plugin.
# Decoder only: no encoder plugin is installed. The version checks fail the build if a tool is missing.
# Package versions are deliberately not pinned (hadolint DL3008): Ubuntu removes superseded versions from its
# archive, so exact pins would break future builds and block security fixes. The base image tag pins the
# Ubuntu release, which fixes the libheif major/minor version (1.17 on 24.04).
# hadolint ignore=DL3008
RUN apt-get update \
    && apt-get install --yes --no-install-recommends libheif-examples libheif-plugin-libde265 \
    && rm -rf /var/lib/apt/lists/* \
    && heif-info --version \
    && heif-convert --version

# Ubuntu 24.04 ships libheif 1.17, whose decoder is named heif-convert (heif-dec only from libheif 1.18),
# exactly as the CI verify job detects. The application reads these through application.properties.
ENV CAPSULE_HEIF_DECODER=heif-convert \
    CAPSULE_HEIF_INFO=heif-info

# application.properties binds server.address=127.0.0.1, which is right on a developer's host but would make
# the application unreachable through Docker port publishing (it would only accept connections from inside
# the container). Spring Boot maps this variable to server.address, overriding the file for containers only.
# Which host interface is exposed is still decided by the port mapping, e.g. "127.0.0.1:8080:8080".
ENV SERVER_ADDRESS=0.0.0.0

# A dedicated unprivileged account with a fixed, high UID/GID that cannot clash with accounts in the base
# image (Ubuntu's own "ubuntu" user is 1000). No login shell, no home directory, no password.
RUN groupadd --gid 10001 capsuleai \
    && useradd --uid 10001 --gid capsuleai --no-create-home --home-dir /nonexistent \
        --shell /usr/sbin/nologin --no-log-init capsuleai

WORKDIR /app

# The verified executable Spring Boot JAR. Owned by root and read-only, so the application cannot modify
# its own code. Exactly one JAR must match (a stale second version in target/ makes COPY fail loudly).
COPY --chmod=0444 target/capsuleai-backend-*.jar /app/capsuleai-backend.jar

# OCI metadata. CI adds source, url, revision, created and the real version (sha-<commit>) with --label.
# "version" is set here because the Ubuntu base image would otherwise leak its own value ("24.04").
LABEL org.opencontainers.image.title="CapsuleAI backend" \
      org.opencontainers.image.description="CapsuleAI Spring Boot backend for Java 21, configured with environment variables as shown in ops/teammate of the source repository." \
      org.opencontainers.image.version="local-build" \
      org.opencontainers.image.base.name="docker.io/library/eclipse-temurin:21-jre-noble"

USER 10001:10001

# Documentation only: the port the application listens on inside the container (server.port).
EXPOSE 8080

# No health endpoint exists, and every route except authentication requires a token. Any HTTP answer
# (normally 401 for "/") proves Tomcat is serving, which happens only after Flyway and the context started.
# curl without --fail exits 0 for every HTTP status and non-zero when nothing answers. (curl ships with the
# base image.) The check runs inside the container, so it does not prove the published port works; the CI
# smoke test checks that separately from outside.
HEALTHCHECK --interval=15s --timeout=5s --start-period=180s --start-interval=2s --retries=3 \
    CMD ["sh", "-c", "curl --silent --output /dev/null --max-time 4 \"http://127.0.0.1:${SERVER_PORT:-8080}/\" || exit 1"]

# Exec form: java runs as PID 1 and receives SIGTERM from `docker stop` directly, so Spring Boot performs its
# default graceful shutdown (in-flight requests may finish, then the context closes). The JVM reaps the
# libheif child processes it starts itself, so no extra init process is needed.
ENTRYPOINT ["java", "-jar", "/app/capsuleai-backend.jar"]
