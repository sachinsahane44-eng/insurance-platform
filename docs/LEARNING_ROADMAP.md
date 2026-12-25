# Learning Roadmap

The project advances in small, executable steps. Complete the practice TODOs before moving from language fundamentals to application frameworks.

| Phase | Topics and sequence | Prerequisites | Insurance use case | Expected learning outcome |
|---|---|---|---|---|
| 01 - Core Java Fundamentals | Types, operators, control flow, constructors, access, wrappers, pass-by-value | Basic programming | Validate customer and policy input | Explain Java syntax, value types, and execution flow |
| 02 - Object-Oriented Programming | Encapsulation, inheritance, polymorphism, abstraction, interfaces, composition, immutability, copying | Phase 01 | Model product rules and protect policy state | Choose and explain object relationships and contracts |
| 03 - String and Array Programming | String behavior, arrays, common transformations | Phases 01-02 | Normalize identifiers and process claim details | Solve common data-manipulation questions |
| 04 - Collections Framework | Lists, sets, maps, queues, ordering, equality, iterators, internals | Phases 01-03 | Index policies and organize claims | Select collections based on lookup, order, and uniqueness needs |
| 05 - Java 8 Features | Lambdas, functional interfaces, streams, Optional, date/time, default/static methods | Collections and OOP basics | Analyze reusable portfolio data | Build readable, deterministic transformations and aggregations |
| 06 - Exception Handling | Checked/unchecked errors, custom exceptions, try-with-resources | Phases 01-05 | Report invalid claims and missing policies | Define meaningful error boundaries and cleanup |
| 07 - Multithreading and Concurrency | Threads, executors, futures, synchronization, atomics, visibility, locks | Java basics and exceptions | Process independent policy checks safely | Identify races, visibility issues, and lifecycle concerns |
| 08 - SOLID Principles | SRP, OCP, LSP, ISP, DIP | OOP and interfaces | Evolve claims and payment behavior | Explain maintainable dependency and responsibility boundaries |
| 09 - Design Patterns | Singleton, factory, abstract factory, builder, strategy, observer, adapter, decorator | OOP and SOLID | Construct products and react to claim events | Select patterns based on a real design constraint |
| 10 - Data Structures and Coding Problems | Numbers, strings, arrays, collections, streams, interview problems | Phases 01-05 | Implement small underwriting and portfolio operations | Communicate complexity, edge cases, and trade-offs |
| 11 - Java 11, 17 and 21 Features | Selected post-Java-8 language and API features | Strong Java 8 foundation | Modernize future examples deliberately | Compare language versions and compatibility choices |
| 12 - JUnit and Mockito | Unit tests, assertions, mocks, test boundaries | OOP and exception handling | Test policy and claim rules | Write focused automated tests |
| 13 - JDBC and SQL | Relational modeling, SQL, transactions, JDBC | Data structures and SQL basics | Persist policies and payment records | Understand database access and transaction basics |
| 14 - Spring Framework and Spring Boot | Dependency injection, configuration, application lifecycle | OOP, tests, JDBC | Build service components | Assemble a maintainable backend application |
| 15 - REST API Development | Resources, HTTP semantics, validation, versioning | Spring Boot basics | Expose quote and policy operations | Design consistent APIs and error responses |
| 16 - JPA, Hibernate and PostgreSQL | Entity mapping, repositories, queries, transactions | SQL and Spring Boot | Persist insurance aggregates | Use ORM safely and understand query behavior |
| 17 - Spring Security and JWT | Authentication, authorization, token validation | REST and Spring Security basics | Secure customer and staff operations | Apply role-based access and token-based authentication |
| 18 - Microservices Architecture | Service boundaries, ownership, failure modes, contracts | Phases 14-17 | Separate policy, claim, and payment capabilities | Explain service decomposition and distributed trade-offs |
| 19 - Apache Kafka | Topics, producers, consumers, delivery, event contracts | Microservice fundamentals | Publish claim and payment events | Build and reason about asynchronous workflows |
| 20 - API Gateway and Resilience4j | Routing, timeouts, retries, circuit breakers | REST and microservices | Protect quote and payment calls | Handle failures without cascading outages |
| 21 - Docker and Docker Compose | Images, containers, networks, local orchestration | Backend services and databases | Run a repeatable local environment | Package and operate the learning system |
| 22 - Angular Frontend Integration | Components, forms, routing, HTTP integration | REST API basics and TypeScript | Quote and claims user journeys | Connect a web UI to backend contracts |
| 23 - End-to-End Application Integration | Functional flows, observability, deployment, final verification | Prior phases | Customer-to-payment lifecycle | Deliver and explain an end-to-end system |

## Interview preparation priorities

1. Build fluency in Core Java, object identity, collections, and Java 8 streams before relying on framework abstractions.
2. Practice explaining complexity, tie handling, null/empty input, ordering, and mutation for every coding exercise.
3. Relate design choices to insurance workflows such as quote creation, policy renewal, claims review, and payment reconciliation.
4. For senior-level discussions, articulate failure handling, idempotency, data consistency, security, and operational trade-offs.
5. Move to later framework phases only after the underlying language and design concepts are clear.
