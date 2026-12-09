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

import com.master.dao.TransporterMasterDao;
import com.master.model.TransporterModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class TransporterMasterAction
extends ActionSupport
implements ModelDriven {
    private TransporterModel transportermodel = new TransporterModel();

    public String insert_transporter_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = 0;
        try {
            i = new TransporterMasterDao().insert_transporter_Details(this.transportermodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : (i == -1 ? "already" : "fail");
        return response;
    }

    public String update_transporter_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_transporter = request.getParameter("transporter_id");
        System.out.println("update:" + update_transporter);
        System.out.println("transporter name : " + this.transportermodel.getTransporter_name());
        int i = new TransporterMasterDao().update_transporter_details(this.transportermodel, update_transporter);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.transportermodel;
    }

    public TransporterModel getTransportermodel() {
        return this.transportermodel;
    }

    public void setTransportermodel(TransporterModel transportermodel) {
        this.transportermodel = transportermodel;
    }
}

