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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class InsuranceDataProvider {
    public static final LocalDate REFERENCE_DATE = LocalDate.of(2025, 1, 1);

    private InsuranceDataProvider() {
    }

    public static List<Customer> getCustomers() {
        return new ArrayList<Customer>(Arrays.asList(
                new Customer(1L, "Aarav Kulkarni", 34, "Male", "Pune", "Maharashtra", "aarav.kulkarni@example.com", "9000000001", date("2021-03-12"), true),
                new Customer(2L, "Anaya Deshmukh", 29, "Female", "Mumbai", "Maharashtra", "anaya.deshmukh@example.com", "9000000002", date("2021-06-18"), true),
                new Customer(3L, "Vihaan Rao", 42, "Male", "Bengaluru", "Karnataka", "vihaan.rao@example.com", "9000000003", date("2020-11-02"), true),
                new Customer(4L, "Ira Reddy", 31, "Female", "Hyderabad", "Telangana", "ira.reddy@example.com", "9000000004", date("2022-01-14"), true),
                new Customer(5L, "Aditya Iyer", 47, "Male", "Chennai", "Tamil Nadu", "aditya.iyer@example.com", "9000000005", date("2019-08-20"), true),
                new Customer(6L, "Saanvi Gokhale", 26, "Female", "Nagpur", "Maharashtra", "saanvi.gokhale@example.com", "9000000006", date("2023-04-09"), true),
                new Customer(7L, "Reyansh Mehta", 55, "Male", "Delhi", "Delhi", "reyansh.mehta@example.com", "9000000007", date("2018-02-27"), true),
                new Customer(8L, "Myra Patil", 38, "Female", "Nashik", "Maharashtra", "myra.patil@example.com", "9000000008", date("2020-07-11"), true),
                new Customer(9L, "Kabir Nair", 33, "Male", "Pune", "Maharashtra", "kabir.nair@example.com", "9000000009", date("2022-05-05"), true),
                new Customer(10L, "Aadhya Shah", 24, "Female", "Mumbai", "Maharashtra", "aadhya.shah@example.com", "9000000010", date("2023-09-16"), true),
                new Customer(11L, "Arjun Shetty", 61, "Male", "Bengaluru", "Karnataka", "arjun.shetty@example.com", "9000000011", date("2017-12-03"), false),
                new Customer(12L, "Diya Menon", 45, "Female", "Hyderabad", "Telangana", "diya.menon@example.com", "9000000012", date("2019-10-25"), true),
                new Customer(13L, "Ishaan Joshi", 37, "Male", "Chennai", "Tamil Nadu", "ishaan.joshi@example.com", "9000000013", date("2021-01-30"), true),
                new Customer(14L, "Kiara Bhat", 28, "Female", "Nagpur", "Maharashtra", "kiara.bhat@example.com", "9000000014", date("2022-08-08"), true),
                new Customer(15L, "Dhruv Sinha", 50, "Male", "Delhi", "Delhi", "dhruv.sinha@example.com", "9000000015", date("2018-06-21"), true),
                new Customer(16L, "Pari Kamat", 32, "Female", "Nashik", "Maharashtra", "pari.kamat@example.com", "9000000016", date("2020-02-17"), false),
                new Customer(17L, "Rohan Chawla", 41, "Male", "Pune", "Maharashtra", "rohan.chawla@example.com", "9000000017", date("2019-04-04"), true),
                new Customer(18L, "Tara Pillai", 36, "Female", "Mumbai", "Maharashtra", "tara.pillai@example.com", "9000000018", date("2022-11-19"), true),
                new Customer(19L, "Aarav Kulkarni", 22, "Male", "Pune", "Maharashtra", "aarav.kulkarni.duplicate@example.com", "9000000019", date("2024-01-10"), true),
                new Customer(20L, "Zoya Fernandes", 67, "Female", "Hyderabad", "Telangana", "zoya.fernandes@example.com", "9000000020", date("2016-05-13"), false)
        ));
    }

    public static List<Policy> getPolicies() {
        return new ArrayList<Policy>(Arrays.asList(
                policy(1001, 1, PolicyType.HEALTH, "50000", "1000000", PolicyStatus.ACTIVE, "2024-01-01", "2025-12-31"),
                policy(1002, 1, PolicyType.MOTOR, "25000", "500000", PolicyStatus.ACTIVE, "2024-04-01", "2025-03-31"),
                policy(1003, 1, PolicyType.LIFE, "50000", "5000000", PolicyStatus.ACTIVE, "2023-05-01", "2043-04-30"),
                policy(1004, 1, PolicyType.PROPERTY, "75000", "12000000", PolicyStatus.ACTIVE, "2024-06-01", "2025-05-31"),
                policy(1005, 2, PolicyType.HEALTH, "30000", "750000", PolicyStatus.ACTIVE, "2024-02-01", "2025-01-31"),
                policy(1006, 2, PolicyType.TRAVEL, "5000", "300000", PolicyStatus.EXPIRED, "2023-01-01", "2024-12-31"),
                policy(1007, 2, PolicyType.MOTOR, "25000", "650000", PolicyStatus.ACTIVE, "2024-07-01", "2025-06-30"),
                policy(1008, 2, PolicyType.COMMERCIAL, "150000", "25000000", PolicyStatus.PENDING, "2025-02-01", "2026-01-31"),
                policy(1009, 3, PolicyType.LIFE, "60000", "10000000", PolicyStatus.ACTIVE, "2022-01-01", "2042-12-31"),
                policy(1010, 3, PolicyType.HEALTH, "30000", "1000000", PolicyStatus.ACTIVE, "2024-03-01", "2025-02-28"),
                policy(1011, 4, PolicyType.MOTOR, "18000", "400000", PolicyStatus.CANCELLED, "2023-05-01", "2024-04-30"),
                policy(1012, 4, PolicyType.PROPERTY, "90000", "15000000", PolicyStatus.ACTIVE, "2024-09-01", "2025-08-31"),
                policy(1013, 5, PolicyType.COMMERCIAL, "200000", "40000000", PolicyStatus.ACTIVE, "2023-01-01", "2025-12-31"),
                policy(1014, 5, PolicyType.LIFE, "50000", "8000000", PolicyStatus.LAPSED, "2021-01-01", "2024-06-30"),
                policy(1015, 6, PolicyType.HEALTH, "12000", "300000", PolicyStatus.ACTIVE, "2024-10-01", "2025-09-30"),
                policy(1016, 6, PolicyType.TRAVEL, "8000", "500000", PolicyStatus.ACTIVE, "2024-12-01", "2025-01-31"),
                policy(1017, 7, PolicyType.MOTOR, "40000", "900000", PolicyStatus.ACTIVE, "2024-01-01", "2025-12-31"),
                policy(1018, 7, PolicyType.LIFE, "80000", "15000000", PolicyStatus.ACTIVE, "2022-04-01", "2042-03-31"),
                policy(1019, 8, PolicyType.PROPERTY, "110000", "30000000", PolicyStatus.PENDING, "2025-03-01", "2026-02-28"),
                policy(1020, 8, PolicyType.HEALTH, "22000", "600000", PolicyStatus.ACTIVE, "2024-11-01", "2025-10-31"),
                policy(1021, 9, PolicyType.TRAVEL, "5000", "250000", PolicyStatus.EXPIRED, "2024-06-01", "2024-06-30"),
                policy(1022, 9, PolicyType.MOTOR, "25000", "500000", PolicyStatus.ACTIVE, "2024-08-01", "2025-07-31"),
                policy(1023, 10, PolicyType.HEALTH, "16000", "400000", PolicyStatus.ACTIVE, "2024-05-01", "2025-04-30"),
                policy(1024, 10, PolicyType.LIFE, "30000", "5000000", PolicyStatus.ACTIVE, "2024-05-01", "2044-04-30"),
                policy(1025, 11, PolicyType.COMMERCIAL, "250000", "50000000", PolicyStatus.ACTIVE, "2023-07-01", "2025-06-30"),
                policy(1026, 11, PolicyType.MOTOR, "35000", "800000", PolicyStatus.LAPSED, "2022-01-01", "2024-07-31"),
                policy(1027, 12, PolicyType.HEALTH, "45000", "1500000", PolicyStatus.ACTIVE, "2024-01-01", "2025-12-31"),
                policy(1028, 12, PolicyType.PROPERTY, "125000", "35000000", PolicyStatus.ACTIVE, "2023-09-01", "2025-08-31"),
                policy(1029, 13, PolicyType.TRAVEL, "7000", "400000", PolicyStatus.CANCELLED, "2024-02-01", "2024-02-28"),
                policy(1030, 13, PolicyType.LIFE, "55000", "9000000", PolicyStatus.ACTIVE, "2023-03-01", "2043-02-28"),
                policy(1031, 14, PolicyType.MOTOR, "18000", "450000", PolicyStatus.ACTIVE, "2024-06-01", "2025-05-31"),
                policy(1032, 14, PolicyType.HEALTH, "14000", "350000", PolicyStatus.ACTIVE, "2024-06-01", "2025-05-31"),
                policy(1033, 15, PolicyType.COMMERCIAL, "175000", "28000000", PolicyStatus.ACTIVE, "2024-04-01", "2025-03-31"),
                policy(1034, 15, PolicyType.PROPERTY, "95000", "18000000", PolicyStatus.ACTIVE, "2024-04-01", "2025-03-31"),
                policy(1035, 16, PolicyType.LIFE, "40000", "6000000", PolicyStatus.PENDING, "2025-02-01", "2045-01-31"),
                policy(1036, 16, PolicyType.HEALTH, "22000", "700000", PolicyStatus.ACTIVE, "2024-08-01", "2025-07-31"),
                policy(1037, 17, PolicyType.MOTOR, "27000", "550000", PolicyStatus.ACTIVE, "2024-03-01", "2025-02-28"),
                policy(1038, 17, PolicyType.TRAVEL, "5000", "300000", PolicyStatus.EXPIRED, "2023-03-01", "2024-03-31"),
                policy(1039, 18, PolicyType.HEALTH, "50000", "2000000", PolicyStatus.ACTIVE, "2024-09-01", "2025-08-31"),
                policy(1040, 18, PolicyType.PROPERTY, "140000", "45000000", PolicyStatus.ACTIVE, "2024-09-01", "2025-08-31")
        ));
    }

    public static List<Claim> getClaims() {
        return new ArrayList<Claim>(Arrays.asList(
                claim(2001, 1001, "120000", "100000", ClaimStatus.SETTLED, "2024-02-12", null),
                claim(2002, 1001, "45000", "45000", ClaimStatus.APPROVED, "2024-10-05", null),
                claim(2003, 1002, "80000", "0", ClaimStatus.REJECTED, "2024-08-17", "Required documents were not submitted"),
                claim(2004, 1005, "60000", "0", ClaimStatus.UNDER_REVIEW, "2024-12-12", null),
                claim(2005, 1007, "90000", "0", ClaimStatus.SUBMITTED, "2024-11-03", null),
                claim(2006, 1009, "300000", "250000", ClaimStatus.SETTLED, "2023-06-14", null),
                claim(2007, 1010, "25000", "25000", ClaimStatus.APPROVED, "2024-07-22", null),
                claim(2008, 1012, "500000", "0", ClaimStatus.REJECTED, "2024-10-30", "Loss is outside the covered event"),
                claim(2009, 1013, "1500000", "1200000", ClaimStatus.SETTLED, "2024-01-09", null),
                claim(2010, 1015, "18000", "18000", ClaimStatus.APPROVED, "2024-12-20", null),
                claim(2011, 1017, "75000", "0", ClaimStatus.UNDER_REVIEW, "2024-09-25", null),
                claim(2012, 1018, "200000", "0", ClaimStatus.SUBMITTED, "2024-12-02", null),
                claim(2013, 1020, "32000", "28000", ClaimStatus.SETTLED, "2024-12-15", null),
                claim(2014, 1022, "110000", "0", ClaimStatus.REJECTED, "2024-10-12", "Claim filed outside the reporting period"),
                claim(2015, 1023, "40000", "40000", ClaimStatus.APPROVED, "2024-08-08", null),
                claim(2016, 1025, "2500000", "0", ClaimStatus.UNDER_REVIEW, "2024-11-21", null),
                claim(2017, 1027, "95000", "85000", ClaimStatus.SETTLED, "2024-04-16", null),
                claim(2018, 1028, "700000", "0", ClaimStatus.SUBMITTED, "2024-12-27", null),
                claim(2019, 1030, "180000", "150000", ClaimStatus.SETTLED, "2024-03-19", null),
                claim(2020, 1031, "55000", "55000", ClaimStatus.APPROVED, "2024-07-11", null),
                claim(2021, 1032, "22000", "0", ClaimStatus.REJECTED, "2024-10-02", "Policy exclusion applies"),
                claim(2022, 1033, "950000", "0", ClaimStatus.UNDER_REVIEW, "2024-12-29", null),
                claim(2023, 1034, "325000", "300000", ClaimStatus.SETTLED, "2024-05-23", null),
                claim(2024, 1036, "27000", "27000", ClaimStatus.APPROVED, "2024-09-14", null),
                claim(2025, 1039, "125000", "0", ClaimStatus.SUBMITTED, "2024-12-31", null)
        ));
    }

    public static List<Payment> getPayments() {
        return new ArrayList<Payment>(Arrays.asList(
                payment(3001, 1001, "50000", "UPI", PaymentStatus.SUCCESS, "2024-01-01"),
                payment(3002, 1002, "25000", "CARD", PaymentStatus.SUCCESS, "2024-04-01"),
                payment(3003, 1003, "50000", "NET_BANKING", PaymentStatus.FAILED, "2024-05-01"),
                payment(3004, 1004, "75000", "BANK_TRANSFER", PaymentStatus.SUCCESS, "2024-06-01"),
                payment(3005, 1005, "30000", "UPI", PaymentStatus.SUCCESS, "2024-02-01"),
                payment(3006, 1006, "5000", "CARD", PaymentStatus.REFUNDED, "2023-01-01"),
                payment(3007, 1007, "25000", "UPI", PaymentStatus.SUCCESS, "2024-07-01"),
                payment(3008, 1008, "150000", "NET_BANKING", PaymentStatus.PENDING, "2025-01-01"),
                payment(3009, 1009, "60000", "BANK_TRANSFER", PaymentStatus.SUCCESS, "2022-01-01"),
                payment(3010, 1010, "30000", "UPI", PaymentStatus.SUCCESS, "2024-03-01"),
                payment(3011, 1011, "18000", "CARD", PaymentStatus.FAILED, "2023-05-01"),
                payment(3012, 1012, "90000", "NET_BANKING", PaymentStatus.SUCCESS, "2024-09-01"),
                payment(3013, 1013, "200000", "BANK_TRANSFER", PaymentStatus.SUCCESS, "2023-01-01"),
                payment(3014, 1014, "50000", "UPI", PaymentStatus.REFUNDED, "2021-01-01"),
                payment(3015, 1015, "12000", "UPI", PaymentStatus.SUCCESS, "2024-10-01"),
                payment(3016, 1016, "8000", "CARD", PaymentStatus.PENDING, "2024-12-01"),
                payment(3017, 1017, "40000", "NET_BANKING", PaymentStatus.SUCCESS, "2024-01-01"),
                payment(3018, 1018, "80000", "BANK_TRANSFER", PaymentStatus.SUCCESS, "2022-04-01"),
                payment(3019, 1019, "110000", "UPI", PaymentStatus.FAILED, "2025-01-01"),
                payment(3020, 1020, "22000", "CARD", PaymentStatus.SUCCESS, "2024-11-01"),
                payment(3021, 1021, "5000", "UPI", PaymentStatus.SUCCESS, "2024-06-01"),
                payment(3022, 1022, "25000", "NET_BANKING", PaymentStatus.SUCCESS, "2024-08-01"),
                payment(3023, 1023, "16000", "UPI", PaymentStatus.SUCCESS, "2024-05-01"),
                payment(3024, 1024, "30000", "CARD", PaymentStatus.FAILED, "2024-05-01"),
                payment(3025, 1025, "250000", "BANK_TRANSFER", PaymentStatus.SUCCESS, "2023-07-01"),
                payment(3026, 1027, "45000", "NET_BANKING", PaymentStatus.SUCCESS, "2024-01-01"),
                payment(3027, 1028, "125000", "UPI", PaymentStatus.SUCCESS, "2023-09-01"),
                payment(3028, 1030, "55000", "CARD", PaymentStatus.SUCCESS, "2023-03-01"),
                payment(3029, 1031, "18000", "UPI", PaymentStatus.SUCCESS, "2024-06-01"),
                payment(3030, 1033, "175000", "BANK_TRANSFER", PaymentStatus.SUCCESS, "2024-04-01")
        ));
    }

    public static List<Quote> getQuotes() {
        return new ArrayList<Quote>(Arrays.asList(
                quote(4001, 1, PolicyType.HEALTH, "18000", "500000", QuoteStatus.ACCEPTED, "2024-01-05", "2024-02-04"),
                quote(4002, 2, PolicyType.MOTOR, "24000", "600000", QuoteStatus.SUBMITTED, "2024-12-15", "2025-01-14"),
                quote(4003, 3, PolicyType.LIFE, "52000", "8000000", QuoteStatus.DRAFT, "2024-12-20", "2025-01-19"),
                quote(4004, 4, PolicyType.PROPERTY, "85000", "12000000", QuoteStatus.REJECTED, "2024-11-01", "2024-12-01"),
                quote(4005, 5, PolicyType.COMMERCIAL, "175000", "30000000", QuoteStatus.ACCEPTED, "2024-06-01", "2024-07-01"),
                quote(4006, 6, PolicyType.TRAVEL, "6000", "350000", QuoteStatus.EXPIRED, "2024-08-01", "2024-08-31"),
                quote(4007, 7, PolicyType.HEALTH, "32000", "900000", QuoteStatus.SUBMITTED, "2024-12-01", "2025-01-30"),
                quote(4008, 8, PolicyType.MOTOR, "26000", "550000", QuoteStatus.DRAFT, "2024-12-25", "2025-01-24"),
                quote(4009, 9, PolicyType.LIFE, "45000", "7000000", QuoteStatus.ACCEPTED, "2023-05-02", "2023-06-01"),
                quote(4010, 10, PolicyType.PROPERTY, "95000", "18000000", QuoteStatus.SUBMITTED, "2024-12-10", "2025-01-09"),
                quote(4011, 11, PolicyType.COMMERCIAL, "220000", "42000000", QuoteStatus.EXPIRED, "2024-02-01", "2024-03-02"),
                quote(4012, 12, PolicyType.TRAVEL, "7500", "450000", QuoteStatus.REJECTED, "2024-07-15", "2024-08-14"),
                quote(4013, 13, PolicyType.HEALTH, "27000", "800000", QuoteStatus.ACCEPTED, "2024-04-05", "2024-05-05"),
                quote(4014, 14, PolicyType.MOTOR, "19000", "475000", QuoteStatus.DRAFT, "2024-12-30", "2025-01-29"),
                quote(4015, 15, PolicyType.LIFE, "65000", "11000000", QuoteStatus.SUBMITTED, "2024-11-20", "2025-01-19"),
                quote(4016, 16, PolicyType.PROPERTY, "105000", "24000000", QuoteStatus.EXPIRED, "2024-03-01", "2024-03-31"),
                quote(4017, 17, PolicyType.COMMERCIAL, "130000", "20000000", QuoteStatus.ACCEPTED, "2024-09-10", "2024-10-10"),
                quote(4018, 18, PolicyType.TRAVEL, "5500", "320000", QuoteStatus.SUBMITTED, "2024-12-18", "2025-01-17"),
                quote(4019, 19, PolicyType.HEALTH, "15000", "400000", QuoteStatus.DRAFT, "2024-12-28", "2025-01-27"),
                quote(4020, 20, PolicyType.MOTOR, "21000", "500000", QuoteStatus.EXPIRED, "2024-01-01", "2024-01-31")
        ));
    }

    private static Policy policy(long id, long customerId, PolicyType type, String premium,
                                 String coverage, PolicyStatus status, String start, String end) {
        return new Policy(id, "POL-" + id, customerId, type, amount(premium), amount(coverage),
                status, date(start), date(end));
    }

    private static Claim claim(long id, long policyId, String claimAmount, String approvedAmount,
                               ClaimStatus status, String claimDate, String rejectionReason) {
        return new Claim(id, "CLM-" + id, policyId, amount(claimAmount), amount(approvedAmount),
                status, date(claimDate), rejectionReason);
    }

    private static Payment payment(long id, long policyId, String paymentAmount, String mode,
                                   PaymentStatus status, String paymentDate) {
        String reference = status == PaymentStatus.PENDING ? null : "TXN-" + id;
        return new Payment(id, policyId, amount(paymentAmount), mode, status, date(paymentDate),
                reference);
    }

    private static Quote quote(long id, long customerId, PolicyType type, String premium,
                               String coverage, QuoteStatus status, String created, String expiry) {
        return new Quote(id, "QTE-" + id, customerId, type, amount(premium), amount(coverage),
                status, date(created), date(expiry));
    }

    private static BigDecimal amount(String value) {
        return new BigDecimal(value);
    }

    private static LocalDate date(String value) {
        return LocalDate.parse(value);
    }
}
