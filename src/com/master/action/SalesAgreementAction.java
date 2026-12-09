/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.action;

import com.master.dao.SalesAgreementDAO;
import com.master.model.SalesAgreementModal;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class SalesAgreementAction
extends ActionSupport
implements ModelDriven {
    private SalesAgreementModal salesAgreement = new SalesAgreementModal();
    private List<SalesAgreementModal> agreement_reports;
    private List<SalesAgreementModal> agreement_report;
    private List<SalesAgreementModal> sales_agreement_report;

    public List<SalesAgreementModal> getSales_agreement_report() {
        return this.sales_agreement_report;
    }

    public void setSales_agreement_report(List<SalesAgreementModal> sales_agreement_report) {
        this.sales_agreement_report = sales_agreement_report;
    }

    public List<SalesAgreementModal> getAgreement_report() {
        return this.agreement_report;
    }

    public void setAgreement_report(List<SalesAgreementModal> agreement_report) {
        this.agreement_report = agreement_report;
    }

    public List<SalesAgreementModal> getAgreement_reports() {
        return this.agreement_reports;
    }

    public void setAgreement_reports(List<SalesAgreementModal> agreement_reports) {
        this.agreement_reports = agreement_reports;
    }

    public SalesAgreementModal getSalesAgreement() {
        return this.salesAgreement;
    }

    public void setSalesAgreement(SalesAgreementModal salesAgreement) {
        this.salesAgreement = salesAgreement;
    }

    public String execute() {
        return "success";
    }

    public String insert_sales_agreement() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lead_no = request.getParameter("lead_no");
        String token_id = request.getParameter("token_id");
        int i = new SalesAgreementDAO().insert_sales_agreement(this.salesAgreement, lead_no, token_id);
        this.agreement_report = new SalesAgreementDAO().set_agreement_details(this.salesAgreement);
        String response = this.agreement_report.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetch_agreements_details() {
        this.agreement_reports = new SalesAgreementDAO().fetch_agreements_details(this.salesAgreement);
        String response = this.agreement_reports != null ? "success" : "fail";
        return response;
    }

    public String set_agreement_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String sales_agg_id = request.getParameter("agreement_id");
        this.sales_agreement_report = new SalesAgreementDAO().set_agreementdet(this.salesAgreement, sales_agg_id);
        String response = this.sales_agreement_report.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.salesAgreement;
    }
}

