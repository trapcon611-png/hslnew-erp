/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 */
package com.master.action;

import com.master.dao.MAterialReceivedDAO;
import com.master.model.MaterialReceivedModel;
import com.master.model.invoicebean;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

public class InvoiceTax
extends ActionSupport
implements ModelDriven {
    List<MaterialReceivedModel> taxinvoicereport = new ArrayList<MaterialReceivedModel>();
    MaterialReceivedModel mmodel = new MaterialReceivedModel();
    List<invoicebean> invoicebean123 = new ArrayList<invoicebean>();

    public MaterialReceivedModel getMmodel() {
        return this.mmodel;
    }

    public void setMmodel(MaterialReceivedModel mmodel) {
        this.mmodel = mmodel;
    }

    public List<MaterialReceivedModel> getTaxinvoicereport() {
        return this.taxinvoicereport;
    }

    public void setTaxinvoicereport(List<MaterialReceivedModel> taxinvoicereport) {
        this.taxinvoicereport = taxinvoicereport;
    }

    public Object getModel() {
        return null;
    }

    public String openbill() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String pono = request.getParameter("pono");
        this.invoicebean123 = new MAterialReceivedDAO().invoiceFormDetails(pono);
        System.out.println(this.invoicebean123);
        if (this.invoicebean123.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public List<invoicebean> getInvoicebean123() {
        return this.invoicebean123;
    }

    public void setInvoicebean123(List<invoicebean> invoicebean123) {
        this.invoicebean123 = invoicebean123;
    }

    public String tax_invoice_report() {
        String response = "";
        this.taxinvoicereport = new MAterialReceivedDAO().taxInvoiceReport();
        response = this.taxinvoicereport.size() > 0 ? "success" : "fail";
        return response;
    }
}

