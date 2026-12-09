/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.DCDAO;
import com.master.model.DCModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;

public class DCAction
extends ActionSupport
implements ModelDriven {
    private DCModel dc_model = new DCModel();

    public DCModel getDc_model() {
        return this.dc_model;
    }

    public void setDc_model(DCModel dc_model) {
        this.dc_model = dc_model;
    }

    public String execute() {
        return "success";
    }

    public String insert_dc_details() {
        int i = new DCDAO().insert_dc_details(this.dc_model);
        String response = i > 0 ? "success" : "success";
        return response;
    }

    public Object getModel() {
        return this.dc_model;
    }
}

