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
import com.quotation.dao.AutoCasePackerRepoDAO;
import com.quotation.model.AutoCasePackerRepoModel;
import java.util.List;

public class AutoCasePackeRepoAction
extends ActionSupport
implements ModelDriven {
    private AutoCasePackerRepoModel autocasepacker = new AutoCasePackerRepoModel();
    private List<AutoCasePackerRepoModel> autocasepacker1;

    public AutoCasePackerRepoModel getAutocasepacker() {
        return this.autocasepacker;
    }

    public void setAutocasepacker(AutoCasePackerRepoModel autocasepacker) {
        this.autocasepacker = autocasepacker;
    }

    public List<AutoCasePackerRepoModel> getAutocasepacker1() {
        return this.autocasepacker1;
    }

    public void setAutocasepacker1(List<AutoCasePackerRepoModel> autocasepacker1) {
        this.autocasepacker1 = autocasepacker1;
    }

    public String execute() {
        return "success";
    }

    public String fetchAutocasePackerreports() {
        this.autocasepacker1 = new AutoCasePackerRepoDAO().fetchAutocasePackerreports();
        String response = this.autocasepacker1.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.autocasepacker;
    }
}

