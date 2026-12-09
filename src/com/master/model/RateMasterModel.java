/*
 * Decompiled with CFR 0.152.
 */
package com.master.model;

public class RateMasterModel {
    private int rateid;
    private String customer;
    private String type;
    private String purchaserate;
    private String salerate;

    public int getRateid() {
        return this.rateid;
    }

    public void setRateid(int rateid) {
        this.rateid = rateid;
    }

    public String getCustomer() {
        return this.customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPurchaserate() {
        return this.purchaserate;
    }

    public void setPurchaserate(String purchaserate) {
        this.purchaserate = purchaserate;
    }

    public String getSalerate() {
        return this.salerate;
    }

    public void setSalerate(String salerate) {
        this.salerate = salerate;
    }
}

