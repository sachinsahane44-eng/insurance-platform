package com.insurance.model;

import com.insurance.enums.PolicyType;
import com.insurance.enums.QuoteStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Quote {
    private Long quoteId;
    private String quoteNumber;
    private Long customerId;
    private PolicyType policyType;
    private BigDecimal estimatedPremium;
    private BigDecimal coverageAmount;
    private QuoteStatus status;
    private LocalDate createdDate;
    private LocalDate expiryDate;

    public Quote() {
    }

    public Quote(Long quoteId, String quoteNumber, Long customerId, PolicyType policyType,
                 BigDecimal estimatedPremium, BigDecimal coverageAmount, QuoteStatus status,
                 LocalDate createdDate, LocalDate expiryDate) {
        this.quoteId = quoteId;
        this.quoteNumber = quoteNumber;
        this.customerId = customerId;
        this.policyType = policyType;
        this.estimatedPremium = estimatedPremium;
        this.coverageAmount = coverageAmount;
        this.status = status;
        this.createdDate = createdDate;
        this.expiryDate = expiryDate;
    }

    public Long getQuoteId() {
        return quoteId;
    }

    public void setQuoteId(Long quoteId) {
        if (this.quoteId != null && !Objects.equals(this.quoteId, quoteId)) {
            throw new IllegalStateException("quoteId cannot be changed after initialization");
        }
        this.quoteId = quoteId;
    }

    public String getQuoteNumber() {
        return quoteNumber;
    }

    public void setQuoteNumber(String quoteNumber) {
        this.quoteNumber = quoteNumber;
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

    public BigDecimal getEstimatedPremium() {
        return estimatedPremium;
    }

    public void setEstimatedPremium(BigDecimal estimatedPremium) {
        this.estimatedPremium = estimatedPremium;
    }

    public BigDecimal getCoverageAmount() {
        return coverageAmount;
    }

    public void setCoverageAmount(BigDecimal coverageAmount) {
        this.coverageAmount = coverageAmount;
    }

    public QuoteStatus getStatus() {
        return status;
    }

    public void setStatus(QuoteStatus status) {
        this.status = status;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }

    @Override
    public String toString() {
        return "Quote{quoteId=" + quoteId + ", quoteNumber='" + quoteNumber + "', customerId="
                + customerId + ", policyType=" + policyType + ", estimatedPremium="
                + estimatedPremium + ", coverageAmount=" + coverageAmount + ", status="
                + status + ", createdDate=" + createdDate + ", expiryDate=" + expiryDate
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
        Quote quote = (Quote) other;
        return quoteId != null && Objects.equals(quoteId, quote.quoteId);
    }

    @Override
    public int hashCode() {
        return Quote.class.hashCode();
    }
}
