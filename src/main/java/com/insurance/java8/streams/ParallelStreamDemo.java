package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Parallel Streams
 *
 * DEFINITION:
 * A parallel stream can process independent pipeline elements using multiple workers.
 *
 * REAL-TIME SCENARIO:
 * Compare a read-only portfolio aggregation with sequential processing.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Parallel Streams and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Parallel Streams.
 *
 * HANDS-ON PROBLEMS:
 * - Create an insurance-focused example that demonstrates Parallel Streams.
 * - Document the expected result and an empty-input behavior.
 */
public class ParallelStreamDemo {
    public static void main(String[] args) {
        System.out.println("Parallel Streams practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: Create an insurance-focused example that demonstrates Parallel Streams.

        // TODO: Document the expected result and an empty-input behavior.
    }
}
