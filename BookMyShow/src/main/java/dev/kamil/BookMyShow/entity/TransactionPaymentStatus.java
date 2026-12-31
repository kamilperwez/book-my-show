package dev.kamil.BookMyShow.entity;

import java.util.List;

public class TransactionPaymentStatus extends BaseModel{
    private List<Transaction> transactionList;
    private TransactionPaymentStatus transactionPaymemtStatus;
    private double amount;

    public List<Transaction> getTransactionList() {
        return transactionList;
    }

    public void setTransactionList(List<Transaction> transactionList) {
        this.transactionList = transactionList;
    }
    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }
}
