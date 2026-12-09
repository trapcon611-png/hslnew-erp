/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 */
package com.quotation.action;

import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.ROReportsDAO;
import com.quotation.model.ROModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

public class ROReportsAction
extends ActionSupport
implements ModelDriven {
    private ROModel ro_name = new ROModel();
    private List<ROModel> roWatertp;
    private List<ROModel> roWatertp1;
    private List<ROModel> roWatertp2;
    private List<ROModel> roWatertp3;
    private List<ROModel> roWatertp4;
    private List<ROModel> roWatertp5;
    private List<ROModel> roList;

    public List<ROModel> getRoWatertp() {
        return this.roWatertp;
    }

    public void setRoWatertp(List<ROModel> roWatertp) {
        this.roWatertp = roWatertp;
    }

    public List<ROModel> getRoWatertp1() {
        return this.roWatertp1;
    }

    public void setRoWatertp1(List<ROModel> roWatertp1) {
        this.roWatertp1 = roWatertp1;
    }

    public List<ROModel> getRoWatertp2() {
        return this.roWatertp2;
    }

    public void setRoWatertp2(List<ROModel> roWatertp2) {
        this.roWatertp2 = roWatertp2;
    }

    public List<ROModel> getRoWatertp3() {
        return this.roWatertp3;
    }

    public void setRoWatertp3(List<ROModel> roWatertp3) {
        this.roWatertp3 = roWatertp3;
    }

    public List<ROModel> getRoWatertp4() {
        return this.roWatertp4;
    }

    public void setRoWatertp4(List<ROModel> roWatertp4) {
        this.roWatertp4 = roWatertp4;
    }

    public List<ROModel> getRoWatertp5() {
        return this.roWatertp5;
    }

    public void setRoWatertp5(List<ROModel> roWatertp5) {
        this.roWatertp5 = roWatertp5;
    }

    public ROModel getRo_name() {
        return this.ro_name;
    }

    public void setRo_name(ROModel ro_name) {
        this.ro_name = ro_name;
    }

    public List<ROModel> getRoList() {
        return this.roList;
    }

    public void setRoList(List<ROModel> roList) {
        this.roList = roList;
    }

    public String execute() {
        return "success";
    }

    public String fetchReports() {
        this.roList = new ROReportsDAO().fetch_roReports(this.ro_name);
        System.out.println("ro_name max size:" + this.roList.size());
        String response = this.roList.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchROConfiguration() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String quotation_id = request.getParameter("quotation_id");
        System.out.println("update Quotation_id:" + quotation_id);
        this.roWatertp = new ROReportsDAO().fetchROConfiguration(this.ro_name, quotation_id);
        this.roWatertp1 = new ROReportsDAO().fetchROConfiguration1(this.ro_name, quotation_id);
        this.roWatertp2 = new ROReportsDAO().fetchROConfiguration2(this.ro_name, quotation_id);
        this.roWatertp3 = new ROReportsDAO().fetchROConfiguration3(this.ro_name, quotation_id);
        this.roWatertp4 = new ROReportsDAO().fetchROConfiguration4(this.ro_name, quotation_id);
        this.roWatertp5 = new ROReportsDAO().fetchROConfiguration5(this.ro_name, quotation_id);
        System.out.println("max grid 5:" + this.roWatertp5.size());
        System.out.println("max grid 4:" + this.roWatertp4.size());
        System.out.println("max grid 3:" + this.roWatertp3.size());
        System.out.println("max grid 2:" + this.roWatertp2.size());
        System.out.println("max grid 1:" + this.roWatertp1.size());
        String response = this.roWatertp.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.ro_name;
    }
}

