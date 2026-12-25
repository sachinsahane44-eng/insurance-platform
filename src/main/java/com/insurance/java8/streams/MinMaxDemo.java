package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Stream min() and max()
 *
 * DEFINITION:
 * min() and max() find an extreme element using a comparator and return an Optional.
 *
 * REAL-TIME SCENARIO:
 * Find high-premium policies and distinct premium ranks.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream min() and max() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream min() and max().
 *
 * HANDS-ON PROBLEMS:
 * - 11. Find the highest premium policy.
 * - 12. Find the second-highest distinct premium.
 * - 13. Find the third-highest distinct premium.
 */
public class MinMaxDemo {
    public static void main(String[] args) {
        System.out.println("Stream min() and max() practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 11. Find the highest premium policy.

        // TODO: 12. Find the second-highest distinct premium.

        // TODO: 13. Find the third-highest distinct premium.
    }
}
