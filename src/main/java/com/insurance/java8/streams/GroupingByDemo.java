package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Claim;
import com.insurance.model.Customer;
import com.insurance.model.Policy;

import java.util.List;

/*
 * TOPIC:
 * Collectors.groupingBy()
 *
 * DEFINITION:
 * groupingBy() groups stream elements by a classifier into a map of groups.
 *
 * REAL-TIME SCENARIO:
 * Summarize customers, policies, and claims by business category.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Collectors.groupingBy() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Collectors.groupingBy().
 *
 * HANDS-ON PROBLEMS:
 * - 15. Calculate average premium by policy type.
 * - 16. Group customers by city.
 * - 17. Group policies by policy type.
 * - 18. Group claims by claim status.
 */
public class GroupingByDemo {
    public static void main(String[] args) {
        System.out.println("Collectors.groupingBy() practice - complete the exercises below.");

        List<Customer> customers = InsuranceDataProvider.getCustomers();
        List<Policy> policies = InsuranceDataProvider.getPolicies();
        List<Claim> claims = InsuranceDataProvider.getClaims();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 15. Calculate average premium by policy type.

        // TODO: 16. Group customers by city.

        // TODO: 17. Group policies by policy type.

        // TODO: 18. Group claims by claim status.
    }
}
