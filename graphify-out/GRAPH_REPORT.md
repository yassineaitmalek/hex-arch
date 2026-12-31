# Graph Report - hex-arch  (2026-12-30)

## Corpus Check
- Corpus is ~12,508 words - fits in a single context window. You may not need a graph.

## Summary
- 882 nodes · 2300 edges · 39 communities (18 shown, 21 thin omitted)
- Extraction: 93% EXTRACTED · 7% INFERRED · 0% AMBIGUOUS · INFERRED: 151 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- JPA Persistence Layer
- Domain Model Annotations
- OpenAPI Documentation
- API Security & Specs
- Barcode & Image Processing
- REST Error Handling
- Quartz Scheduling
- Web Filter Chain
- Base Entity & Pagination
- Email & Event Publishing
- Date Utils & Config
- Integration Tests
- Excel Writer (POI)
- Spring Test Config
- Complex Excel Writer
- Excel Service Layer
- Spring Context Config
- Web MVC Testing
- Excel Parsing
- App Integration Tests
- Controller Test Helpers
- Simple Excel Writer
- Testcontainers Setup
- JPA Specifications
- Maven Modules
- JPA Audit Listener
- Excel Writer Generics
- Project Overview
- Excel Extension Exception
- Workbook Exception
- Persistence Validator
- Domain Constants
- Spring Boot Banner
- Root Maven Module

## God Nodes (most connected - your core abstractions)
1. `TestDTO` - 55 edges
2. `ApiDataResponse` - 36 edges
3. `ApiExceptionResponse` - 30 edges
4. `TestEntity` - 28 edges
5. `TestCreation` - 28 edges
6. `TestUpdate` - 28 edges
7. `ServerSideException` - 25 edges
8. `SchedulerParams` - 24 edges
9. `ExcelSheetData` - 21 edges
10. `MailInput` - 20 edges

## Surprising Connections (you probably didn't know these)
- `ExcelController` --references--> `ExcelService`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/ExcelController.java → yatmk-test-common/src/main/java/com/yatmk/test/common/excel/ExcelService.java
- `MailControllerImpl` --references--> `LocalScheduler`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/MailControllerImpl.java → yatmk-test-ports/src/main/java/com/yatmk/test/ports/events/LocalScheduler.java
- `MailControllerImpl` --implements--> `MailController`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/MailControllerImpl.java → yatmk-test-ports/src/main/java/com/yatmk/test/ports/input/rest/MailController.java
- `QrCodeControllerImpl` --implements--> `QrCodeController`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/QrCodeControllerImpl.java → yatmk-test-ports/src/main/java/com/yatmk/test/ports/input/rest/QrCodeController.java
- `TestControllerImpl` --implements--> `TestController`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/TestControllerImpl.java → yatmk-test-ports/src/main/java/com/yatmk/test/ports/input/rest/TestController.java

## Import Cycles
- None detected.

## Communities (39 total, 21 thin omitted)

### Community 0 - "JPA Persistence Layer"
Cohesion: 0.05
Nodes (12): TestControllerImpl, TestEntityMapper, TestEntity, JpaTestEntityRepository, TestEntityRepository, TestBusinessServiceImpl, ResourceNotFoundException, TestCreation (+4 more)

### Community 1 - "Domain Model Annotations"
Cohesion: 0.07
Nodes (11): SimpleExcelWriter<TestDTO>, MailMapper, ExcelSheetExporter, FileInput, FilesInput, MailInput, QrInput, VersionDTO (+3 more)

### Community 2 - "OpenAPI Documentation"
Cohesion: 0.08
Nodes (10): ExcelController, ApiDataResponse, AbstractResponseController, CommonErrors, ContainMultiPart, DefaultHeaders, MailController, QrCodeController (+2 more)

### Community 3 - "API Security & Specs"
Cohesion: 0.06
Nodes (8): AppRestVersionProperies, SecurityConfig, LocalDB, Beans, AsyncConfig, MailAuthenticator, MailConf, OpenAPIConfig

### Community 4 - "Barcode & Image Processing"
Cohesion: 0.06
Nodes (11): MailJob, MailProducer, MailControllerImpl, QrCodeControllerImpl, VersionControllerImpl, AuditorUserAware, QrCodeDecoder, QrCodeEncoder (+3 more)

