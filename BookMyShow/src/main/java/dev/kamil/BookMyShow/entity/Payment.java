package dev.kamil.BookMyShow.entity;

import dev.kamil.BookMyShow.entity.constants.PaymentMode;
import dev.kamil.BookMyShow.entity.constants.TransactionPaymentStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;

import java.util.List;
@Entity
public class Payment extends BaseModel{
    @Enumerated(EnumType.ORDINAL)
    private PaymentMode paymentMode;
    @OneToMany
    private List<Transaction> transactionList;
    private double totalAmount;
    @Enumerated(EnumType.ORDINAL)
    private TransactionPaymentStatus transactionPaymentStatus;

    public PaymentMode getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(PaymentMode paymentMode) {
        this.paymentMode = paymentMode;
    }

    public List<Transaction> getTransactionList() {
        return transactionList;
    }

    public void setTransactionList(List<Transaction> transactionList) {
        this.transactionList = transactionList;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public TransactionPaymentStatus getTransactionPaymentStatus() {
        return transactionPaymentStatus;
    }

    public void setTransactionPaymentStatus(TransactionPaymentStatus transactionPaymentStatus) {
        this.transactionPaymentStatus = transactionPaymentStatus;
    }
}
