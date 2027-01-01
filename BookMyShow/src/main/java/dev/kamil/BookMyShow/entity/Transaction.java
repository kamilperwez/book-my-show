package dev.kamil.BookMyShow.entity;

import dev.kamil.BookMyShow.entity.constants.PaymentMode;
import dev.kamil.BookMyShow.entity.constants.TransactionPaymentStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Entity
public class Transaction extends BaseModel {
    private double transactionAmount;
    @Enumerated(EnumType.ORDINAL)
    private TransactionPaymentStatus transactionPaymentStatus;
    private String referenceNumber;
    @Enumerated(EnumType.ORDINAL)
    private PaymentMode paymentMode;

    public double getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(double transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public TransactionPaymentStatus getTransactionPaymentStatus() {
        return transactionPaymentStatus;
    }

    public void setTransactionPaymentStatus(TransactionPaymentStatus transactionPaymentStatus) {
        this.transactionPaymentStatus = transactionPaymentStatus;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }

    public void setReferenceNumber(String referenceNumber) {
        this.referenceNumber = referenceNumber;
    }

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }
}
