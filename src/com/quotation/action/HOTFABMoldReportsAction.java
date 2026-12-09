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
import com.quotation.dao.HotFABMoldReportsDAO;
import com.quotation.model.HOTFABMoldReportsModel;
import java.util.List;

public class HOTFABMoldReportsAction
extends ActionSupport
implements ModelDriven {
    private HOTFABMoldReportsModel hotfab = new HOTFABMoldReportsModel();
    private List<HOTFABMoldReportsModel> hotfabReports;

    public HOTFABMoldReportsModel getHotfab() {
        return this.hotfab;
    }

    public void setHotfab(HOTFABMoldReportsModel hotfab) {
        this.hotfab = hotfab;
    }

    public List<HOTFABMoldReportsModel> getHotfabReports() {
        return this.hotfabReports;
    }

    public void setHotfabReports(List<HOTFABMoldReportsModel> hotfabReports) {
        this.hotfabReports = hotfabReports;
    }

    public String execute() {
        return "success";
    }

    public String fetchHotFabMoldingDetails() {
        this.hotfabReports = new HotFABMoldReportsDAO().fetchHotFabMoldingDetails(this.hotfab);
        String response = this.hotfabReports.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return null;
    }
}

