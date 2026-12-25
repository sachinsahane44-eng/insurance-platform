# Proposed Future Architecture

This is a future learning target only. The current repository remains a single Java practice application; no services, UI, database, gateway, or Kafka broker are created now.

## Proposed repository evolution

```text
insurance-platform
├── java-practice
├── api-gateway
├── customer-service
├── quote-service
├── policy-service
├── claim-service
├── payment-service
├── notification-service
├── insurance-ui
├── docker-compose.yml
└── pom.xml
```

The root Maven build can eventually become a multi-module parent. Each backend service should own its API, application/domain logic, persistence mapping, and service-specific tests. The Angular UI remains an independent frontend. Shared code should be limited to carefully versioned contracts or technical utilities rather than a shared database model.

## Service responsibilities

| Component | Proposed responsibility |
|---|---|
| `java-practice` | Preserve the current standalone Java learning exercises and deterministic sample data as an isolated Maven module. |
| `api-gateway` | Route external requests, apply cross-cutting request controls, and provide a stable client entry point. |
| `customer-service` | Own customer profiles, contact preferences, and customer lifecycle operations. |
| `quote-service` | Calculate and manage quote requests and quote expiry. |
| `policy-service` | Issue and manage policy contracts, status, coverage, and renewal state. |
| `claim-service` | Accept claims, track review decisions, and publish claim lifecycle events. |
| `payment-service` | Coordinate premium collection, payment status, reconciliation, and idempotent payment operations. |
| `notification-service` | Consume business events and deliver customer notifications through suitable channels. |
| `insurance-ui` | Provide Angular workflows for customer, quote, policy, claim, and payment interactions. |
| PostgreSQL | Provide relational persistence with logical database/schema ownership per service; services do not share tables. |
| Kafka | Carry asynchronous business events between producers and consumers; it is not a database and is not a dependency of PostgreSQL. |

## Architecture view

```mermaid
flowchart TD
    UI[Angular Frontend] -->|HTTPS REST| GW[API Gateway]
    GW -->|Synchronous REST| SVC[Spring Boot Microservices]
    SVC -->|Service-owned persistence| DB[(PostgreSQL databases)]
    SVC -. publishes and consumes asynchronously .-> K[(Kafka event channel)]
    K -->|Business events| N[Notification Service]
    N -->|Delivery integration| EXT[Email / SMS provider]
```

Kafka transports events published by services and consumed by interested services. PostgreSQL remains the persistence layer; it does not depend on Kafka.

## Topics to learn before implementation

- REST API communication, resource design, validation, and versioning
- Synchronous request/response versus asynchronous event-driven communication
- Service boundaries and database per service
- JWT authentication and authorization
- API Gateway routing and cross-cutting policies
- Kafka producers, consumers, delivery guarantees, and event contracts
- Event-driven architecture and eventual consistency
- Circuit breaker, timeout, and retry mechanisms
- Idempotency for retryable business operations
- Distributed tracing and correlation identifiers
- Centralized exception handling within each service
- Saga pattern for multi-service business workflows
- Transactional outbox for reliable event publication
- Docker containerization and local orchestration

## Migration path for the existing practice project

1. Keep the existing root project and its Git history intact while the Java exercises are developed.
2. When module migration becomes a dedicated task, move the current practice sources and relevant documentation into `java-practice` using history-preserving Git moves, without rewriting or deleting user-authored files.
3. Add a root parent `pom.xml` and list `java-practice` as a module; preserve Java 8 source/API compatibility for the practice module unless deliberately revised.
4. Build and verify the module before adding any service modules. Keep sample insurance data local to the practice module and do not couple future services to it.
5. Record the migration in Git as ordinary file moves and incremental build changes; do not replace the repository or create a nested Git repository.
