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
import com.quotation.dao.LPCReportsDAO;
import com.quotation.model.LPCReportsModel;
import java.util.List;

public class LPCReportsAction
extends ActionSupport
implements ModelDriven {
    private LPCReportsModel lpcReporst = new LPCReportsModel();
    private List<LPCReportsModel> lpcReports;

    public LPCReportsModel getLpcReporst() {
        return this.lpcReporst;
    }

    public void setLpcReporst(LPCReportsModel lpcReporst) {
        this.lpcReporst = lpcReporst;
    }

    public List<LPCReportsModel> getLpcReports() {
        return this.lpcReports;
    }

    public void setLpcReports(List<LPCReportsModel> lpcReports) {
        this.lpcReports = lpcReports;
    }

    public String execute() {
        return "success";
    }

    public String fetchLPCReportsDetails() {
        this.lpcReports = new LPCReportsDAO().fetchLPCReportsDetails(this.lpcReporst);
        String response = this.lpcReports.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.lpcReporst;
    }
}

