# Insurance Platform Implementation Plan

## Inspection findings

- The repository currently has no `pom.xml`, `README.md`, `docs/`, Maven source layout, or Java test sources.
- The only Java source is `src/Main.java`, a default-package IntelliJ starter program. It is user-written and will be preserved unchanged.
- IntelliJ project metadata targets JDK 21 and uses `src` as its source root. No global IDE settings will be changed.
- `.gitignore` currently covers several IDE and OS files, but not all requested Maven/build and environment artifacts.
- The working tree reports existing staged additions for the starter files and IntelliJ metadata. These will not be reset, unstaged, or overwritten.
- No existing Maven or Java implementation configuration was found to adapt; the Maven project structure will be added alongside the existing starter source.

## Proposed implementation

1. **Batch 1 — Maven, domain models, enums:** Add a single root `pom.xml` configured for Java 8 bytecode/API compatibility with JDK 21 (`maven.compiler.release=8`, UTF-8, Maven Compiler Plugin 3.13.0); add the five insurance models and required enums under `src/main/java/com/insurance`. Models will use `BigDecimal` string values and `LocalDate`, stable non-null identifiers for equality, null-ID-safe equality, and identifiers that can only be assigned once.
2. **Batch 2 — data and runnable verification:** Add deterministic `InsuranceDataProvider` data with the requested counts, relationships, dates, and status variety. Validate relationship and count constraints; add `InsuranceApplication` unless a conflicting class is found (none was found during inspection), and run it to verify displayed counts.
3. **Batch 3 — fundamentals through collections:** Add independently runnable, topic-specific practice skeletons for fundamentals, OOP, strings, and collections. Include explanations, insurance scenarios, interview prompts, sample I/O where useful, and TODOs without completed exercise logic.
4. **Batch 4 — Java 8 practice:** Add the requested lambda, functional-interface, Stream, Optional, date/time, and interface-default/static-method skeletons, including all 40 Java 8 insurance problem statements across relevant classes.
5. **Batch 5 — later Java practice topics:** Add exception, multithreading, SOLID, design-pattern demo, and coding-problem skeletons. Keep examples non-blocking and do not implement requested coding solutions.
6. **Batch 6 — docs and final verification:** Add the five requested documentation files, update `.gitignore` without hiding source or documentation, and document the proposed future architecture without creating microservices. Run the requested Maven compile, test, and package commands and application/data verification; report actual test counts and any limitations.

## Implementation safeguards

- Do not create a nested Maven project, add external dependencies, or implement future frameworks/services.
- Preserve `src/Main.java` and existing IDE configuration; add new Maven sources under the requested standard package paths.
- Use only Java 8-compatible syntax and APIs in application code.
- Give each practice/demo class its own `main` and educational TODOs; keep models, enums, utilities, and custom exceptions free of unnecessary entry points.
- After each approved batch, update this plan and compile where applicable. Stop and report errors before moving to the next batch.
- Do not modify files outside this repository, initialize another Git repository, commit, push, or publish.

## Progress

- **Batch 1 — complete:** Added the root Maven configuration, five domain models, and five enums. `mvn -q -DskipTests compile` succeeded.
- **Batch 2 — complete:** Added deterministic sample data, `InsuranceApplication`, and `DataVerificationDemo`. A clean Maven compile succeeded; verification confirmed the required counts, unique IDs, valid customer/policy relationships, and fresh provider objects. The application printed 20 customers, 40 policies, 25 claims, 30 payments, and 20 quotes.
- **Batch 3 — complete:** Added 42 independently runnable skeletons covering fundamentals, OOP, strings, and collections. `mvn -q -DskipTests compile` succeeded.
- **Batch 4 — complete:** Added 36 Java 8 skeletons across lambdas, functional interfaces, streams, Optional, date/time, and interface methods. All 40 specified insurance Stream problems are assigned to TODO sections. `mvn -q -DskipTests compile` succeeded.
- **Batch 5 — complete:** Added 31 exception/concurrency/SOLID/design-pattern demos, two domain exceptions, and 35 coding-problem skeletons. The first compile caught invalid package separators in the generated nested design-pattern packages; those declarations were corrected and `mvn -q -DskipTests compile` then succeeded.
- **Batch 6 — complete:** Added the requested README and five documentation files, completed `.gitignore`, added the requested utility and standard resource/test package placeholders, and documented the future architecture.
- **Final verification:** `mvn clean compile`, `mvn test`, and `mvn clean package` succeeded. Maven discovered no automated tests (0 executed). The data verifier confirmed all required counts, unique IDs, valid relationships, status/type coverage, fixed-date consistency, and fresh objects. The application printed the required dynamic counts. All 146 classes with `main` methods launched successfully. Source package paths matched declarations; compilation produced Java 8 class-file version 52; static checks found no Java 9+ syntax/APIs or unused imports.
- **Deliverables:** 170 newly created files (including this plan), 160 Java class declarations in Maven's main source tree, 146 executable entry points (144 practice skeletons plus application and data verifier), and 75 coding catalog rows (73 specifically enumerated problems plus two supplemental prompts).

## Approval gate

Implementation completed with user approval. The existing `src/Main.java` and staged IntelliJ starter files remain unchanged.
