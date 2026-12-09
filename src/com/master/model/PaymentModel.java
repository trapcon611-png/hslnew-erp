/*
 * Decompiled with CFR 0.152.
 */
package com.master.model;

public class PaymentModel {
    private int payment_id;
    private String payment_status;
    private String customer_name;
    private String response;
    private String invoice_no;
    private String paidAmount;
    private String reqDate;
    private String lead_no;

    public String getInvoice_no() {
        return this.invoice_no;
    }

    public void setInvoice_no(String invoice_no) {
        this.invoice_no = invoice_no;
    }

    public String getPaidAmount() {
        return this.paidAmount;
    }

    public void setPaidAmount(String paidAmount) {
        this.paidAmount = paidAmount;
    }

    public String getReqDate() {
        return this.reqDate;
    }

    public void setReqDate(String reqDate) {
        this.reqDate = reqDate;
    }

    public String getLead_no() {
        return this.lead_no;
    }

    public void setLead_no(String lead_no) {
        this.lead_no = lead_no;
    }

    public String getResponse() {
        return this.response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public int getPayment_id() {
        return this.payment_id;
    }

    public void setPayment_id(int payment_id) {
        this.payment_id = payment_id;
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

