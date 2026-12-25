package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Collectors
 *
 * DEFINITION:
 * Collectors provide mutable reduction operations for collecting stream results.
 *
 * REAL-TIME SCENARIO:
 * Produce a summary count and a list of policies for an operations report.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Collectors and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Collectors.
 *
 * HANDS-ON PROBLEMS:
 * - Create an insurance-focused example that demonstrates Collectors.
 * - Document the expected result and an empty-input behavior.
 */
public class CollectorsDemo {
    public static void main(String[] args) {
        System.out.println("Collectors practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: Create an insurance-focused example that demonstrates Collectors.

        // TODO: Document the expected result and an empty-input behavior.
    }
}
