/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.ReadyDAO;
import com.master.model.ReadyModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;

public class ReadyAction
extends ActionSupport
implements ModelDriven {
    private ReadyModel readyModel = new ReadyModel();

    public ReadyModel getReadyModel() {
        return this.readyModel;
    }

    public void setReadyModel(ReadyModel readyModel) {
        this.readyModel = readyModel;
    }

    public String execute() {
        return "success";
    }

    public String insert_ready_details() {
        int i = new ReadyDAO().insert_ready_details(this.readyModel);
        String rsponse = i > 0 ? "success" : "fail";
        return rsponse;
    }

    public Object getModel() {
        return this.readyModel;
    }
}

