package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Customer;

import java.util.List;

/*
 * TOPIC:
 * Stream distinct()
 *
 * DEFINITION:
 * distinct() removes duplicate elements according to equals() and hashCode().
 *
 * REAL-TIME SCENARIO:
 * List each customer city once.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream distinct() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream distinct().
 *
 * HANDS-ON PROBLEMS:
 * - 7. Find distinct customer cities.
 */
public class DistinctDemo {
    public static void main(String[] args) {
        System.out.println("Stream distinct() practice - complete the exercises below.");

        List<Customer> customers = InsuranceDataProvider.getCustomers();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 7. Find distinct customer cities.
    }
}
