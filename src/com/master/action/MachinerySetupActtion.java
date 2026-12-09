/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.MachinerySetupDAO;
import com.master.model.MachinerySetupModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;

public class MachinerySetupActtion
extends ActionSupport
implements ModelDriven {
    private MachinerySetupModel machinery_setup = new MachinerySetupModel();
    private List<MachinerySetupModel> machinery_setup1;

    public List<MachinerySetupModel> getMachinery_setup1() {
        return this.machinery_setup1;
    }

    public void setMachinery_setup1(List<MachinerySetupModel> machinery_setup1) {
        this.machinery_setup1 = machinery_setup1;
    }

    public MachinerySetupModel getMachinery_setup() {
        return this.machinery_setup;
    }

    public void setMachinery_setup(MachinerySetupModel machinery_setup) {
        this.machinery_setup = machinery_setup;
    }

    public String execute() {
        return "success";
    }

    public String insert_machinery_details() {
        String response = "";
        int status = new MachinerySetupDAO().insert_machinery_details(this.machinery_setup);
        response = status > 0 ? "success" : "fail";
        return response;
    }

    public String get_machinery_setup_details() {
        String response = "";
        this.machinery_setup1 = new MachinerySetupDAO().fetchnameOfIndex(this.machinery_setup);
        return "success";
    }

    public Object getModel() {
        return this.machinery_setup;
    }
}