### Community 5 - "REST Error Handling"
Cohesion: 0.11
Nodes (4): ApiExceptionHandler, TooManyRequestsException, ApiExceptionResponse, AbstractErrorController

### Community 6 - "Quartz Scheduling"
Cohesion: 0.10
Nodes (4): SchedulerService, SchedulerParams, ServerSideException, LocalScheduler

### Community 7 - "Web Filter Chain"
Cohesion: 0.07
Nodes (4): ClientSideException, ApiDataRequest, AbstractRequestController, AuditRequestFilter

### Community 8 - "Base Entity & Pagination"
Cohesion: 0.07
Nodes (4): BaseEntity, AbstractRepository, BaseRepository, ReadOnlyRepository

### Community 9 - "Email & Event Publishing"
Cohesion: 0.09
Nodes (4): MailConsumer, MailEvent, MailFile, MailService

### Community 10 - "Date Utils & Config"
Cohesion: 0.08
Nodes (5): BasePackage, CheckUtility, DateUtility, FileUtility, Utils

### Community 11 - "Integration Tests"
Cohesion: 0.12
Nodes (4): UtilityApplicationTests, BuinessServiceTest, PortsApplicationTests, ApplicationTests

### Community 15 - "Excel Service Layer"
Cohesion: 0.24
Nodes (6): ExcelSheetWriter, ExcelService, ExcelType, XLS, XLSX, ExcelWriterService

### Community 16 - "Spring Context Config"
Cohesion: 0.19
Nodes (3): SpringContext, Holder, CorsConfiguration

### Community 18 - "Excel Parsing"
Cohesion: 0.16
Nodes (3): ComplexExcelParser, ExcelSheetData, SimpleExcelParser

### Community 19 - "App Integration Tests"
Cohesion: 0.48
Nodes (4): EventsApplicationTests, PresentationApplicationTests, PersistenceApplicationTests, InfrastructureApplicationTests

### Community 26 - "Maven Modules"
Cohesion: 0.67
Nodes (7): com.yatmk:yatmk-test-adapter-events, com.yatmk:yatmk-test-adapter-input-rest, com.yatmk:yatmk-test-adapter-output-persistence, com.yatmk:yatmk-test-common, com.yatmk:yatmk-test-infrastructure, com.yatmk:yatmk-test-ports, com.yatmk:yatmk-test-server

### Community 30 - "Project Overview"
Cohesion: 0.50
Nodes (4): Hexagonal Architecture, Maven Spotless Plugin, Swagger UI, WSDL

## Knowledge Gaps
- **8 isolated node(s):** `com.yatmk:yatmk-test`, `XLS`, `XLSX`, `Swagger UI`, `WSDL` (+3 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 204 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **21 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `TestDTO` connect `JPA Persistence Layer` to `Domain Model Annotations`, `OpenAPI Documentation`, `Integration Tests`, `Web MVC Testing`, `Service Unit Tests`?**
  _High betweenness centrality (0.078) - this node is a cross-community bridge._
- **What connects `com.yatmk:yatmk-test`, `XLS`, `XLSX` to the rest of the system?**
  _8 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `JPA Persistence Layer` be split into smaller, more focused modules?**
  _Cohesion score 0.05124685426675818 - nodes in this community are weakly interconnected._
- **Why does `ApiExceptionResponse` connect `REST Error Handling` to `Domain Model Annotations`, `OpenAPI Documentation`?**
  _High betweenness centrality (0.039) - this node is a cross-community bridge._
- **Should `Domain Model Annotations` be split into smaller, more focused modules?**
  _Cohesion score 0.07058823529411765 - nodes in this community are weakly interconnected._
- **Why does `ServerSideException` connect `Quartz Scheduling` to `Domain Model Annotations`, `OpenAPI Documentation`, `Barcode & Image Processing`, `REST Error Handling`, `Email & Event Publishing`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `OpenAPI Documentation` be split into smaller, more focused modules?**
  _Cohesion score 0.0761904761904762 - nodes in this community are weakly interconnected._