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
import com.quotation.dao.ShrinkMachineReportsDAO;
import com.quotation.model.ShrinkMachineReportsModel;
import java.util.List;

public class ShrinkMachineReportsAction
extends ActionSupport
implements ModelDriven {
    private ShrinkMachineReportsModel shrinkmcreports = new ShrinkMachineReportsModel();
    private List<ShrinkMachineReportsModel> shmcreports;

    public ShrinkMachineReportsModel getShrinkmcreports() {
        return this.shrinkmcreports;
    }

    public void setShrinkmcreports(ShrinkMachineReportsModel shrinkmcreports) {
        this.shrinkmcreports = shrinkmcreports;
    }

    public List<ShrinkMachineReportsModel> getShmcreports() {
        return this.shmcreports;
    }

    public void setShmcreports(List<ShrinkMachineReportsModel> shmcreports) {
        this.shmcreports = shmcreports;
    }

    public String execute() {
        return "success";
    }

    public String fetchShrinkMachineDetails() {
        this.shmcreports = new ShrinkMachineReportsDAO().fetchShrinkMachineDetails(this.shrinkmcreports);
        String response = this.shmcreports.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.shrinkmcreports;
    }
}

