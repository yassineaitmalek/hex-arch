# Project Overview

**yatmk-test** is a multi-module Maven/Java project that serves as a **Hexagonal Architecture (Ports & Adapters) template**. It is written in Java 17 on Spring Boot 2.7.2.

## What it is

A reference implementation showing how to separate core business logic (domain/ports) from infrastructure concerns (persistence, REST controllers, messaging, scheduling) using adapter modules. Dependencies point inward: adapters depend on ports, never the reverse.

## Tech stack (from `pom.xml`)

| Category | Technology | Version |
|----------|-----------|---------|
| Platform | Spring Boot | 2.7.2 |
| Language | Java | 17 |
| Web | spring-boot-starter-web | — |
| REST docs | springdoc-openapi-ui / Swagger | 1.6.11 / 2.9.2 |
| Data | spring-boot-starter-data-jpa (Hibernate) | — |
| Auditing | hibernate-jpamodelgen | 5.4.6.Final |
| Scheduling | spring-boot-starter-quartz | — |
| Mail | spring-boot-starter-mail | — |
| Testing | spring-boot-starter-test, Testcontainers (MySQL), H2 | 1.19.7 |
| Excel | Apache POI | 5.2.4 |
| QR codes | Google ZXing | 3.3.0 |
| Mapping | ModelMapper, MapStruct | 2.4.5 / 1.3.0.Final |
| Validation | spring-boot-starter-validation | — |
| Security | spring-boot-starter-security | — |
| SOAP/CXF | Apache CXF | 3.4.10 |
| Code formatting | Spotless (Eclipse JDT rules) | 2.43.0 |

## How to build and run

```bash
# From the project root
./mvnw clean install              # build all modules
./mvnw spring-boot:run -pl yatmk-test-server   # run the server module
```

- Swagger UI: `http://localhost:8080/yatmk-api-test/api/doc/ui`
- WSDL: `http://localhost:8080/yatmk-api-test/ws/test?wsdl`
- Code formatting: `./mvnw spotless:apply` (uses `format-rules.xml` at repo root)

## Repository layout

```
hex-arch/                          # git root (parent pom: com.yatmk:yatmk-test)
├── pom.xml                        # parent POM, dependency management, 7 modules
├── format-rules.xml               # Eclipse formatter rules for Spotless
├── mvnw / mvnw.cmd                # Maven wrapper
├── README.md                      # short project README (Swagger + WSDL URLs)
├── documentation/                 # this folder
├── graphify-out/                  # knowledge-graph outputs (graph.html, graph.json, GRAPH_REPORT.md)
├── logs/                          # application logs (e.g. YATMK_TEST_API.log)
├── yatmk-test-common/             # shared utilities (Excel, QR code, date/file helpers)
├── yatmk-test-ports/              # domain layer: DTOs, exceptions, ports, REST API interfaces
├── yatmk-test-infrastructure/     # infrastructure: TestBusinessServiceImpl, Spring context
├── yatmk-test-adapter-output-persistence/   # JPA/Hibernate persistence adapter
├── yatmk-test-adapter-input-rest/           # REST controller adapter
├── yatmk-test-adapter-events/               # Quartz jobs, mail producer/consumer events
├── yatmk-test-server/             # Spring Boot application entry point + server config
└── yatmk-test-adapter-input-soap/           # SOAP adapter (commented out in parent pom)
```

## License / authorship

No license file present. Git user: Yassine Ait Malek.
