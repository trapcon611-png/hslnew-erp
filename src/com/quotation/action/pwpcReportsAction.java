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
import com.quotation.dao.pwpcReportsDAO;
import com.quotation.model.pwpcReportsModel;
import java.util.List;

public class pwpcReportsAction
extends ActionSupport
implements ModelDriven {
    private pwpcReportsModel pwpc = new pwpcReportsModel();
    private List<pwpcReportsModel> pwpc_list;

    public pwpcReportsModel getPwpc() {
        return this.pwpc;
    }

    public void setPwpc(pwpcReportsModel pwpc) {
        this.pwpc = pwpc;
    }

    public List<pwpcReportsModel> getPwpc_list() {
        return this.pwpc_list;
    }

    public void setPwpc_list(List<pwpcReportsModel> pwpc_list) {
        this.pwpc_list = pwpc_list;
    }

    public String execute() {
        return "success";
    }

    public String fetchPWPCReports() {
        this.pwpc_list = new pwpcReportsDAO().fetchPWPCReports(this.pwpc);
        String response = this.pwpc_list.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.pwpc;
    }
}

