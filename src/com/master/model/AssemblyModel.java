/*
 * Decompiled with CFR 0.152.
 */
package com.master.model;

public class AssemblyModel {
    private int assembly_id;
    private String assembly_status;
    private String customer_name;
    private String employee;
    private String date;
    private String issue_no;
    private String customer_code;
    private String lead_no;
    private String pono;
    private String description;
    private String quantity;
    private String emp_code;
    private String status;

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getQuantity() {
        return this.quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getEmp_code() {
        return this.emp_code;
    }

    public void setEmp_code(String emp_code) {
        this.emp_code = emp_code;
    }

    public String getPono() {
        return this.pono;
    }

    public void setPono(String pono) {
        this.pono = pono;
    }

    public String getLead_no() {
        return this.lead_no;
    }

    public void setLead_no(String lead_no) {
        this.lead_no = lead_no;
    }

    public String getCustomer_code() {
        return this.customer_code;
    }

    public void setCustomer_code(String customer_code) {
        this.customer_code = customer_code;
    }

    public String getEmployee() {
        return this.employee;
    }

    public void setEmployee(String employee) {
        this.employee = employee;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getIssue_no() {
        return this.issue_no;
    }

    public void setIssue_no(String issue_no) {
        this.issue_no = issue_no;
    }

    public int getAssembly_id() {
        return this.assembly_id;
    }

    public void setAssembly_id(int assembly_id) {
        this.assembly_id = assembly_id;
    }

    public String getAssembly_status() {
        return this.assembly_status;
    }

    public void setAssembly_status(String assembly_status) {
        this.assembly_status = assembly_status;
    }

    public String getCustomer_name() {
        return this.customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }
}

