# Graph Report - hex-arch  (2026-12-31)

## Corpus Check
- Corpus is ~12,716 words - fits in a single context window. You may not need a graph.

## Summary
- 886 nodes · 2341 edges · 48 communities (19 shown, 29 thin omitted)
- Extraction: 93% EXTRACTED · 7% INFERRED · 0% AMBIGUOUS · INFERRED: 153 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- Java Standard Library
- Swagger API Annotations
- JPA Persistence Layer
- OpenAPI Model Types
- Quartz Job Scheduling
- JPA Entity Mapping
- Servlet Filter Layer
- Global Exception Handling
- Mail Sending Module
- Date Utility Helpers
- Excel Sheet Writing
- Spring Data JPA Tests
- Excel Cell Styling
- Mail Session Config
- Simple Excel Writer
- REST Controller Layer
- Spring Boot Tests
- Spring MVC Test Layer
- Excel Parsing Module
- File and Test Utils
- Mail Event Production
- Integration Context Tests
- Spring Security Auditing
- Business Service Tests
- Spring Context Holder
- Check Utility Helpers
- Excel Reading Service
- Testcontainers Setup
- JPA Specification Queries
- Quartz Mail Job
- Spring Boot Application
- Maven Module POMs
- JPA Audit Listener
- CORS Configuration
- Documentation Concepts
- Excel Extension Exception
- Excel Workbook Exception
- Domain Validator
- Domain Constants
- Spring Boot Banner
- Parent POM

## God Nodes (most connected - your core abstractions)
1. `TestDTO` - 55 edges
2. `ApiDataResponse` - 38 edges
3. `ApiExceptionResponse` - 30 edges
4. `TestEntity` - 28 edges
5. `TestCreation` - 28 edges
6. `TestUpdate` - 28 edges
7. `ServerSideException` - 25 edges
8. `SchedulerParams` - 24 edges
9. `MailInput` - 20 edges
10. `Mail` - 20 edges

## Surprising Connections (you probably didn't know these)
- `ExcelControllerImpl` --references--> `ExcelService`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/ExcelControllerImpl.java → yatmk-test-common/src/main/java/com/yatmk/test/common/excel/ExcelService.java
- `ExcelControllerImpl` --implements--> `ExcelController`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/ExcelControllerImpl.java → yatmk-test-ports/src/main/java/com/yatmk/test/ports/input/rest/ExcelController.java
- `MailControllerImpl` --references--> `LocalScheduler`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/MailControllerImpl.java → yatmk-test-ports/src/main/java/com/yatmk/test/ports/events/LocalScheduler.java
- `MailControllerImpl` --references--> `SendMailEvent`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/MailControllerImpl.java → yatmk-test-ports/src/main/java/com/yatmk/test/ports/events/SendMailEvent.java
- `MailControllerImpl` --implements--> `MailController`  [EXTRACTED]
  yatmk-test-adapter-input-rest/src/main/java/com/yatmk/test/adapter/input/rest/controllers/MailControllerImpl.java → yatmk-test-ports/src/main/java/com/yatmk/test/ports/input/rest/MailController.java

## Import Cycles
- None detected.

## Communities (48 total, 29 thin omitted)

### Community 0 - "Java Standard Library"
Cohesion: 0.07
Nodes (12): SimpleExcelWriter<TestDTO>, MailMapper, ExcelSheetExporter, FileInput, FilesInput, MailInput, QrInput, VersionDTO (+4 more)

### Community 1 - "Swagger API Annotations"
Cohesion: 0.07
Nodes (11): TestControllerImpl, ApiDataResponse, AbstractResponseController, CommonErrors, ContainMultiPart, DefaultHeaders, ExcelController, MailController (+3 more)

### Community 2 - "JPA Persistence Layer"
Cohesion: 0.06
Nodes (10): TestEntityMapper, TestEntity, JpaTestEntityRepository, TestEntityRepository, TestBusinessServiceImpl, ResourceNotFoundException, TestDTO, TestUpdate (+2 more)

### Community 3 - "OpenAPI Model Types"
Cohesion: 0.07
Nodes (4): LocalDB, Beans, AsyncConfig, OpenAPIConfig

### Community 4 - "Quartz Job Scheduling"
Cohesion: 0.10
Nodes (4): SchedulerService, SchedulerParams, ServerSideException, LocalScheduler

