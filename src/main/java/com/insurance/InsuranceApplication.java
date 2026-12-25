package com.insurance;

import com.insurance.data.InsuranceDataProvider;

public class InsuranceApplication {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("       INSURANCE PLATFORM");
        System.out.println("========================================");
        System.out.println();
        System.out.println("Application Status : Running");
        System.out.println("Learning Phase     : Core Java and Java 8");
        System.out.println();
        System.out.println("Customers          : " + InsuranceDataProvider.getCustomers().size());
        System.out.println("Policies           : " + InsuranceDataProvider.getPolicies().size());
        System.out.println("Claims             : " + InsuranceDataProvider.getClaims().size());
        System.out.println("Payments           : " + InsuranceDataProvider.getPayments().size());
        System.out.println("Quotes             : " + InsuranceDataProvider.getQuotes().size());
        System.out.println();
        System.out.println("========================================");
    }
}
