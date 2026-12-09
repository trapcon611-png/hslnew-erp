/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.model.QuotationModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.QuotationDAO;

public class QuotationMaster
extends ActionSupport
implements ModelDriven {
    private QuotationModel quotation = new QuotationModel();

    public QuotationModel getQuotation() {
        return this.quotation;
    }

    public void setQuotation(QuotationModel quotation) {
        this.quotation = quotation;
    }

    public String execute() {
        return "success";
    }

    public String insert_quotation_details() {
        int i = new QuotationDAO().insert_quotation_details(this.quotation);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.quotation;
    }
}

