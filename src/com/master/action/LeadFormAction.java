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

import com.master.dao.LeadFormDAO;
import com.master.model.LeadFormModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class LeadFormAction
extends ActionSupport
implements ModelDriven {
    private LeadFormModel leadForm = new LeadFormModel();
    private List<LeadFormModel> leadForm1;
    private List<LeadFormModel> leadForm2;
    private List<LeadFormModel> fetchForLead;
    private String lead_serial_no;

    public String getLead_serial_no() {
        return this.lead_serial_no;
    }

    public void setLead_serial_no(String lead_serial_no) {
        this.lead_serial_no = lead_serial_no;
    }

    public List<LeadFormModel> getFetchForLead() {
        return this.fetchForLead;
    }

    public void setFetchForLead(List<LeadFormModel> fetchForLead) {
        this.fetchForLead = fetchForLead;
    }

    public List<LeadFormModel> getLeadForm2() {
        return this.leadForm2;
    }

    public void setLeadForm2(List<LeadFormModel> leadForm2) {
        this.leadForm2 = leadForm2;
    }

    public List<LeadFormModel> getLeadForm1() {
        return this.leadForm1;
    }

    public void setLeadForm1(List<LeadFormModel> leadForm1) {
        this.leadForm1 = leadForm1;
    }

    public LeadFormModel getLeadForm() {
        return this.leadForm;
    }

    public void setLeadForm(LeadFormModel leadForm) {
        this.leadForm = leadForm;
    }

    public String execute() {
        return "success";
    }

    public String insert_leadForm_details() {
        String response = "";
        System.out.println("in action");
        HttpServletRequest request = ServletActionContext.getRequest();
        int status = new LeadFormDAO().insert_lead_details(this.leadForm);
        response = status > 0 ? "success" : "fail";
        return response;
    }

    public String fetchLeadFormDetails() {
        String response = "";
        System.out.println("in action");
        HttpServletRequest request = ServletActionContext.getRequest();
        this.leadForm1 = new LeadFormDAO().fetchLeadFormDetails();
        response = this.leadForm1 != null ? "success" : "fail";
        return response;
    }

    public String fetchLeadDeatilsForMeeting() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lead_no = request.getParameter("lead_no");
        this.leadForm2 = new LeadFormDAO().fetchForUpdateMeeting(this.leadForm, lead_no);
        String response = this.leadForm2.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateLeadForm() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lead_no = request.getParameter("lead_no");
        this.fetchForLead = new LeadFormDAO().fetchForLeadUpdate(lead_no);
        String respose = this.fetchForLead.size() > 0 ? "success" : "fail";
        return respose;
    }

    public String update_leadForm_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lead_no = request.getParameter("lead_no");
        System.out.println("update_lead_form:" + lead_no);
        int status = new LeadFormDAO().update_lead_details(this.leadForm, lead_no);
        String response = status > 0 ? "success" : "fail";
        return response;
    }

    public String delete_lead_form() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lead_no = request.getParameter("lead_no");
        System.out.println("delete:" + lead_no);
        int status = new LeadFormDAO().delete_lead_form(this.leadForm, lead_no);
        System.out.println("del:" + status);
        String response = status > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.leadForm;
    }
}

