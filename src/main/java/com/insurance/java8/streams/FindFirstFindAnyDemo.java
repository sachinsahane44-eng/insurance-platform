package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * findFirst() and findAny()
 *
 * DEFINITION:
 * findFirst() returns the first encountered element, while findAny() may return any matching element.
 *
 * REAL-TIME SCENARIO:
 * Locate a policy meeting an underwriting criterion.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain findFirst() and findAny() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to findFirst() and findAny().
 *
 * HANDS-ON PROBLEMS:
 * - Create an insurance-focused example that demonstrates findFirst() and findAny().
 * - Document the expected result and an empty-input behavior.
 */
public class FindFirstFindAnyDemo {
    public static void main(String[] args) {
        System.out.println("findFirst() and findAny() practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: Create an insurance-focused example that demonstrates findFirst() and findAny().

        // TODO: Document the expected result and an empty-input behavior.
    }
}
