# Interview Questions

Questions are intentionally provided without answers. Use the model and practice classes to prepare concise explanations and examples.

## Basic

### Core Java

1. What is the difference between a primitive value and a reference value?
2. What is the difference between `==` and `equals()`?
3. Why are Java `String` objects immutable?
4. What is the difference between method overloading and method overriding?
5. What does pass-by-value mean in Java?
6. When would you use a constructor?
7. What are the access levels available in Java?
8. What is the difference between an array and an `ArrayList`?
9. What is the purpose of `equals()` and `hashCode()`?
10. What is the difference between checked and unchecked exceptions?

### Java 8

1. What is a functional interface?
2. What is a lambda expression?
3. What is the difference between an intermediate and terminal stream operation?
4. What does `filter()` do?
5. What does `map()` do?
6. What problem does `Optional` help represent?
7. What is the difference between `LocalDate` and `LocalDateTime`?

## Intermediate

### Core Java and collections

1. How do `HashMap` and `TreeMap` differ in ordering and lookup behavior?
2. How do `HashSet` and `LinkedHashSet` differ?
3. What happens when two unequal keys have the same hash code?
4. How should a mutable domain object be used as a map key?
5. What is a fail-fast iterator, and what does it not guarantee?
6. How do `Comparable` and `Comparator` differ?
7. When would composition be preferable to inheritance?
8. How do shallow and deep copies differ?

### Java 8

1. How do `Predicate`, `Function`, `Consumer`, and `Supplier` differ?
2. How does `flatMap()` differ from `map()`?
3. How do `reduce()` and `collect()` differ?
4. What happens when `Collectors.toMap()` receives duplicate keys?
5. How do `groupingBy()` and `partitioningBy()` differ?
6. When is a parallel stream inappropriate?
7. How do `findFirst()` and `findAny()` differ?
8. How would you make a stream pipeline deterministic when ties occur?

## Advanced

### Core Java and JVM

1. Explain the `equals()`/`hashCode()` contract and its effect on hashed collections.
2. What are the consequences of changing an object's equality fields after inserting it into a `HashMap`?
3. How does class initialization differ for static and instance members?
4. How would you design a safely immutable object with nested mutable inputs?
5. What are the trade-offs between fail-fast behavior and concurrent collection iteration?

### Java 8 and concurrency

1. How would you find the second-highest distinct premium without relying on encounter order?
2. How would you aggregate successful payment amounts by customer city without multiplying totals in a multi-join?
3. What does `volatile` guarantee, and what does it not make atomic?
4. When would you choose `AtomicInteger` versus a lock?
5. How can `CompletableFuture` express dependent and independent work?
6. What conditions are necessary for a parallel stream operation to be safe?
7. How do `Period` and `Duration` differ?

## Scenario-based

1. A policy has a premium change after enrollment. How would you design equality and hash behavior for that policy?
2. A claim is submitted twice because a client retries a request. Which business and technical safeguards would you consider?
3. A customer has several policies and multiple payments per policy. How would you calculate successful collections by city without double-counting?
4. A payment provider is intermittently slow. What should the calling service do, and what should it avoid?
5. A new insurance product requires a new premium algorithm. Which design principles and patterns could keep existing behavior stable?
6. A claim must be reviewed urgently while preserving fairness for older claims. How would you represent and order the work queue?
7. A customer lookup can return no record. How should that absence be represented across a Java API boundary?
8. A concurrent batch updates claim counts. How would you choose a data structure and validate correctness?

## Tricky and output-based

1. What is printed when two equal string literals and one explicitly constructed string are compared by identity and content?
2. What happens to a `HashMap` lookup if a key's hash-relevant state changes after insertion?
3. What ordering is guaranteed by `HashMap`, `LinkedHashMap`, and `TreeMap`?
4. What does a stream pipeline do before a terminal operation is invoked?
5. What can short-circuiting change about the number of predicate invocations?
6. How can a comparator that violates transitivity affect sorting?
7. Does `volatile count++` make the increment atomic?
8. What does an empty stream return for `allMatch`, `anyMatch`, and `noneMatch`?

## Senior developer-level

1. How would you establish stable identity for a domain model that supports a no-argument constructor and later initialization?
2. How do you decide which rules belong in a domain model, application service, or integration adapter?
3. How would you explain consistency and idempotency requirements for payment and claim workflows?
4. What metrics, logs, and traces would help diagnose a delayed claim decision across services?
5. How would you introduce a breaking API change while protecting existing consumers?
6. How would you review a proposed microservice split when the data has strong cross-aggregate relationships?
7. Which assumptions should accompany a performance comparison between sequential and parallel processing?
8. How would you make a stream-based financial aggregation auditable and resistant to rounding errors?
