/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.interceptor.ServletRequestAware
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.master.action;

import com.master.dao.IssueDAO;
import com.master.model.IssueModel;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.interceptor.SessionAware;

public class IssueAction
extends ActionSupport
implements ServletRequestAware,
SessionAware,
ModelDriven<IssueModel> {
    private List<IssueModel> issueReport = new ArrayList<IssueModel>();
    private List<IssueModel> issuemodel = new ArrayList<IssueModel>();
    private IssueModel im;
    private IssueModel issue = new IssueModel();
    List<IssueModel> issue_model_123 = new ArrayList<IssueModel>();
    IssueModel issue_model = new IssueModel();

    public IssueModel getIssue() {
        return this.issue;
    }

    public void setIssue(IssueModel issue) {
        this.issue = issue;
    }

    public IssueModel getIm() {
        return this.im;
    }

    public void setIm(IssueModel im) {
        this.im = im;
    }

    public List<IssueModel> getIssue_model_123() {
        return this.issue_model_123;
    }

    public void setIssue_model_123(List<IssueModel> issue_model_123) {
        this.issue_model_123 = issue_model_123;
    }

    public IssueModel getIssue_model() {
        return this.issue_model;
    }

    public void setIssue_model(IssueModel issue_model) {
        this.issue_model = issue_model;
    }

    public List<IssueModel> getIssueReport() {
        return this.issueReport;
    }

    public void setIssueReport(List<IssueModel> issueReport) {
        this.issueReport = issueReport;
    }

    public List<IssueModel> getIssuemodel() {
        return this.issuemodel;
    }

    public void setIssuemodel(List<IssueModel> issuemodel) {
        this.issuemodel = issuemodel;
    }

    public void setSession(Map<String, Object> arg0) {
    }

    public void setServletRequest(HttpServletRequest arg0) {
    }

    public String issue_report() {
        String response = "";
        this.issueReport = new IssueDAO().issuereport(this.issuemodel);
        response = this.issueReport.size() > 0 ? "success" : "fail";
        return response;
    }

    public String insert_issue_details() {
        String response = "success";
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        response = new IssueDAO().insert_issue_details(this.issue_model);
        return response;
    }

    public String issueinsert() throws SQLException {
        String status = new IssueDAO().insertIssueDetails(this.im);
        if (status.equals("success")) {
            return "success";
        }
        return "error";
    }

    public IssueModel getModel() {
        return this.issue;
    }
}

