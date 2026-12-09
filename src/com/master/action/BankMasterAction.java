/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.BankMasterDAO;
import com.master.model.BankMasterModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;

public class BankMasterAction
extends ActionSupport
implements ModelDriven {
    private BankMasterModel bankmastermodel = new BankMasterModel();
    private List<BankMasterModel> fetchBankMaster;

    public List<BankMasterModel> getFetchBankMaster() {
        return this.fetchBankMaster;
    }

    public void setFetchBankMaster(List<BankMasterModel> fetchBankMaster) {
        this.fetchBankMaster = fetchBankMaster;
    }

    public BankMasterModel getBankmastermodel() {
        return this.bankmastermodel;
    }

    public void setBankmastermodel(BankMasterModel bankmastermodel) {
        this.bankmastermodel = bankmastermodel;
    }

    public String execute() {
        return "success";
    }

    public String insert_bank_master_details() {
        int i = new BankMasterDAO().insert_bank_details(this.bankmastermodel);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchBankMaster() {
        this.fetchBankMaster = new BankMasterDAO().fetchBankMaster(this.bankmastermodel);
        String response = this.fetchBankMaster != null ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.bankmastermodel;
    }
}

