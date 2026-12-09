/*
 * Decompiled with CFR 0.152.
 */
package com.master.model;

public class MaintenanceModel {
    private String maintenance_id;
    private String bill_no;
    private String vehicle_no;
    private String date;
    private String servicing_company;
    private String km;
    private String[] description;
    private String[] amount;
    private String total_amount;

    public String getMaintenance_id() {
        return this.maintenance_id;
    }

    public void setMaintenance_id(String maintenance_id) {
        this.maintenance_id = maintenance_id;
    }

    public String getBill_no() {
        return this.bill_no;
    }

    public void setBill_no(String bill_no) {
        this.bill_no = bill_no;
    }

    public String getTotal_amount() {
        return this.total_amount;
    }

    public void setTotal_amount(String total_amount) {
        this.total_amount = total_amount;
    }

    public String getVehicle_no() {
        return this.vehicle_no;
    }

    public void setVehicle_no(String vehicle_no) {
        this.vehicle_no = vehicle_no;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getServicing_company() {
        return this.servicing_company;
    }

    public void setServicing_company(String servicing_company) {
        this.servicing_company = servicing_company;
    }

    public String getKm() {
        return this.km;
    }

    public void setKm(String km) {
        this.km = km;
    }

    public String[] getDescription() {
        return this.description;
    }

    public void setDescription(String[] description) {
        this.description = description;
    }

    public String[] getAmount() {
        return this.amount;
    }

    public void setAmount(String[] amount) {
        this.amount = amount;
    }
}

