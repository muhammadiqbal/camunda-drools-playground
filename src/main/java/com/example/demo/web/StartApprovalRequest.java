package com.example.demo.web;

import com.example.demo.domain.Transaction;
import java.util.List;

public class StartApprovalRequest {

    private int age;
    private long incomeMonthly;
    private String country;
    private List<Transaction> transactions;

    // getters & setters


    public String getCountry() {
        return country;
    }

    public int getAge() {
        return age;
    }
    public long getIncomeMonthly() {
        return incomeMonthly;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}