### Community 5 - "JPA Entity Mapping"
Cohesion: 0.07
Nodes (4): BaseEntity, AbstractRepository, BaseRepository, ReadOnlyRepository

### Community 6 - "Servlet Filter Layer"
Cohesion: 0.08
Nodes (4): MdcFilter, ClientSideException, ApiDataRequest, AbstractRequestController

### Community 7 - "Global Exception Handling"
Cohesion: 0.13
Nodes (4): ApiExceptionHandler, TooManyRequestsException, ApiExceptionResponse, AbstractErrorController

### Community 8 - "Mail Sending Module"
Cohesion: 0.09
Nodes (4): MailConsumer, MailEvent, MailFile, MailService

### Community 9 - "Date Utility Helpers"
Cohesion: 0.13
Nodes (4): BasePackage, DateUtility, FileUtility, Utils

### Community 10 - "Excel Sheet Writing"
Cohesion: 0.18
Nodes (6): ExcelSheetWriter, ExcelService, ExcelType, XLS, XLSX, ExcelWriterService

### Community 14 - "Mail Session Config"
Cohesion: 0.18
Nodes (4): AppRestVersionProperies, SecurityConfig, MailAuthenticator, MailConf

### Community 16 - "REST Controller Layer"
Cohesion: 0.28
Nodes (6): ExcelControllerImpl, MailControllerImpl, QrCodeControllerImpl, VersionControllerImpl, QrCodeDecoder, QrCodeEncoder

### Community 17 - "Spring Boot Tests"
Cohesion: 0.27
Nodes (4): EventsApplicationTests, PresentationApplicationTests, PersistenceApplicationTests, InfrastructureApplicationTests

### Community 19 - "Excel Parsing Module"
Cohesion: 0.18
Nodes (3): ComplexExcelParser, ExcelSheetData, SimpleExcelParser

### Community 21 - "Mail Event Production"
Cohesion: 0.28
Nodes (3): MailProducer, Mail, SendMailEvent

### Community 23 - "Integration Context Tests"
Cohesion: 0.27
Nodes (3): UtilityApplicationTests, PortsApplicationTests, ApplicationTests

### Community 34 - "Maven Module POMs"
Cohesion: 0.67
Nodes (7): com.yatmk:yatmk-test-adapter-events, com.yatmk:yatmk-test-adapter-input-rest, com.yatmk:yatmk-test-adapter-output-persistence, com.yatmk:yatmk-test-common, com.yatmk:yatmk-test-infrastructure, com.yatmk:yatmk-test-ports, com.yatmk:yatmk-test-server

### Community 39 - "Documentation Concepts"
Cohesion: 0.50
Nodes (4): Hexagonal Architecture, Maven Spotless Plugin, Swagger UI, WSDL

## Knowledge Gaps
- **8 isolated node(s):** `com.yatmk:yatmk-test`, `XLS`, `XLSX`, `Swagger UI`, `WSDL` (+3 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 201 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **29 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `TestDTO` connect `JPA Persistence Layer` to `Java Standard Library`, `Swagger API Annotations`, `REST Controller Layer`, `Spring MVC Test Layer`, `Mockito Test Stubs`, `Business Service Tests`?**

## Repository note

`graphify-out/` was written into the working tree, so unless the repository already ignores it, it will show in `git status`; you can add `graphify-out/` to `.gitignore`, or commit only the outputs your team should share.
  _High betweenness centrality (0.081) - this node is a cross-community bridge._
- **What connects `com.yatmk:yatmk-test`, `XLS`, `XLSX` to the rest of the system?**
  _8 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Java Standard Library` be split into smaller, more focused modules?**
  _Cohesion score 0.0651685393258427 - nodes in this community are weakly interconnected._
- **Why does `ApiExceptionResponse` connect `Global Exception Handling` to `Java Standard Library`, `Swagger API Annotations`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `Swagger API Annotations` be split into smaller, more focused modules?**
  _Cohesion score 0.07387140902872777 - nodes in this community are weakly interconnected._
- **Why does `TestEntity` connect `JPA Persistence Layer` to `Java Standard Library`, `JPA Entity Mapping`, `Spring Data JPA Tests`?**
  _High betweenness centrality (0.035) - this node is a cross-community bridge._
- **Should `JPA Persistence Layer` be split into smaller, more focused modules?**
  _Cohesion score 0.05727848101265823 - nodes in this community are weakly interconnected._