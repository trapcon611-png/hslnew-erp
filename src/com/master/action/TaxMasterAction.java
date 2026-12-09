/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.action;

import com.master.dao.TaxMasterDAO;
import com.master.model.TaxMasterModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class TaxMasterAction
extends ActionSupport
implements ModelDriven {
    private TaxMasterModel taxmodel = new TaxMasterModel();
    private List<TaxMasterModel> fetchTaxRepo;
    private List<TaxMasterModel> fetchForUpdate;

    public List<TaxMasterModel> getFetchForUpdate() {
        return this.fetchForUpdate;
    }

    public void setFetchForUpdate(List<TaxMasterModel> fetchForUpdate) {
        this.fetchForUpdate = fetchForUpdate;
    }

    public List<TaxMasterModel> getFetchTaxRepo() {
        return this.fetchTaxRepo;
    }

    public void setFetchTaxRepo(List<TaxMasterModel> fetchTaxRepo) {
        this.fetchTaxRepo = fetchTaxRepo;
    }

    public TaxMasterModel getTaxmodel() {
        return this.taxmodel;
    }

    public void setTaxmodel(TaxMasterModel taxmodel) {
        this.taxmodel = taxmodel;
    }

    public String execute() {
        return "success";
    }

    public String insert_tax_master() {
        int i = new TaxMasterDAO().insert_tax_master(this.taxmodel);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchTaxReports() {
        this.fetchTaxRepo = new TaxMasterDAO().fetchTaxReports(this.taxmodel);
        String response = this.fetchTaxRepo.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int tax_id = Integer.parseInt(request.getParameter("tax_id"));
        this.fetchForUpdate = new TaxMasterDAO().fetchForUpdate(this.taxmodel, tax_id);
        String response = this.fetchForUpdate.size() > 0 ? "success" : "fail";
        return response;
    }

    public String UpdateTaxMaster() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int update_tax_id = Integer.parseInt(request.getParameter("update_id"));
        int i = new TaxMasterDAO().updateTaxMaster(this.taxmodel, update_tax_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteTax() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int tax_id = Integer.parseInt(request.getParameter("tax_id"));
        int i = new TaxMasterDAO().deleteTax(this.taxmodel, tax_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.taxmodel;
    }
}

