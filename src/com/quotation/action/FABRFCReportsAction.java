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
import com.quotation.dao.FABRFCReportsDAO;
import com.quotation.model.FABRFCReportsModel;
import java.util.List;

public class FABRFCReportsAction
extends ActionSupport
implements ModelDriven {
    private FABRFCReportsModel fabrfc = new FABRFCReportsModel();
    private List<FABRFCReportsModel> fabrfc1;

    public FABRFCReportsModel getFabrfc() {
        return this.fabrfc;
    }

    public void setFabrfc(FABRFCReportsModel fabrfc) {
        this.fabrfc = fabrfc;
    }

    public List<FABRFCReportsModel> getFabrfc1() {
        return this.fabrfc1;
    }

    public void setFabrfc1(List<FABRFCReportsModel> fabrfc1) {
        this.fabrfc1 = fabrfc1;
    }

    public String execute() {
        return "success";
    }

    public String fetchFABRFCReports() {
        this.fabrfc1 = new FABRFCReportsDAO().fetchFABRFCReports(this.fabrfc);
        String response = this.fabrfc1.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.fabrfc;
    }
}

