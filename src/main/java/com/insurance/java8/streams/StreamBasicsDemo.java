package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Stream Basics
 *
 * DEFINITION:
 * A Stream describes a pipeline of operations over a data source and does not store the data itself.
 *
 * REAL-TIME SCENARIO:
 * Count active policies in a portfolio without changing the source collection.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream Basics and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream Basics.
 *
 * HANDS-ON PROBLEMS:
 * - 10. Count active policies.
 * - Summarize the result as a numeric count; return zero for an empty input.
 */
public class StreamBasicsDemo {
    public static void main(String[] args) {
        System.out.println("Stream Basics practice - complete the exercises below.");

        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 10. Count active policies.

        // TODO: Summarize the result as a numeric count; return zero for an empty input.
    }
}
