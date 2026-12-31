# REST API Reference

Endpoints are defined as port interfaces in `yatmk-test-ports` (`ports.input.rest`) and implemented by controller adapters in `yatmk-test-adapter-input-rest`. Swagger UI is available at:

```
http://localhost:8080/yatmk-api-test/api/doc/ui
```

## Excel I/O — `ExcelController` (`/api/excel-io`)

| Method | Path | Description |
|--------|------|-------------|
| `GET` | `/api/excel-io/download` | Download a simple XLSX file (`application/octet-stream`) |
| `PUT` | `/api/excel-io/import` | Import an Excel file (multipart form data, `FileInput`) → `ApiDataResponse<Object>` |

Tag: `excel-io` — "Excel Input/Output"

## Mail — `MailController`

REST controller for mail operations (implements `MailController` port).

## QR Code — `QrCodeController`

REST controller for QR code encode/decode operations.

## Test — `TestController`

REST controller for Test domain CRUD/audit operations.

## Version — `VersionController`

REST controller exposing version information (`AppRestVersionProperies`).

## Abstract controllers

Shared base behaviour for REST controllers:
- `AbstractRequestController`
- `AbstractResponseController`
- `AbstractErrorController`

## Swagger annotations (in `ports.input.rest.abstractControllers.swagger`)

- `CommonErrors` — common error response definitions
- `ContainMultiPart` — multipart request annotation helper
- `DefaultHeaders` — default response headers

## Global exception handling

`ApiExceptionHandler` (`@ControllerAdvice` in the REST adapter) handles:
- `ClientSideException`, `ResourceNotFoundException`, `ServerSideException`, `TooManyRequestsException`
- Produces `ApiExceptionResponse` / `ApiDataResponse` error payloads

## Related domain models

- `ApiDataRequest` / `ApiDataResponse` / `ApiExceptionResponse` / `ApiPartialInput` / `ApiDownloadInput` — presentation layer
- `FileInput` / `FilesInput` / `MailInput` / `QrInput` / `VersionDTO` — DTOs
- `Mail` / `SchedulerParams` — domain events

## Non-REST endpoints

- WSDL (SOAP, commented-out module): `http://localhost:8080/yatmk-api-test/ws/test?wsdl`
