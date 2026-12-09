/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.Company_Master_Bean;
import com.master.dao.SupplierMasterDAO;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class SupplierMasterAction
extends ActionSupport
implements ModelDriven {
    private Company_Master_Bean suppliermaster = new Company_Master_Bean();
    private List<Company_Master_Bean> listofsupplier;

    public List<Company_Master_Bean> getListofsupplier() {
        return this.listofsupplier;
    }

    public void setListofsupplier(List<Company_Master_Bean> listofsupplier) {
        this.listofsupplier = listofsupplier;
    }

    public Company_Master_Bean getSuppliermaster() {
        return this.suppliermaster;
    }

    public void setSuppliermaster(Company_Master_Bean suppliermaster) {
        this.suppliermaster = suppliermaster;
    }

    public String execute() {
        return "success";
    }

    public String insertCompanyMaster() {
        String response = new SupplierMasterDAO().insertCompanyMaster(this.suppliermaster);
        response = response != null ? "success" : "fail";
        return response;
    }

    public String fetchSupplierDetails() {
        String response = null;
        try {
            new SupplierMasterDAO();
            this.listofsupplier = SupplierMasterDAO.fetchCompanyReport();
            response = this.listofsupplier.size() > 0 ? "success" : "fail";
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return response;
    }

    public Object getModel() {
        return this.suppliermaster;
    }
}

