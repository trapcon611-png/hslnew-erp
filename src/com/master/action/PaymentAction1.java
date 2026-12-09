/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.action;

import com.master.dao.Payment1_Dao;
import com.master.model.Payment1Model;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class PaymentAction1
extends ActionSupport
implements ModelDriven {
    Payment1Model pay1model = new Payment1Model();
    private Payment1Model dpb;
    private String recpco = "";
    List<Payment1Model> paymentDetails = new ArrayList<Payment1Model>();

    public List<Payment1Model> getPaymentDetails() {
        return this.paymentDetails;
    }

    public void setPaymentDetails(List<Payment1Model> paymentDetails) {
        this.paymentDetails = paymentDetails;
    }

    public String getRecpco() {
        return this.recpco;
    }

    public void setRecpco(String recpco) {
        this.recpco = recpco;
    }

    public Payment1Model getDpb() {
        return this.dpb;
    }

    public void setDpb(Payment1Model dpb) {
        this.dpb = dpb;
    }

    public Payment1Model getPay1model() {
        return this.pay1model;
    }

    public void setPay1model(Payment1Model pay1model) {
        this.pay1model = pay1model;
    }

    public Object getModel() {
        return this.pay1model;
    }

    public String openbill() {
        return "success";
    }

    public String openbill1() {
        return "success";
    }

    public String commissionsearch1() throws SQLException {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String transporter_code = request.getParameter("transporter_code");
        System.out.println("Transporter code:" + transporter_code);
        try {
            this.pay1model = new Payment1_Dao().FetchspareMaterial12(transporter_code);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String inserttransporterpaymentv() {
        String status = new Payment1_Dao().inserttransporterpaymentv(this.dpb);
        this.recpco = this.dpb.getVoucher_no();
        System.out.println(this.recpco);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "already";
        }
        return "fail";
    }

    public String insertcustomerpaymentv() {
        String status = new Payment1_Dao().insertcustomerpaymentv(this.dpb);
        this.recpco = this.dpb.getVoucher_no();
        System.out.println(this.recpco);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "already";
        }
        return "fail";
    }

    public String transporter_outstanding_report() {
        this.paymentDetails = new Payment1_Dao().getTransporterOutstandingDetails();
        if (this.paymentDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public String customer_outstanding_report() {
        this.paymentDetails = new Payment1_Dao().getCustomerOutstandingDetails();
        if (this.paymentDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public String transporter_payment_report() {
        return "success";
    }

    public String customer_payment_report() {
        return "success";
    }

    public String transporter_payment_report1() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String transporter_name = request.getParameter("transporter_name");
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        this.paymentDetails = new Payment1_Dao().getTransporterPayDetails(transporter_name, from_date, to_date);
        if (this.paymentDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public String customer_payment_report1() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String customer_name = request.getParameter("customer_name");
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        this.paymentDetails = new Payment1_Dao().getCustomerPayDetails(customer_name, from_date, to_date);
        if (this.paymentDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }
}

