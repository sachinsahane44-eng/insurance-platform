package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Stream flatMap()
 *
 * DEFINITION:
 * flatMap() maps each element to a stream and flattens the resulting streams.
 *
 * REAL-TIME SCENARIO:
 * Flatten policy collections grouped under multiple customers.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream flatMap() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream flatMap().
 *
 * HANDS-ON PROBLEMS:
 * - Create an insurance-focused example that demonstrates Stream flatMap().
 * - Document the expected result and an empty-input behavior.
 */
public class FlatMapDemo {
    public static void main(String[] args) {
        System.out.println("Stream flatMap() practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: Create an insurance-focused example that demonstrates Stream flatMap().

        // TODO: Document the expected result and an empty-input behavior.
    }
}
