package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Customer;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Stream filter()
 *
 * DEFINITION:
 * filter() retains elements that satisfy a predicate and is an intermediate operation.
 *
 * REAL-TIME SCENARIO:
 * Select policies by status, type, or premium threshold.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Stream filter() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Stream filter().
 *
 * HANDS-ON PROBLEMS:
 * - 1. Find all active insurance policies.
 * - 2. Find all expired policies.
 * - 3. Find active health insurance policies.
 * - 4. Find customers above the age of 30.
 */
public class FilterDemo {
    public static void main(String[] args) {
        System.out.println("Stream filter() practice - complete the exercises below.");

        List<Customer> customers = InsuranceDataProvider.getCustomers();
        List<Policy> policies = InsuranceDataProvider.getPolicies();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 1. Find all active insurance policies.

        // TODO: 2. Find all expired policies.

        // TODO: 3. Find active health insurance policies.

        // TODO: 4. Find customers above the age of 30.
    }
}
