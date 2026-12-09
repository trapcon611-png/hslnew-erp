/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.interceptor.ServletRequestAware
 */
package com.master.action;

import com.master.dao.PaymentDAO;
import com.master.model.PaymentModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;

public class PurchasePaymentAction
extends ActionSupport
implements ModelDriven,
ServletRequestAware {
    private PaymentModel payment = new PaymentModel();
    HttpServletRequest request;
    private String response;

    public PaymentModel getPayment() {
        return this.payment;
    }

    public void setPayment(PaymentModel payment) {
        this.payment = payment;
    }

    public String execute() {
        return "success";
    }

    public String getResponse() {
        return this.response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String openbill() throws IOException, SQLException {
        this.response = new PaymentDAO().getnvnumbereway(this.payment);
        this.response = "";
        System.out.println("111>>>" + this.response);
        return "success";
    }

    public String insert_payment_details() {
        String response = "";
        int i = new PaymentDAO().insert_payment_details(this.payment);
        response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.payment;
    }

    public void setServletRequest(HttpServletRequest arg0) {
        this.request = this.request;
    }
}

