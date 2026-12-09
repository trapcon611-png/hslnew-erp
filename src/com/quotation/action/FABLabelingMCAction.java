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
import com.quotation.dao.FABLAbelingMCDAO;
import com.quotation.model.FABLabelingMCModel;
import java.util.List;

public class FABLabelingMCAction
extends ActionSupport
implements ModelDriven {
    private FABLabelingMCModel fablabelingmc = new FABLabelingMCModel();
    private List<FABLabelingMCModel> fablabel;

    public List<FABLabelingMCModel> getFablabel() {
        return this.fablabel;
    }

    public void setFablabel(List<FABLabelingMCModel> fablabel) {
        this.fablabel = fablabel;
    }

    public String execute() {
        return "success";
    }

    public String fetchFABLabelingmcDetails() {
        this.fablabel = new FABLAbelingMCDAO().fetchFABLabelingmcDetails(this.fablabelingmc);
        System.out.println("fabLabeling:" + this.fablabel.size());
        String response = this.fablabel.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.fablabelingmc;
    }

    public FABLabelingMCModel getFablabelingmc() {
        return this.fablabelingmc;
    }

    public void setFablabelingmc(FABLabelingMCModel fablabelingmc) {
        this.fablabelingmc = fablabelingmc;
    }
}

