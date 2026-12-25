package com.insurance.model;

import com.insurance.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class Payment {
    private Long paymentId;
    private Long policyId;
    private BigDecimal paymentAmount;
    private String paymentMode;
    private PaymentStatus status;
    private LocalDate paymentDate;
    private String transactionReference;

    public Payment() {
    }

    public Payment(Long paymentId, Long policyId, BigDecimal paymentAmount, String paymentMode,
                   PaymentStatus status, LocalDate paymentDate, String transactionReference) {
        this.paymentId = paymentId;
        this.policyId = policyId;
        this.paymentAmount = paymentAmount;
        this.paymentMode = paymentMode;
        this.status = status;
        this.paymentDate = paymentDate;
        this.transactionReference = transactionReference;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        if (this.paymentId != null && !Objects.equals(this.paymentId, paymentId)) {
            throw new IllegalStateException("paymentId cannot be changed after initialization");
        }
        this.paymentId = paymentId;
    }

    public Long getPolicyId() {
        return policyId;
    }

    public void setPolicyId(Long policyId) {
        this.policyId = policyId;
    }

    public BigDecimal getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(BigDecimal paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getTransactionReference() {
        return transactionReference;
    }

    public void setTransactionReference(String transactionReference) {
        this.transactionReference = transactionReference;
    }

    @Override
    public String toString() {
        return "Payment{paymentId=" + paymentId + ", policyId=" + policyId
                + ", paymentAmount=" + paymentAmount + ", paymentMode='" + paymentMode
                + "', status=" + status + ", paymentDate=" + paymentDate
                + ", transactionReference='" + transactionReference + "'}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Payment payment = (Payment) other;
        return paymentId != null && Objects.equals(paymentId, payment.paymentId);
    }

    @Override
    public int hashCode() {
        return Payment.class.hashCode();
    }
}
