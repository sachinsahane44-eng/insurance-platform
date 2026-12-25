package com.insurance.data;

import com.insurance.enums.ClaimStatus;
import com.insurance.enums.PaymentStatus;
import com.insurance.enums.PolicyStatus;
import com.insurance.enums.PolicyType;
import com.insurance.enums.QuoteStatus;
import com.insurance.model.Claim;
import com.insurance.model.Customer;
import com.insurance.model.Payment;
import com.insurance.model.Policy;
import com.insurance.model.Quote;

import java.time.LocalDate;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class DataVerificationDemo {
    public static void main(String[] args) {
        List<Customer> customers = InsuranceDataProvider.getCustomers();
        List<Policy> policies = InsuranceDataProvider.getPolicies();
        List<Claim> claims = InsuranceDataProvider.getClaims();
        List<Payment> payments = InsuranceDataProvider.getPayments();
        List<Quote> quotes = InsuranceDataProvider.getQuotes();

        requireCount(customers.size(), 20, "customers");
        requireCount(policies.size(), 40, "policies");
        requireCount(claims.size(), 25, "claims");
        requireCount(payments.size(), 30, "payments");
        requireCount(quotes.size(), 20, "quotes");

        Set<Long> customerIds = new HashSet<Long>();
        Set<Long> policyIds = new HashSet<Long>();
        Set<Long> claimIds = new HashSet<Long>();
        Set<Long> paymentIds = new HashSet<Long>();
        Set<Long> quoteIds = new HashSet<Long>();
        Set<String> cities = new HashSet<String>();
        Set<PolicyType> policyTypes = EnumSet.noneOf(PolicyType.class);
        Set<PolicyStatus> policyStatuses = EnumSet.noneOf(PolicyStatus.class);
        Set<ClaimStatus> claimStatuses = EnumSet.noneOf(ClaimStatus.class);
        Set<PaymentStatus> paymentStatuses = EnumSet.noneOf(PaymentStatus.class);
        Set<QuoteStatus> quoteStatuses = EnumSet.noneOf(QuoteStatus.class);
        Map<Long, Integer> policiesPerCustomer = new HashMap<Long, Integer>();
        Map<Long, Integer> claimsPerPolicy = new HashMap<Long, Integer>();
        Set<String> premiumAmounts = new HashSet<String>();
        boolean hasDuplicatePremium = false;

        for (Customer customer : customers) {
            require(customerIds.add(customer.getCustomerId()), "duplicate customer ID");
            cities.add(customer.getCity());
        }
        for (Policy policy : policies) {
            require(policyIds.add(policy.getPolicyId()), "duplicate policy ID");
            require(customerIds.contains(policy.getCustomerId()), "policy has unknown customer");
            policyTypes.add(policy.getPolicyType());
            policyStatuses.add(policy.getStatus());
            policiesPerCustomer.put(policy.getCustomerId(),
                    policiesPerCustomer.containsKey(policy.getCustomerId())
                            ? policiesPerCustomer.get(policy.getCustomerId()) + 1 : 1);
            hasDuplicatePremium |= !premiumAmounts.add(policy.getPremiumAmount().toPlainString());

            if (policy.getStatus() == PolicyStatus.ACTIVE) {
                require(!policy.getStartDate().isAfter(InsuranceDataProvider.REFERENCE_DATE)
                        && policy.getEndDate().isAfter(InsuranceDataProvider.REFERENCE_DATE),
                        "active policy dates conflict with the reference date");
            } else if (policy.getStatus() == PolicyStatus.EXPIRED
                    || policy.getStatus() == PolicyStatus.LAPSED) {
                require(policy.getEndDate().isBefore(InsuranceDataProvider.REFERENCE_DATE),
                        "expired or lapsed policy end date is not in the past");
            } else if (policy.getStatus() == PolicyStatus.PENDING) {
                require(policy.getStartDate().isAfter(InsuranceDataProvider.REFERENCE_DATE),
                        "pending policy start date is not in the future");
            }
        }
        for (Claim claim : claims) {
            require(claimIds.add(claim.getClaimId()), "duplicate claim ID");
            require(policyIds.contains(claim.getPolicyId()), "claim has unknown policy");
            claimStatuses.add(claim.getStatus());
            claimsPerPolicy.put(claim.getPolicyId(),
                    claimsPerPolicy.containsKey(claim.getPolicyId())
                            ? claimsPerPolicy.get(claim.getPolicyId()) + 1 : 1);
            require(!claim.getClaimDate().isAfter(InsuranceDataProvider.REFERENCE_DATE),
                    "claim date is after the reference date");
            if (claim.getStatus() == ClaimStatus.REJECTED) {
                require(claim.getRejectionReason() != null, "rejected claim has no reason");
            } else {
                require(claim.getRejectionReason() == null,
                        "non-rejected claim has a rejection reason");
            }
        }
        for (Payment payment : payments) {
            require(paymentIds.add(payment.getPaymentId()), "duplicate payment ID");
            require(policyIds.contains(payment.getPolicyId()), "payment has unknown policy");
            paymentStatuses.add(payment.getStatus());
            require(!payment.getPaymentDate().isAfter(InsuranceDataProvider.REFERENCE_DATE),
                    "payment date is after the reference date");
            require((payment.getStatus() == PaymentStatus.PENDING)
                            == (payment.getTransactionReference() == null),
                    "payment transaction reference is inconsistent with its status");
        }
        for (Quote quote : quotes) {
            require(quoteIds.add(quote.getQuoteId()), "duplicate quote ID");
            require(customerIds.contains(quote.getCustomerId()), "quote has unknown customer");
            quoteStatuses.add(quote.getStatus());
            require(!quote.getCreatedDate().isAfter(InsuranceDataProvider.REFERENCE_DATE),
                    "quote creation date is after the reference date");
            require(!quote.getExpiryDate().isBefore(quote.getCreatedDate()),
                    "quote expiry date precedes its creation date");
            if (quote.getStatus() == QuoteStatus.EXPIRED) {
                require(quote.getExpiryDate().isBefore(InsuranceDataProvider.REFERENCE_DATE),
                        "expired quote has not expired by the reference date");
            }
        }

        require(cities.contains("Pune") && cities.contains("Mumbai")
                        && cities.contains("Bengaluru") && cities.contains("Hyderabad")
                        && cities.contains("Chennai") && cities.contains("Nagpur")
                        && cities.contains("Delhi") && cities.contains("Nashik"),
                "one or more required cities are missing");
        require(policyTypes.size() == PolicyType.values().length, "policy type coverage is incomplete");
        require(policyStatuses.size() == PolicyStatus.values().length, "policy status coverage is incomplete");
        require(claimStatuses.size() == ClaimStatus.values().length, "claim status coverage is incomplete");
        require(paymentStatuses.size() == PaymentStatus.values().length, "payment status coverage is incomplete");
        require(quoteStatuses.size() == QuoteStatus.values().length, "quote status coverage is incomplete");
        require(policiesPerCustomer.size() < customers.size(),
                "sample data has no customers without policies");
        require(policiesPerCustomer.containsValue(2) || policiesPerCustomer.containsValue(3)
                        || policiesPerCustomer.containsValue(4),
                "sample data has no customer with multiple policies");
        require(claimsPerPolicy.containsValue(2), "sample data has no policy with multiple claims");
        require(claimsPerPolicy.size() < policies.size(), "sample data has no policy without claims");
        require(hasDuplicatePremium, "sample data has no duplicate premium amounts");
        require(LocalDate.of(2025, 1, 1).equals(InsuranceDataProvider.REFERENCE_DATE),
                "unexpected dataset reference date");

        verifyCustomerIdentity();

        require(customers != InsuranceDataProvider.getCustomers()
                && customers.get(0) != InsuranceDataProvider.getCustomers().get(0),
                "customers are shared between calls");
        require(policies != InsuranceDataProvider.getPolicies()
                && policies.get(0) != InsuranceDataProvider.getPolicies().get(0),
                "policies are shared between calls");
        require(claims != InsuranceDataProvider.getClaims()
                && claims.get(0) != InsuranceDataProvider.getClaims().get(0),
                "claims are shared between calls");
        require(payments != InsuranceDataProvider.getPayments()
                && payments.get(0) != InsuranceDataProvider.getPayments().get(0),
                "payments are shared between calls");
        require(quotes != InsuranceDataProvider.getQuotes()
                && quotes.get(0) != InsuranceDataProvider.getQuotes().get(0),
                "quotes are shared between calls");

        customers.get(0).setCustomerName("Exercise-only change");
        require(!"Exercise-only change".equals(
                InsuranceDataProvider.getCustomers().get(0).getCustomerName()),
                "provider objects are shared between calls");

        System.out.println("Data verification passed: counts, unique IDs, relationships, and fresh objects.");
    }

    private static void verifyCustomerIdentity() {
        Customer first = new Customer();
        Customer second = new Customer();
        require(!first.equals(second), "customers with null IDs compare equal");
        int originalHashCode = first.hashCode();
        first.setCustomerId(900L);
        second.setCustomerId(900L);
        require(first.equals(second), "customers with the same ID do not compare equal");
        require(first.hashCode() == originalHashCode, "customer hash code changed when ID was assigned");
        try {
            first.setCustomerId(901L);
            throw new IllegalStateException("initialized customer ID was mutable");
        } catch (IllegalStateException expected) {
            require("customerId cannot be changed after initialization".equals(expected.getMessage()),
                    "unexpected customer ID mutation failure");
        }
    }

    private static void requireCount(int actual, int expected, String name) {
        require(actual == expected, "unexpected " + name + " count: " + actual);
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new IllegalStateException(message);
        }
    }
}
