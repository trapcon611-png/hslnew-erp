/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.status_report.action;

import com.master.model.LeadFormModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.status_report.dao.StatusReportDAO;
import com.status_report.model.StatusReportModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class StatusReportAction
extends ActionSupport
implements ModelDriven<Object> {
    private static final long serialVersionUID = 1L;
    private StatusReportModel statusModel = new StatusReportModel();
    private List<LeadFormModel> LeadForm;
    private LeadFormModel lead = new LeadFormModel();

    public LeadFormModel getLead() {
        return this.lead;
    }

    public void setLead(LeadFormModel lead) {
        this.lead = lead;
    }

    public List<LeadFormModel> getLeadForm() {
        return this.LeadForm;
    }

    public void setLeadForm(List<LeadFormModel> leadForm) {
        this.LeadForm = leadForm;
    }

    public StatusReportModel getStatusModel() {
        return this.statusModel;
    }

    public void setStatusModel(StatusReportModel statusModel) {
        this.statusModel = statusModel;
    }

    public String execute() {
        return "success";
    }

    public String fetchStatusReport() {
        String response = "";
        HttpServletRequest request = ServletActionContext.getRequest();
        this.LeadForm = new StatusReportDAO().fetchLeadDetails(this.lead);
        response = this.LeadForm != null ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.LeadForm;
    }
}

