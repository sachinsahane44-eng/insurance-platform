package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Collectors.joining()
 *
 * DEFINITION:
 * joining() concatenates character data with optional delimiters and prefix or suffix.
 *
 * REAL-TIME SCENARIO:
 * Format selected policy numbers for a review summary.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Collectors.joining() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Collectors.joining().
 *
 * HANDS-ON PROBLEMS:
 * - Create an insurance-focused example that demonstrates Collectors.joining().
 * - Document the expected result and an empty-input behavior.
 */
public class JoiningDemo {
    public static void main(String[] args) {
        System.out.println("Collectors.joining() practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: Create an insurance-focused example that demonstrates Collectors.joining().

        // TODO: Document the expected result and an empty-input behavior.
    }
}
