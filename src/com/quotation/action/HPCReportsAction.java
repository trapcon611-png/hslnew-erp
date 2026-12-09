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
import com.quotation.dao.HPCReportsDAO;
import com.quotation.model.HPCReportsModel;
import java.util.List;

public class HPCReportsAction
extends ActionSupport
implements ModelDriven {
    private HPCReportsModel hpcReports = new HPCReportsModel();
    private List<HPCReportsModel> hpcReports1;

    public HPCReportsModel getHpcReports() {
        return this.hpcReports;
    }

    public void setHpcReports(HPCReportsModel hpcReports) {
        this.hpcReports = hpcReports;
    }

    public List<HPCReportsModel> getHpcReports1() {
        return this.hpcReports1;
    }

    public void setHpcReports1(List<HPCReportsModel> hpcReports1) {
        this.hpcReports1 = hpcReports1;
    }

    public String execute() {
        return "success";
    }

    public String fetchHPCReportsDetails() {
        this.hpcReports1 = new HPCReportsDAO().fetchHPCReportsDetails(this.hpcReports);
        String response = this.hpcReports1.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.hpcReports;
    }
}

