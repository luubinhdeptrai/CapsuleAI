# Agent instructions

CapsuleAI backend: Java 21, Spring Boot, Maven Wrapper, PostgreSQL. The code is in `backend/`; see [backend/README.md](backend/README.md) for architecture and conventions.

## Verify Java changes in Docker

Build and test only inside the Docker toolchain below. Do not run `java`, `javac`, `mvn` or `./mvnw` directly on the host, and do not install a JDK there. `backend/Dockerfile` is not a build check: it only packages an already built JAR.

Run every command from the repository root.

### 1. Build the toolchain image (once)

Skip this if `docker image inspect capsuleai-verify:jdk21` succeeds. It matches the CI environment, including the libheif tools the photo tests need.

```bash
docker build -t capsuleai-verify:jdk21 - <<'EOF'
FROM eclipse-temurin:21-jdk-noble
RUN apt-get update \
 && apt-get install -y --no-install-recommends unzip libheif-examples libheif-plugin-libde265 libheif-plugin-x265 \
 && rm -rf /var/lib/apt/lists/*
ENV CAPSULE_HEIF_DECODER=heif-convert CAPSULEAI_REQUIRE_HEIF=true TESTCONTAINERS_HOST_OVERRIDE=host.docker.internal
WORKDIR /repo/backend
EOF
```

### 2. Define the wrapper

Shell functions may not persist between tool calls, so define it in the same call that uses it.

```bash
jmvn() {
  docker run --rm --memory 1536m -e JAVA_TOOL_OPTIONS=-Xmx512m \
    -v "$PWD":/repo -v capsuleai-m2:/root/.m2 \
    -v /var/run/docker.sock:/var/run/docker.sock \
    capsuleai-verify:jdk21 bash ./mvnw -B -ntp "$@"
}
```

- Mount the repository root, not `backend/`: some tests read `../docs` and `../Initial files`.
- The Docker socket lets Testcontainers start PostgreSQL, S3Mock and Mailpit for the integration tests.
- The `capsuleai-m2` volume caches Maven and its dependencies. The first run downloads them.

### 3. Run the checks

| When | Command |
| --- | --- |
| Quick compile check | `jmvn test-compile` |
| One unit test class | `jmvn -Dtest=GarmentTest test` |
| All unit and architecture tests | `jmvn test` |
| One integration test class | `jmvn -Dtest=HarnessSmokeTest -Dit.test=DatabaseSmokeIT verify` |
| **Before declaring a code change done** | `jmvn clean verify` |

`*Test` classes run in `test`; `*IT` classes run only in `verify`. A passing `test` or `package` says nothing about the integration tests.

Run one Maven command at a time: they share `backend/target`, and Docker's memory is limited. Do not pipe the command into `tail` or `grep` without `set -o pipefail`, or a failure looks like success.

### 4. Check that the application starts

Do this after changing configuration, migrations, dependencies or the Dockerfile. It needs the JAR from `verify`.

```bash
docker build -f backend/Dockerfile -t capsuleai-backend:local backend
bash ops/ci/container-smoke-test.sh capsuleai-backend:local
```

The script uses its own temporary Compose project, ports and volumes, and removes them afterwards.

## Rules

- Done means `clean verify` ended with `BUILD SUCCESS` and zero failures, errors and skips. Report the actual test counts.
- Failure details are in `backend/target/surefire-reports/` and `backend/target/failsafe-reports/`.
- If Docker is not running, say that the change is unverified. Do not fall back to host Java, and do not skip or disable tests.
- The `capsuleai-teammate` and `capsuleai-dev` Compose projects hold the developer's running app and data. Do not stop, recreate or remove them or their volumes, and do not run `docker system prune` or `docker volume prune`.
- Never print or commit `.env` files.
