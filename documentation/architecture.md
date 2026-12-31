# Architecture — Hexagonal (Ports & Adapters)

`yatmk-test` follows a **Hexagonal Architecture** (aka Ports & Adapters). The core business domain is isolated in the `ports` module; infrastructure and delivery mechanisms are implemented as adapters that depend on the domain, never the reverse.

## Dependency rule

```
        Adapters (depend on Ports)
   • adapter-output-persistence  ─────────────┐
   • adapter-input-rest                    │
   • adapter-events                        │
   • infrastructure                        │ implements Ports
   • server                                │
        ▼                                  ▼
   ┌─────────────────────────────────────────────┐
   │           PORTS (domain layer)              │
   │  DTOs · exceptions · TestBusinessService    │
   │  TestDAO · REST interfaces · domain events  │
   └─────────────────────────────────────────────┘
        ▲                                  ▲
   common (shared utils, no domain deps)
```

- **Ports** (`yatmk-test-ports`) define contracts: `TestBusinessService`, `TestDAO`, REST controller interfaces, DTOs, exceptions, domain events.
- **Adapters** implement those contracts:
  - `adapter-output-persistence` → JPA/Hibernate persistence (implements `TestDAO`)
  - `adapter-input-rest` → Spring MVC REST controllers (implement the port interfaces)
  - `adapter-events` → Quartz jobs + mail producer/consumer
  - `infrastructure` → `TestBusinessServiceImpl` + `SpringContext`
- **Server** (`yatmk-test-server`) is the Spring Boot entry point (`Application`) that component-scans all packages and wires everything together.
- **Common** (`yatmk-test-common`) holds cross-cutting utilities (Excel read/write, QR code encode/decode, date/file/check helpers) used by adapters; it has no dependency on the domain.

## Layer responsibilities

| Module | Role | Depends on |
|--------|------|------------|
| `yatmk-test-ports` | Domain layer — contracts, DTOs, exceptions, ports, REST API definitions | none (domain) |
| `yatmk-test-infrastructure` | Infrastructure — `TestBusinessServiceImpl`, `SpringContext` | `ports` |
| `yatmk-test-adapter-output-persistence` | Persistence adapter — JPA entities, repositories, specifications, auditing | `ports` |
| `yatmk-test-adapter-input-rest` | Delivery adapter — REST controllers, exception handler, security filter | `ports`, `common` |
| `yatmk-test-adapter-events` | Messaging/scheduling adapter — Quartz jobs, mail events, producer/consumer | `ports`, `common` |
| `yatmk-test-common` | Shared utilities — Excel, QR code, date/file helpers | none |
| `yatmk-test-server` | Composition root — `Application`, async/CORS/mail/OpenAPI config | all adapters |

## Key domain contracts

- `TestBusinessService` — create/get/update/delete/audit for `TestDTO`
- `TestDAO` — persistence port implemented by the JPA adapter
- REST port interfaces (`ExcelController`, `MailController`, `QrCodeController`, `TestController`, `VersionController`) — each `@RequestMapping`-annotated with Swagger tags

## Observed core abstractions (from the knowledge graph)

The graph analysis identified these **god nodes** (most-connected symbols) as the central abstractions of the domain:

1. `TestDTO` — 55 edges (crosses JPA, Swagger, REST, test communities)
2. `ApiDataResponse` — 38 edges
3. `ApiExceptionResponse` — 30 edges
4. `TestEntity` — 28 edges
5. `TestCreation` / `TestUpdate` — 28 edges each
6. `ServerSideException` — 25 edges
7. `SchedulerParams` — 24 edges
8. `MailInput` / `Mail` — 20 edges each

See [`graph-analysis.md`](graph-analysis.md) for the full community breakdown, surprising connections, and knowledge gaps.

## Import cycles

The graph analysis detected **no import cycles** between modules.
