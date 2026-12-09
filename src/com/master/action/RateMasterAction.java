/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.RateMasterDao;
import com.master.model.RateMasterModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;

public class RateMasterAction
extends ActionSupport
implements ModelDriven {
    private RateMasterModel rate_modal = new RateMasterModel();
    private List<RateMasterModel> rate_modalDetails;
    private List<RateMasterModel> vtype;

    public RateMasterModel getRate_modal() {
        return this.rate_modal;
    }

    public void setRate_modal(RateMasterModel rate_modal) {
        this.rate_modal = rate_modal;
    }

    public List<RateMasterModel> getVtype() {
        return this.vtype;
    }

    public void setVtype(List<RateMasterModel> vtype) {
        this.vtype = vtype;
    }

    public List<RateMasterModel> getRate_modalDetails() {
        return this.rate_modalDetails;
    }

    public void setRate_modalDetails(List<RateMasterModel> rate_modalDetails) {
        this.rate_modalDetails = rate_modalDetails;
    }

    public String rateMaster() {
        this.vtype = new RateMasterDao().fetchCityMasterDetails();
        return "success";
    }

    public String fetchRateMasterDetails() {
        this.rate_modalDetails = new RateMasterDao().fetchRateMasterDetails(this.rate_modal);
        String response = this.rate_modalDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.rate_modal;
    }
}

