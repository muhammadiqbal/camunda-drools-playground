package com.example.demo.domain;

import java.io.Serializable;

public class Transaction implements Serializable {

    private long amount;                 // in smallest currency unit
    private String merchantCategory;      // e.g. GAMBLING, ECOMMERCE
    private boolean chargeback;           // historical chargeback flag

    public Transaction() {
    }

    public Transaction(long amount, String merchantCategory, boolean chargeback) {
        this.amount = amount;
        this.merchantCategory = merchantCategory;
        this.chargeback = chargeback;
    }

    public long getAmount() {
        return amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    public String getMerchantCategory() {
        return merchantCategory;
    }

    public void setMerchantCategory(String merchantCategory) {
        this.merchantCategory = merchantCategory;
    }

    public boolean isChargeback() {
        return chargeback;
    }

    public void setChargeback(boolean chargeback) {
        this.chargeback = chargeback;
    }
}

