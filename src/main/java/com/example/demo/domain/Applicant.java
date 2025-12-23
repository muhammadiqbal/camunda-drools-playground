package com.example.demo.domain;

import java.io.Serializable;
import java.util.List;

public class Applicant implements Serializable {
    private int age;
    private boolean approved;
    private String country;
    private long incomeMonthly;
    private List<Transaction> transactions;
    private String reason;

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public int getAge() {
    return age;
  }

    public void setAge(int age) {
    this.age = age;
  }

    public String getCountry() {
        return country;
    }

    public void setIncomeMonthly(long incomeMonthly) {
        this.incomeMonthly = incomeMonthly;
    }

    public long getIncomeMonthly() {
        return incomeMonthly;
    }

    public void setCountry(String country) {}

    public boolean isApproved() {
    return approved;
  }

    public void setApproved(boolean approved) {
    this.approved = approved;
  }
}
