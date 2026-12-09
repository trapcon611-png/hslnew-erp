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
import com.quotation.dao.AboutWaterATMDAO;
import com.quotation.model.AboutWaterATMModel;

public class AboutWaterATMAction
extends ActionSupport
implements ModelDriven {
    private AboutWaterATMModel aboutWaterATM = new AboutWaterATMModel();

    public AboutWaterATMModel getAboutWaterATM() {
        return this.aboutWaterATM;
    }

    public void setAboutWaterATM(AboutWaterATMModel aboutWaterATM) {
        this.aboutWaterATM = aboutWaterATM;
    }

    public String execute() {
        return "success";
    }

    public String insert_aboutWaterATM() {
        int i = new AboutWaterATMDAO().insert_aboutWaterATM(this.aboutWaterATM);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.aboutWaterATM;
    }
}

