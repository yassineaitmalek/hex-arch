# Development Guide

Build, test, format, and workflow instructions for `yatmk-test`.

## Build

```bash
# From the project root (uses the Maven wrapper)
./mvnw clean install          # build all modules and run tests
./mvnw compile                # compile only
./mvnw -pl yatmk-test-server spring-boot:run   # run the server module
```

`./mvnw` / `./mvnw.cmd` and `.mvn` wrapper config are at the repo root.

## Run

- Server: `./mvnw spring-boot:run -pl yatmk-test-server`
- Swagger UI: `http://localhost:8080/yatmk-api-test/api/doc/ui`
- WSDL: `http://localhost:8080/yatmk-api-test/ws/test?wsdl`

## Code formatting

The project uses **Spotless** with Eclipse JDT formatter rules defined in `format-rules.xml` at the repo root.

```bash
./mvnw spotless:apply   # apply formatting to all Java sources
./mvnw spotless:check   # verify formatting (CI-friendly)
```

## Testing

- `spring-boot-starter-test` + `spring-security-test` for unit/integration tests
- `h2` (test scope) for in-memory DB in tests
- `testcontainers` (MySQL 1.19.7, junit-jupiter 1.19.7) for container-backed integration tests
- JaCoCo for coverage reports (bound to the `test` phase)

Tests live in `src/test/java` under each module (e.g. `*ApplicationTests`, `*Test`, `JpaTestEntityRepositoryTest`, `MailServiceTests`).

## Tech versions of note

| Property | Value |
|----------|-------|
| `java.version` | 17 |
| `spring.boot.version` | 2.7.2 |
| `lombok.version` | 1.18.24 |
| `mapstruct.version` | 1.3.0.Final |
| `model.mapper.version` | 2.4.5 |
| `open.api.version` (springdoc) | 1.6.11 |
| `apache.poi.version` | 5.2.4 |
| `zxing.*` | 3.3.0 |
| `maven.surefire.version` | 3.2.5 |
| `jacoco.version` | 0.8.12 |

## Logs

Application logs are written to the `logs/` folder at the repo root (e.g. `YATMK_TEST_API.log`).

## Knowledge graph (graphify)

A knowledge graph of the codebase has been generated with `/graphify`. Outputs live in `graphify-out/`:

- `graph.html` — interactive community-view graph (open in browser)
- `graph.json` — raw graph data (886 nodes, 2341 edges, 48 communities)
- `GRAPH_REPORT.md` — audit report: god nodes, surprising connections, communities, knowledge gaps, suggested questions

Regenerate: `/graphify .` from the repo root. See [`graph-analysis.md`](graph-analysis.md) for a summary of findings.
