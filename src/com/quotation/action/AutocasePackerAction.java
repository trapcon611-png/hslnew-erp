/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.quotation.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.AutocasePackerDAO;
import com.quotation.model.AutocasePackerModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class AutocasePackerAction
extends ActionSupport
implements ModelDriven {
    private AutocasePackerModel autoCasePacker = new AutocasePackerModel();
    private List<AutocasePackerModel> ap;
    private List<AutocasePackerModel> autocasepacker1;
    private List<AutocasePackerModel> ap2;
    private List<AutocasePackerModel> autocasepacker3;

    public List<AutocasePackerModel> getAp2() {
        return this.ap2;
    }

    public void setAp2(List<AutocasePackerModel> ap2) {
        this.ap2 = ap2;
    }

    public List<AutocasePackerModel> getAutocasepacker3() {
        return this.autocasepacker3;
    }

    public void setAutocasepacker3(List<AutocasePackerModel> autocasepacker3) {
        this.autocasepacker3 = autocasepacker3;
    }

    public List<AutocasePackerModel> getAutocasepacker1() {
        return this.autocasepacker1;
    }

    public void setAutocasepacker1(List<AutocasePackerModel> autocasepacker1) {
        this.autocasepacker1 = autocasepacker1;
    }

    public String execute() {
        return "success";
    }

    public String insert_autoCasePacker_master() {
        int i = new AutocasePackerDAO().insert_autoCasePacker_master(this.autoCasePacker);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchAutocasePacker() {
        this.autocasepacker1 = new AutocasePackerDAO().fetchAutocasePacker1(this.autoCasePacker);
        this.ap = new AutocasePackerDAO().fetchAutocasePacker(this.autoCasePacker);
        String response = this.ap.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String autocasepackerId = request.getParameter("autocasepacker_id");
        this.ap2 = new AutocasePackerDAO().fetchAutocasePacker2(this.autoCasePacker, autocasepackerId);
        this.autocasepacker3 = new AutocasePackerDAO().fetchAutocasePacker3(this.autoCasePacker, autocasepackerId);
        String response = this.ap2.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateAutoCasePackerDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String autocasepackerId = request.getParameter("auto_case_id");
        int i = new AutocasePackerDAO().updateAutoCasePackerDetails(this.autoCasePacker, autocasepackerId);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteAutoCasePacker() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String autocasepackerId = request.getParameter("autocasepacker_id");
        int i = new AutocasePackerDAO().deleteAutoCasePacker(this.autoCasePacker, autocasepackerId);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.autoCasePacker;
    }

    public AutocasePackerModel getAutoCasePacker() {
        return this.autoCasePacker;
    }

    public void setAutoCasePacker(AutocasePackerModel autoCasePacker) {
        this.autoCasePacker = autoCasePacker;
    }

    public List<AutocasePackerModel> getAp() {
        return this.ap;
    }

    public void setAp(List<AutocasePackerModel> ap) {
        this.ap = ap;
    }
}

