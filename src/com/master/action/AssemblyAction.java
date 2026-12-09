/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.AssemblyDAO;
import com.master.model.AssemblyModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.ArrayList;
import java.util.List;

public class AssemblyAction
extends ActionSupport
implements ModelDriven {
    private AssemblyModel assembly = new AssemblyModel();
    private List<AssemblyModel> outstandingReport = new ArrayList<AssemblyModel>();
    private List<AssemblyModel> outstandingmodel = new ArrayList<AssemblyModel>();
    private List<AssemblyModel> issue_sparebulkReport = new ArrayList<AssemblyModel>();
    private List<AssemblyModel> issue_sparebulkmodel = new ArrayList<AssemblyModel>();

    public List<AssemblyModel> getIssue_sparebulkReport() {
        return this.issue_sparebulkReport;
    }

    public void setIssue_sparebulkReport(List<AssemblyModel> issue_sparebulkReport) {
        this.issue_sparebulkReport = issue_sparebulkReport;
    }

    public List<AssemblyModel> getIssue_sparebulkmodel() {
        return this.issue_sparebulkmodel;
    }

    public void setIssue_sparebulkmodel(List<AssemblyModel> issue_sparebulkmodel) {
        this.issue_sparebulkmodel = issue_sparebulkmodel;
    }

    public List<AssemblyModel> getOutstandingReport() {
        return this.outstandingReport;
    }

    public void setOutstandingReport(List<AssemblyModel> outstandingReport) {
        this.outstandingReport = outstandingReport;
    }

    public AssemblyModel getAssembly() {
        return this.assembly;
    }

    public void setAssembly(AssemblyModel assembly) {
        this.assembly = assembly;
    }

    public String execute() {
        return "success";
    }

    public String insert_assembly_details() {
        int i = new AssemblyDAO().insert_assembly_details(this.assembly);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String outstanding_report() {
        String response = "";
        this.outstandingReport = new AssemblyDAO().outstandingReport(this.outstandingmodel);
        response = this.outstandingReport.size() > 0 ? "success" : "fail";
        return response;
    }

    public String issue_spare_bulk_report() {
        String response = "";
        this.issue_sparebulkReport = new AssemblyDAO().issueSpareBulkReport(this.issue_sparebulkmodel);
        response = this.issue_sparebulkReport.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.assembly;
    }
}

