# 003 – Use Swagger for REST API Documentation

- **Status:** Accepted
- **Date:** 2026-12-15

## Context

The project needs a way to document its REST API endpoints.

JavaDoc is useful for documenting Java classes, methods, and internal implementation details. However, it does not provide an interactive interface for exploring and testing REST endpoints.

We need a solution that allows developers and API consumers to:
- Browse available API endpoints.
- Understand request parameters, request bodies, and responses.
- See possible HTTP status codes.
- Test endpoints directly through a web interface.
- Authenticate with JWT when accessing protected endpoints.

## Decision

We decided to use **Swagger UI with Springdoc OpenAPI** for REST API documentation.

JavaDoc will continue to be used for documenting Java code, particularly domain models, application services, ports, and important methods.

Swagger and JavaDoc serve different purposes and will complement each other.

## Implementation

### 1. Dependency

Use the Springdoc OpenAPI WebMVC UI starter compatible with Spring Boot 4.1.1.

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>3.1.1</version>
</dependency>
```

### 2. Documentation annotations

Use OpenAPI annotations to document REST API endpoints and DTOs.

- `@Tag`: Groups endpoints.
- `@Operation`: Describes an endpoint.
- `@ApiResponse`: Documents possible HTTP responses.
- `@Schema`: Describes DTOs and their fields.
- `@Parameter`: Describes request parameters.
- `@Hidden`: Excludes endpoints or controllers from the documentation.

### 3. Configuration

Application-wide OpenAPI configuration will be placed in:

```text
com.portshop.config.OpenApiConfig
```

This configuration will define API metadata, such as the title, version, and description, as well as JWT Bearer authentication.

### 4. Authentication

Swagger UI will support JWT Bearer authentication.

Developers can obtain an access token from Keycloak and enter it using Swagger UI's **Authorize** button to test protected endpoints.

## Consequences

### Positive consequences

- Provides interactive API documentation.
- Makes it easier to test REST endpoints without external API clients.
- Simplifies communication between backend and frontend developers.
- Supports JWT authentication for testing protected endpoints.
- Generates documentation from the actual REST API implementation.

### Negative consequences

- Introduces an additional dependency.
- Requires OpenAPI annotations to maintain meaningful API descriptions.
- Documentation must be kept up to date as the API evolves.
