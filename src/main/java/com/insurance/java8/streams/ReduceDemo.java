package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Stream reduce()
 *
 * DEFINITION:
 * reduce() combines stream elements into a single result using an associative accumulation operation.
 *
 * REAL-TIME SCENARIO:
 * Calculate total policy premium without mutating the source data.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream reduce() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream reduce().
 *
 * HANDS-ON PROBLEMS:
 * - 14. Calculate the total premium amount.
 */
public class ReduceDemo {
    public static void main(String[] args) {
        System.out.println("Stream reduce() practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 14. Calculate the total premium amount.
    }
}
