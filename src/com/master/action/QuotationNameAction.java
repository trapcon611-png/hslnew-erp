/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.QuotationNameDAO;
import com.master.model.QuotationNameModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;

public class QuotationNameAction
extends ActionSupport
implements ModelDriven {
    private QuotationNameModel quotationNameModel = new QuotationNameModel();
    private List<QuotationNameModel> quotationNameModel1;

    public List<QuotationNameModel> getQuotationNameModel1() {
        return this.quotationNameModel1;
    }

    public void setQuotationNameModel1(List<QuotationNameModel> quotationNameModel1) {
        this.quotationNameModel1 = quotationNameModel1;
    }

    public QuotationNameModel getQuotationNameModel() {
        return this.quotationNameModel;
    }

    public void setQuotationNameModel(QuotationNameModel quotationNameModel) {
        this.quotationNameModel = quotationNameModel;
    }

    public String saveQuotationName() {
        QuotationNameModel quotationname = new QuotationNameModel();
        int i = new QuotationNameDAO().saveQuotationName(this.quotationNameModel);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchQuotationNameReports() {
        this.quotationNameModel1 = new QuotationNameDAO().fetchQuotationNameReports(this.quotationNameModel);
        System.out.println("size:" + this.quotationNameModel1.size());
        String response = this.quotationNameModel1.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.quotationNameModel;
    }
}

