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

import com.master.dao.VisitorFormDAO;
import com.master.model.VisitorFormModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class VisitorFormAction
extends ActionSupport
implements ModelDriven {
    private VisitorFormModel visitorModel = new VisitorFormModel();
    private List<VisitorFormModel> visitorList;
    private List<VisitorFormModel> editSiteVisitForm;
    private List<VisitorFormModel> siteVistorPrints;

    public List<VisitorFormModel> getSiteVistorPrints() {
        return this.siteVistorPrints;
    }

    public void setSiteVistorPrints(List<VisitorFormModel> siteVistorPrints) {
        this.siteVistorPrints = siteVistorPrints;
    }

    public List<VisitorFormModel> getEditSiteVisitForm() {
        return this.editSiteVisitForm;
    }

    public void setEditSiteVisitForm(List<VisitorFormModel> editSiteVisitForm) {
        this.editSiteVisitForm = editSiteVisitForm;
    }

    public List<VisitorFormModel> getVisitorList() {
        return this.visitorList;
    }

    public void setVisitorList(List<VisitorFormModel> visitorList) {
        this.visitorList = visitorList;
    }

    public VisitorFormModel getVisitorModel() {
        return this.visitorModel;
    }

    public void setVisitorModel(VisitorFormModel visitorModel) {
        this.visitorModel = visitorModel;
    }

    public String execute() {
        return "success";
    }

    public String insert_site_visit() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int finalization_id = Integer.parseInt(request.getParameter("finalization_id"));
        String lead_no = request.getParameter("lead_no");
        int i = new VisitorFormDAO().insert_site_visitor(this.visitorModel, finalization_id, lead_no);
        this.siteVistorPrints = new VisitorFormDAO().fetchForSiteVisit1(this.visitorModel);
        String response = this.siteVistorPrints.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchReportsVisitor() {
        this.visitorList = new VisitorFormDAO().fetchVisitorReports(this.visitorModel);
        String response = this.visitorList != null ? "success" : "fail";
        return response;
    }

    public String fetchForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String edit_id = request.getParameter("site_visit_id");
        this.editSiteVisitForm = new VisitorFormDAO().fetchForSiteVisit(this.visitorModel, edit_id);
        String response = this.editSiteVisitForm.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateSiteVisitForm() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String site_visit_id = request.getParameter("site_visit_id");
        int i = new VisitorFormDAO().updateSiteVisitForm(this.visitorModel, site_visit_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteSiteVisit() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String site_visit_id = request.getParameter("siteVisit_id");
        int i = new VisitorFormDAO().deleteVisitorDetails(this.visitorModel, site_visit_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.visitorModel;
    }
}

