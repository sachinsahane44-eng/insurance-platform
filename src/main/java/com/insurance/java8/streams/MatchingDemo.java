package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Stream matching operations
 *
 * DEFINITION:
 * allMatch(), anyMatch(), and noneMatch() test predicates and short-circuit when possible.
 *
 * REAL-TIME SCENARIO:
 * Check policy portfolio conditions before a customer service action.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream matching operations and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream matching operations.
 *
 * HANDS-ON PROBLEMS:
 * - Create an insurance-focused example that demonstrates Stream matching operations.
 * - Document the expected result and an empty-input behavior.
 */
public class MatchingDemo {
    public static void main(String[] args) {
        System.out.println("Stream matching operations practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: Create an insurance-focused example that demonstrates Stream matching operations.

        // TODO: Document the expected result and an empty-input behavior.
    }
}
