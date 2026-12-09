/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.quotation.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.TermsConditionsReportsDAO;
import com.quotation.model.TermsConditionsReportsModel;
import java.util.List;

public class TermsConditionsReportsAction
extends ActionSupport
implements ModelDriven {
    private TermsConditionsReportsModel termsConditions = new TermsConditionsReportsModel();
    private List<TermsConditionsReportsModel> termsConditionsReports;

    public TermsConditionsReportsModel getTermsConditions() {
        return this.termsConditions;
    }

    public void setTermsConditions(TermsConditionsReportsModel termsConditions) {
        this.termsConditions = termsConditions;
    }

    public List<TermsConditionsReportsModel> getTermsConditionsReports() {
        return this.termsConditionsReports;
    }

    public void setTermsConditionsReports(List<TermsConditionsReportsModel> termsConditionsReports) {
        this.termsConditionsReports = termsConditionsReports;
    }

    public String execute() {
        return "success";
    }

    public String fetchTermsConditionsDetails() {
        this.termsConditionsReports = new TermsConditionsReportsDAO().fetchTermsConditionsDetails(this.termsConditions);
        String response = this.termsConditionsReports.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.termsConditions;
    }
}

