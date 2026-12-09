/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.quotation.action;

import com.master.model.QuotationModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.QuotationDAO;
import java.util.List;

public class QuotationAction
extends ActionSupport
implements ModelDriven {
    private QuotationModel quotationmodel = new QuotationModel();
    private List<QuotationModel> quotation;
    private List<QuotationModel> quotationCoverPage;

    public List<QuotationModel> getQuotationCoverPage() {
        return this.quotationCoverPage;
    }

    public void setQuotationCoverPage(List<QuotationModel> quotationCoverPage) {
        this.quotationCoverPage = quotationCoverPage;
    }

    public QuotationModel getQuotationmodel() {
        return this.quotationmodel;
    }

    public void setQuotationmodel(QuotationModel quotationmodel) {
        this.quotationmodel = quotationmodel;
    }

    public List<QuotationModel> getQuotation() {
        return this.quotation;
    }

    public void setQuotation(List<QuotationModel> quotation) {
        this.quotation = quotation;
    }

    public String execute() {
        return "success";
    }

    public String fetchQuotationPages() {
        this.quotation = new QuotationDAO().fetchQuotationPages(this.quotationmodel);
        System.out.println("quotation index pages:" + this.quotation.size());
        String response = this.quotation.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.quotationmodel;
    }
}

