# Insurance Platform

An incremental Java learning project built around fictional insurance business data. It starts as a Java practice application and is intended to grow into a full-stack insurance platform only in later learning phases.

## Business domain

The sample domain includes customers, insurance policies, claims, payments, and quotes. `InsuranceDataProvider` supplies deterministic, reusable data for Java fundamentals and interview exercises. It uses fictional Indian customer records and a fixed reference date (`2025-01-01`).

## Technology stack

- JDK 21 for local development
- Maven
- Java source/API compatibility: Java 8 (`maven.compiler.release=8`)
- UTF-8 source encoding
- No external runtime or framework dependencies

## Current project structure

```text
src/main/java/com/insurance/
  InsuranceApplication.java
  model/                 Insurance domain models
  enums/                 Domain status and type enums
  data/                  Deterministic sample data and verification
  fundamentals/          Core Java practice
  oops/                  Object-oriented programming practice
  strings/               String practice
  collections/            Collections practice
  java8/                  Lambdas, functional interfaces, streams, Optional,
                          date/time, and interface-method practice
  exception/              Exception practice and domain exceptions
  multithreading/         Concurrency practice
  solid/                  SOLID-principle practice
  designpatterns/         Runnable pattern demonstrations
  coding/                 Number, string, array, collection, and interview problems
  util/                   Small reusable insurance utilities
src/main/resources/        Reserved for application resources
src/test/java/com/insurance/
docs/                     Learning and interview documentation
```

The pre-existing IntelliJ starter file `src/Main.java` is preserved outside Maven's standard source root.

## Prerequisites

- JDK 21 installed and selected for the project in IntelliJ IDEA
- Maven 3.8 or newer available from the terminal or IntelliJ Maven tool window

## IntelliJ IDEA setup

1. Open the repository root as the project; do not create a nested project.
2. Set the project SDK to JDK 21.
3. Import or reload the root `pom.xml` as a Maven project.
4. Confirm Maven resolves `maven.compiler.release` as 8. The local JDK remains 21; Maven compiles application code to Java 8 compatibility.
5. To practice, open any class under `src/main/java`, then use the gutter run icon or **Run** action on its `main` method.

## Run and build

Run the application after compilation:

```text
mvn compile
java -cp target/classes com.insurance.InsuranceApplication
```

Run a data-integrity check:

```text
java -cp target/classes com.insurance.data.DataVerificationDemo
```

Build commands:

```text
mvn clean compile
mvn test
mvn clean package
```

There are currently no automated unit tests. `DataVerificationDemo` is a runnable verification class, not a JUnit test.

## Current phase

**Phase 01 - Core Java Fundamentals**, with reusable domain objects and initial Java 8 practice skeletons. Practice TODOs are intentionally left for the learner.

## Future development goals 

Follow `docs/LEARNING_ROADMAP.md` for the planned 23 phases. Later goals include Spring Boot REST APIs, persistence, security, independently deployable services, Kafka, Docker, and Angular integration. None of those frameworks or services are part of the current application.
