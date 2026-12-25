package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Collectors.partitioningBy()
 *
 * DEFINITION:
 * partitioningBy() divides stream elements into the true and false results of a predicate.
 *
 * REAL-TIME SCENARIO:
 * Separate active policies from all other policy statuses.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Collectors.partitioningBy() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Collectors.partitioningBy().
 *
 * HANDS-ON PROBLEMS:
 * - 19. Partition policies into active and non-active.
 */
public class PartitioningByDemo {
    public static void main(String[] args) {
        System.out.println("Collectors.partitioningBy() practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 19. Partition policies into active and non-active.
    }
}
