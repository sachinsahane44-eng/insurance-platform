package com.insurance.java8.streams;

import com.insurance.data.InsuranceDataProvider;
import com.insurance.model.Customer;

import java.util.List;

/*
 * TOPIC:
 * Collectors.toMap()
 *
 * DEFINITION:
 * toMap() collects elements into a map and requires a merge rule when keys can repeat.
 *
 * REAL-TIME SCENARIO:
 * Index customers or policies using a chosen business identifier.
 *
 * INTERVIEW QUESTIONS:
 * 1. Explain Collectors.toMap() and identify the applicable Java functional interface or operation.
 * 2. Describe ordering, laziness, side effects, or empty-input behavior relevant to Collectors.toMap().
 *
 * HANDS-ON PROBLEMS:
 * - 20. Convert a list of customers into a map.
 */
public class ToMapDemo {
    public static void main(String[] args) {
        System.out.println("Collectors.toMap() practice - complete the exercises below.");

        List<Customer> customers = InsuranceDataProvider.getCustomers();

        // Sample input: the deterministic collections returned above.
        // Expected output: define the required result shape for each exercise.

        // TODO: 20. Convert a list of customers into a map.
    }
}
