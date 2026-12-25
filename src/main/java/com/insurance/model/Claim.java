package com.insurance.model;

import com.insurance.enums.ClaimStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Claim {
    private Long claimId;
    private String claimNumber;
    private Long policyId;
    private BigDecimal claimAmount;
    private BigDecimal approvedAmount;
    private ClaimStatus status;
    private LocalDate claimDate;
    private String rejectionReason;

    public Claim() {
    }

    public Claim(Long claimId, String claimNumber, Long policyId, BigDecimal claimAmount,
                 BigDecimal approvedAmount, ClaimStatus status, LocalDate claimDate,
                 String rejectionReason) {
        this.claimId = claimId;
        this.claimNumber = claimNumber;
        this.policyId = policyId;
        this.claimAmount = claimAmount;
        this.approvedAmount = approvedAmount;
        this.status = status;
        this.claimDate = claimDate;
        this.rejectionReason = rejectionReason;
    }

    public Long getClaimId() {
        return claimId;
    }

    public void setClaimId(Long claimId) {
        if (this.claimId != null && !Objects.equals(this.claimId, claimId)) {
            throw new IllegalStateException("claimId cannot be changed after initialization");
        }
        this.claimId = claimId;
    }

    public String getClaimNumber() {
        return claimNumber;
    }

    public void setClaimNumber(String claimNumber) {
        this.claimNumber = claimNumber;
    }

    public Long getPolicyId() {
        return policyId;
    }

    public void setPolicyId(Long policyId) {
        this.policyId = policyId;
    }

    public BigDecimal getClaimAmount() {
        return claimAmount;
    }

    public void setClaimAmount(BigDecimal claimAmount) {
        this.claimAmount = claimAmount;
    }

    public BigDecimal getApprovedAmount() {
        return approvedAmount;
    }

    public void setApprovedAmount(BigDecimal approvedAmount) {
        this.approvedAmount = approvedAmount;
    }

    public ClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ClaimStatus status) {
        this.status = status;
    }

    public LocalDate getClaimDate() {
        return claimDate;
    }

    public void setClaimDate(LocalDate claimDate) {
        this.claimDate = claimDate;
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }

    @Override
    public String toString() {
        return "Claim{claimId=" + claimId + ", claimNumber='" + claimNumber + "', policyId="
                + policyId + ", claimAmount=" + claimAmount + ", approvedAmount="
                + approvedAmount + ", status=" + status + ", claimDate=" + claimDate
                + ", rejectionReason='" + rejectionReason + "'}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Claim claim = (Claim) other;
        return claimId != null && Objects.equals(claimId, claim.claimId);
    }

    @Override
    public int hashCode() {
        return Claim.class.hashCode();
    }
}
