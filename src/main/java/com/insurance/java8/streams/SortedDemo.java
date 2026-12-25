package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Customer;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Stream sorted()
 *
 * DEFINITION:
 * sorted() orders stream elements using natural ordering or a supplied comparator.
 *
 * REAL-TIME SCENARIO:
 * Sort customers by age and policies by premium amount.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream sorted() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream sorted().
 *
 * HANDS-ON PROBLEMS:
 * - 8. Sort customers by age.
 * - 9. Sort policies by premium amount.
 */
public class SortedDemo {
    public static void main(String[] args) {
        System.out.println("Stream sorted() practice - complete the exercises below.");

        List<Customer> customers = InsuranceDataProvider.getCustomers();
        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 8. Sort customers by age.

        // TODO: 9. Sort policies by premium amount.
    }
}
