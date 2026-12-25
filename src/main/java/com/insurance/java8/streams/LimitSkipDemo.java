package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Stream limit() and skip()
 *
 * DEFINITION:
 * limit() truncates a stream and skip() discards its first n elements.
 *
 * REAL-TIME SCENARIO:
 * Page a premium-ordered policy report.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream limit() and skip() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream limit() and skip().
 *
 * HANDS-ON PROBLEMS:
 * - Create an insurance-focused example that demonstrates Stream limit() and skip().
 * - Document the expected result and an empty-input behavior.
 */
public class LimitSkipDemo {
    public static void main(String[] args) {
        System.out.println("Stream limit() and skip() practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: Create an insurance-focused example that demonstrates Stream limit() and skip().

        // TODO: Document the expected result and an empty-input behavior.
    }
}
