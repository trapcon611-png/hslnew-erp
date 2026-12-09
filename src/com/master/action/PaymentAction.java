/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.PaymentDAO;
import com.master.model.PaymentModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class PaymentAction
extends ActionSupport
implements ModelDriven {
    private PaymentModel payment = new PaymentModel();
    private List<PaymentModel> piPaymentReport;
    private String response;
    private String invoice_no;

    public List<PaymentModel> getPiPaymentReport() {
        return this.piPaymentReport;
    }

    public void setPiPaymentReport(List<PaymentModel> piPaymentReport) {
        this.piPaymentReport = piPaymentReport;
    }

    public PaymentModel getPayment() {
        return this.payment;
    }

    public void setPayment(PaymentModel payment) {
        this.payment = payment;
    }

    public String execute() {
        return "success";
    }

    public String getInvoice_no() {
        return this.invoice_no;
    }

    public void setInvoice_no(String invoice_no) {
        this.invoice_no = invoice_no;
    }

    public String getResponse() {
        return this.response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String openbill() throws IOException, SQLException {
        throw new Error("Unresolved compilation problem: \n\tThe method getnvnumber(userinfo) in the type job_card_dao is not applicable for the arguments ()\n");
    }

    public String insert_payment_details() {
        String response = "";
        int i = new PaymentDAO().insert_payment_details(this.payment);
        response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchPIPaymentReports() {
        this.piPaymentReport = new PaymentDAO().fetchPIPaymentReports(this.payment);
        String response = this.piPaymentReport != null ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.payment;
    }
}

