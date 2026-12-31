# Documentation — yatmk-test

This folder contains the project documentation for **yatmk-test**, a multi-module Maven/Java project demonstrating a **Hexagonal Architecture (Ports & Adapters)** template.

## Contents

| File | Purpose |
|------|---------|
| [`overview.md`](overview.md) | Project summary, tech stack, how to build & run |
| [`architecture.md`](architecture.md) | Hexagonal architecture: layers, boundaries, dependency rule |
| [`modules.md`](modules.md) | Per-module responsibilities and contents |
| [`api.md`](api.md) | REST API endpoints reference |
| [`development.md`](development.md) | Build, test, format, and workflow instructions |
| [`graph-analysis.md`](graph-analysis.md) | Knowledge-graph findings: communities, god nodes, connections, gaps |

## Quick links

- Source root: `/home/yf/Desktop/workspace/architectures/hex-arch`
- Build: `./mvnw` (Maven wrapper)
- API docs (Swagger UI): `http://localhost:8080/yatmk-api-test/api/doc/ui`
- WSDL: `http://localhost:8080/yatmk-api-test/ws/test?wsdl`
