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
import com.quotation.dao.InvestmentAndExpReportsReportsDAO;
import com.quotation.model.InvestmentAndExpReportsReportsModel;
import java.util.List;

public class InvestmentAndExpReportsAction
extends ActionSupport
implements ModelDriven {
    private InvestmentAndExpReportsReportsModel investexp = new InvestmentAndExpReportsReportsModel();
    private List<InvestmentAndExpReportsReportsModel> investExpReports;

    public InvestmentAndExpReportsReportsModel getInvestexp() {
        return this.investexp;
    }

    public void setInvestexp(InvestmentAndExpReportsReportsModel investexp) {
        this.investexp = investexp;
    }

    public List<InvestmentAndExpReportsReportsModel> getInvestExpReports() {
        return this.investExpReports;
    }

    public void setInvestExpReports(List<InvestmentAndExpReportsReportsModel> investExpReports) {
        this.investExpReports = investExpReports;
    }

    public String execute() {
        return "success";
    }

    public String fetchInvestExpReports() {
        this.investExpReports = new InvestmentAndExpReportsReportsDAO().fetchInvestExpReports(this.investexp);
        String response = this.investExpReports.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.investexp;
    }
}

