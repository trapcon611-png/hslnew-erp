/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.GatePassDAO;
import com.master.model.GatePassModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;

public class GatePassAction
extends ActionSupport
implements ModelDriven {
    private GatePassModel gatepassmodel = new GatePassModel();

    public GatePassModel getGatepassmodel() {
        return this.gatepassmodel;
    }

    public void setGatepassmodel(GatePassModel gatepassmodel) {
        this.gatepassmodel = gatepassmodel;
    }

    public String insert_gate_pass_master() {
        int i = new GatePassDAO().insertGatePassMaster(this.gatepassmodel);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String execute() {
        return "success";
    }

    public Object getModel() {
        return this.gatepassmodel;
    }
}

