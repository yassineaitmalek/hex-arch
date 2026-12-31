# Module Reference

`yatmk-test` is a multi-module Maven project (`packaging: pom`) with 7 active modules plus 1 commented-out SOAP module.

## `yatmk-test` (parent)

Aggregates all modules and manages dependency versions (Spring Boot 2.7.2, Java 17, POI, ZXing, Testcontainers, etc.). Declares `dependencyManagement` and `pluginManagement` (Spotless with `format-rules.xml`, JaCoCo).

Active modules:
- `yatmk-test-common`
- `yatmk-test-ports`
- `yatmk-test-infrastructure`
- `yatmk-test-adapter-output-persistence`
- `yatmk-test-adapter-input-rest`
- `yatmk-test-adapter-events`
- `yatmk-test-server`

Commented out:
- `yatmk-test-adapter-input-soap` (Apache CXF dependencies remain in `dependencyManagement`)

---

## `yatmk-test-common` — shared utilities

Cross-cutting helpers with no domain dependency. Used by adapters.

Key packages/classes:
- `common.excel` — `ExcelService`, `ExcelType`, `ExcelReaderService`, `ExcelWriterService`
- `common.excel.components.reader` — `ComplexExcelParser`, `SimpleExcelParser`, `ExcelSheetData`
- `common.excel.components.writer` — `ComplexExcelWriter`, `SimpleExcelWriter`, `ExcelSheetWriter`, `ExcelSheetExporter`
- `common.excel` exceptions — `ExtentionNotSupportedException`, `UnsupportedWorkbookException`
- `common.qrcode` — `QrCodeDecoder`, `QrCodeEncoder`
- `common.utility` — `CheckUtility`, `DateUtility`, `FileUtility`, `Utils`

---

## `yatmk-test-ports` — domain layer (contracts)

The hexagonal core. Defines DTOs, exceptions, presentation models, domain events, and the port interfaces that adapters implement.

Key packages:
- `ports.domain.dto` — `FileInput`, `FilesInput`, `MailInput`, `QrInput`, `VersionDTO`
- `ports.domain.events` — `Mail`, `SchedulerParams`
- `ports.domain.exception` — `ClientSideException`, `ResourceNotFoundException`, `ServerSideException`, `TooManyRequestsException`
- `ports.domain.presentation` — `ApiDataRequest`, `ApiDataResponse`, `ApiDownloadInput`, `ApiExceptionResponse`, `ApiPartialInput`
- `ports.domain.test` — `TestCreation`, `TestDTO`, `TestUpdate`
- `ports.events` — `LocalScheduler`, `SendMailEvent`
- `ports.infrastructure` — `TestBusinessService` (business port)
- `ports.input.rest` — REST controller interfaces (`ExcelController`, `MailController`, `QrCodeController`, `TestController`, `VersionController`) + abstract controllers + swagger annotations
- `ports.output` — `TestDAO` (persistence port)
- `ports.domain.constants` — `Constants`

---

## `yatmk-test-infrastructure` — infrastructure

Implements the business port and holds the Spring context holder.

- `infrastructure.config` — `Beans`, `SpringContext` (ApplicationContextAware holder)
- `infrastructure.services` — `TestBusinessServiceImpl` (delegates to `TestDAO`)

---

## `yatmk-test-adapter-output-persistence` — persistence adapter

JPA/Hibernate implementation of `TestDAO`. Entities, repositories, specifications, auditing.

- `adapter.output.persistence.models.local` — `TestEntity` (audited, `@Table("TEST_ENTITY_TABLE")`), `SoftDeleteEntity`
- `adapter.output.persistence.models.config` — `BaseEntity`, `AuditorUserAware`, `AuditUserListener` (`@PrePersist`/`@PreUpdate`), `LocalDB`
- `adapter.output.persistence.repositories.local.test` — `JpaTestEntityRepository`, `TestEntityRepository`
- `adapter.output.persistence.repositories.config` — `AbstractRepository`, `BaseRepository`, `ReadOnlyRepository`
- `adapter.output.persistence.mappers` — `TestEntityMapper`
- `adapter.output.persistence.specification` — `AbstractSpecification`
- `adapter.output.persistence.validation` — `Validator`
- `adapter.output.persistence.config` — `BasePackage`

---

## `yatmk-test-adapter-input-rest` — REST delivery adapter

Spring MVC controllers implementing the port interfaces, plus exception handling, mapping, and security.

- `adapter.input.rest.controllers` — `ExcelControllerImpl`, `MailControllerImpl`, `QrCodeControllerImpl`, `TestControllerImpl`, `VersionControllerImpl`
- `adapter.input.rest.exception` — `ApiExceptionHandler` (`@ControllerAdvice`)
- `adapter.input.rest.mappers` — `MailMapper`
- `adapter.input.rest.security` — `MdcFilter`, `SecurityConfig`
- `adapter.input.rest.config.properties` — `AppRestVersionProperies`

---

## `yatmk-test-adapter-events` — messaging & scheduling adapter

Quartz jobs and mail producer/consumer built on domain events.

- `adapter.events.consumers` — `MailConsumer`
- `adapter.events.events` — `MailEvent`
- `adapter.events.jobs` — `MailJob`
- `adapter.events.producers` — `MailProducer`
- `adapter.events.services` — `MailService`, `SchedulerService`

---

## `yatmk-test-server` — composition root

Spring Boot entry point and server configuration. `@ComponentScan` covers all server, ports, infrastructure, common, and adapter packages.

- `server` — `Application` (`@SpringBootApplication`, `@EnableAsync`, `@RequiredArgsConstructor`)
- `server.config` — `AsyncConfig`, `CorsConfiguration`, `MailAuthenticator`, `MailConf`, `OpenAPIConfig`
