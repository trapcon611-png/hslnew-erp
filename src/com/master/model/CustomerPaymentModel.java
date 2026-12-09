/*
 * Decompiled with CFR 0.152.
 */
package com.master.model;

public class CustomerPaymentModel {
    private int payId;
    private String payment_status;
    private String customer_name;

    public int getPayId() {
        return this.payId;
    }

    public void setPayId(int payId) {
        this.payId = payId;
    }

    public String getPayment_status() {
        return this.payment_status;
    }

    public void setPayment_status(String payment_status) {
        this.payment_status = payment_status;
    }

    public String getCustomer_name() {
        return this.customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }
}

