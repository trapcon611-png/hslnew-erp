/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 */
package com.master.action;

import com.master.dao.MAterialReceivedDAO;
import com.master.model.MaterialReceivedModel;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

public class MaterialReceivedAction
extends ActionSupport
implements ModelDriven {
    private MaterialReceivedModel materialReceived = new MaterialReceivedModel();
    private MaterialReceivedModel mrm;
    List<MaterialReceivedModel> material_Received_model123 = new ArrayList<MaterialReceivedModel>();
    private String po;

    public MaterialReceivedModel getMrm() {
        return this.mrm;
    }

    public void setMrm(MaterialReceivedModel mrm) {
        this.mrm = mrm;
    }

    public List<MaterialReceivedModel> getMaterial_Received_model123() {
        return this.material_Received_model123;
    }

    public void setMaterial_Received_model123(List<MaterialReceivedModel> material_Received_model123) {
        this.material_Received_model123 = material_Received_model123;
    }

    public String getPo() {
        return this.po;
    }

    public void setPo(String po) {
        this.po = po;
    }

    public MaterialReceivedModel getMaterialReceived() {
        return this.materialReceived;
    }

    public void setMaterialReceived(MaterialReceivedModel materialReceived) {
        this.materialReceived = materialReceived;
    }

    public String execute() {
        return "success";
    }

    public String insert_material_received_details() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String pono = request.getParameter("purchase_po_no");
        this.material_Received_model123 = new MAterialReceivedDAO().insert_material_details(pono, this.materialReceived);
        this.po = pono;
        return "success";
    }

    public String materialinsert() throws SQLException {
        String status = new MAterialReceivedDAO().insertMaterialDetails(this.mrm);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public Object getModel() {
        return this.materialReceived;
    }
}

