/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.InstallationDAO;
import com.master.model.InstallationModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;

public class InstallationAction
extends ActionSupport
implements ModelDriven {
    private InstallationModel installatiomn = new InstallationModel();

    public InstallationModel getInstallatiomn() {
        return this.installatiomn;
    }

    public void setInstallatiomn(InstallationModel installatiomn) {
        this.installatiomn = installatiomn;
    }

    public String execute() {
        return "success";
    }

    public String insert_installation_details() {
        int i = new InstallationDAO().insert_installation_details(this.installatiomn);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.installatiomn;
    }
}

