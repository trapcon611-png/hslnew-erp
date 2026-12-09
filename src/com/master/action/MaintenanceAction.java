/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.action;

import com.master.dao.MaintenanceDao;
import com.master.model.MaintenanceModel;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class MaintenanceAction
extends ActionSupport
implements ModelDriven {
    private MaintenanceModel maintenancetmodel = new MaintenanceModel();
    private String vehicle_no;
    private List<MaintenanceModel> maintenanceDetails;

    public String getVehicle_no() {
        return this.vehicle_no;
    }

    public void setVehicle_no(String vehicle_no) {
        this.vehicle_no = vehicle_no;
    }

    public List<MaintenanceModel> getMaintenanceDetails() {
        return this.maintenanceDetails;
    }

    public void setMaintenanceDetails(List<MaintenanceModel> maintenanceDetails) {
        this.maintenanceDetails = maintenanceDetails;
    }

    public String insert_maintenance_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String response = "";
        try {
            response = new MaintenanceDao().insertMaintenanceDetails(this.maintenancetmodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return response;
    }

    public MaintenanceModel getMaintenancetmodel() {
        return this.maintenancetmodel;
    }

    public void setMaintenancetmodel(MaintenanceModel maintenancetmodel) {
        this.maintenancetmodel = maintenancetmodel;
    }

    public String maintenanceForm() {
        return "success";
    }

    public String fetchMaintenanceDetails() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String vehicle_no = request.getParameter("vehicle_no");
        System.out.println("Vehicle no :" + vehicle_no);
        this.maintenanceDetails = new MaintenanceDao().fetchMaintenanceDetails(vehicle_no);
        System.out.println("Size -- -- - " + this.maintenanceDetails.size());
        String response = this.maintenanceDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchMaintenanceDetails1() {
        return "success";
    }

    public Object getModel() {
        return this.maintenancetmodel;
    }
}

