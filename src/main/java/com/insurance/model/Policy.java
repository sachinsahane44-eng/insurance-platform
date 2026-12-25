package com.insurance.model;

import com.insurance.enums.PolicyStatus;
import com.insurance.enums.PolicyType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Policy {
    private Long policyId;
    private String policyNumber;
    private Long customerId;
    private PolicyType policyType;
    private BigDecimal premiumAmount;
    private BigDecimal coverageAmount;
    private PolicyStatus status;
    private LocalDate startDate;
    private LocalDate endDate;

    public Policy() {
    }

    public Policy(Long policyId, String policyNumber, Long customerId, PolicyType policyType,
                  BigDecimal premiumAmount, BigDecimal coverageAmount, PolicyStatus status,
                  LocalDate startDate, LocalDate endDate) {
        this.policyId = policyId;
        this.policyNumber = policyNumber;
        this.customerId = customerId;
        this.policyType = policyType;
        this.premiumAmount = premiumAmount;
        this.coverageAmount = coverageAmount;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public Long getPolicyId() {
        return policyId;
    }

    public void setPolicyId(Long policyId) {
        if (this.policyId != null && !Objects.equals(this.policyId, policyId)) {
            throw new IllegalStateException("policyId cannot be changed after initialization");
        }
        this.policyId = policyId;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public PolicyType getPolicyType() {
        return policyType;
    }

    public void setPolicyType(PolicyType policyType) {
        this.policyType = policyType;
    }

    public BigDecimal getPremiumAmount() {
        return premiumAmount;
    }

    public void setPremiumAmount(BigDecimal premiumAmount) {
        this.premiumAmount = premiumAmount;
    }

    public BigDecimal getCoverageAmount() {
        return coverageAmount;
    }

    public void setCoverageAmount(BigDecimal coverageAmount) {
        this.coverageAmount = coverageAmount;
    }

    public PolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyStatus status) {
        this.status = status;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "Policy{policyId=" + policyId + ", policyNumber='" + policyNumber
                + "', customerId=" + customerId + ", policyType=" + policyType
                + ", premiumAmount=" + premiumAmount + ", coverageAmount=" + coverageAmount
                + ", status=" + status + ", startDate=" + startDate + ", endDate=" + endDate
                + '}';
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Policy policy = (Policy) other;
        return policyId != null && Objects.equals(policyId, policy.policyId);
    }

    @Override
    public int hashCode() {
        return Policy.class.hashCode();
    }
}
