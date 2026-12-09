/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.GstTaxMasterDAO;
import com.master.model.GstTaxMasterModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;

public class GstTaxMasterAction
extends ActionSupport
implements ModelDriven {
    private GstTaxMasterModel gsttaxmodel = new GstTaxMasterModel();
    private List<GstTaxMasterModel> fetchGstTaxRepo;

    public List<GstTaxMasterModel> getFetchGstTaxRepo() {
        return this.fetchGstTaxRepo;
    }

    public void setFetchGstTaxRepo(List<GstTaxMasterModel> fetchGstTaxRepo) {
        this.fetchGstTaxRepo = fetchGstTaxRepo;
    }

    public GstTaxMasterModel getGsttaxmodel() {
        return this.gsttaxmodel;
    }

    public void setGsttaxmodel(GstTaxMasterModel gsttaxmodel) {
        this.gsttaxmodel = gsttaxmodel;
    }

    public String execute() {
        return "success";
    }

    public String insert_gst_tax_master() {
        int i = new GstTaxMasterDAO().insert_gstTaxMaster(this.gsttaxmodel);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchGstTaxReports() {
        this.fetchGstTaxRepo = new GstTaxMasterDAO().fetchGstTaxReports(this.gsttaxmodel);
        String response = this.fetchGstTaxRepo.size() > 0 ? "success" : "fails";
        return response;
    }

    public Object getModel() {
        return this.gsttaxmodel;
    }
}

