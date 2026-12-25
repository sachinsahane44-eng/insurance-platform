package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Customer;

import java.util.List;

/*
 * TOPIC:
 * Stream map()
 *
 * DEFINITION:
 * map() transforms each stream element into a value produced by a mapping function.
 *
 * REAL-TIME SCENARIO:
 * Extract and normalize customer names for an export.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream map() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream map().
 *
 * HANDS-ON PROBLEMS:
 * - 5. Extract all customer names.
 * - 6. Convert customer names to uppercase.
 */
public class MapDemo {
    public static void main(String[] args) {
        System.out.println("Stream map() practice - complete the exercises below.");

        List<Customer> customers = InsuranceDataProvider.getCustomers();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 5. Extract all customer names.

        // TODO: 6. Convert customer names to uppercase.
    }
}
