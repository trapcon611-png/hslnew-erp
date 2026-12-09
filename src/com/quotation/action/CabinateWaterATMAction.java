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
import com.quotation.dao.CabinateWaterATMDAO;
import com.quotation.model.CabinateWaterATMModel;

public class CabinateWaterATMAction
extends ActionSupport
implements ModelDriven {
    private CabinateWaterATMModel cabinateWaterAtm = new CabinateWaterATMModel();

    public CabinateWaterATMModel getCabinateWaterAtm() {
        return this.cabinateWaterAtm;
    }

    public void setCabinateWaterAtm(CabinateWaterATMModel cabinateWaterAtm) {
        this.cabinateWaterAtm = cabinateWaterAtm;
    }

    public String execute() {
        return "success";
    }

    public String insert_cabinate_water_atm() {
        int i = new CabinateWaterATMDAO().insert_cabinate_water_atm(this.cabinateWaterAtm);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.cabinateWaterAtm;
    }
}

