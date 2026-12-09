/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.action;

import com.master.dao.DesignationMasterDao;
import com.master.model.DesignationModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class DesignationMasterAction
extends ActionSupport
implements ModelDriven {
    private DesignationModel designationmodel = new DesignationModel();

    public String designationMaster() {
        return "success";
    }

    public String insert_designation_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = 0;
        try {
            i = new DesignationMasterDao().insert_designation_Details(this.designationmodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : (i == -1 ? "already" : "fail");
        return response;
    }

    public String update_designation_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_designation = request.getParameter("designation_id");
        System.out.println("update:" + update_designation);
        System.out.println("designation name : " + this.designationmodel.getDesignation_name());
        int i = new DesignationMasterDao().update_designation_details(this.designationmodel, update_designation);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.designationmodel;
    }

    public DesignationModel getDesignationmodel() {
        return this.designationmodel;
    }

    public void setDesignationmodel(DesignationModel designationmodel) {
        this.designationmodel = designationmodel;
    }
}

