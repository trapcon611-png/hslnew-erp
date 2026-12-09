/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.quotation.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.ROWaterTPDAO;
import com.quotation.model.ROWaterTPModel;
import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class ROWaterTPAction
extends ActionSupport
implements ModelDriven {
    private ROWaterTPModel rowater = new ROWaterTPModel();
    private List<ROWaterTPModel> roWatertp;
    private List<ROWaterTPModel> roWatertp1;
    private List<ROWaterTPModel> roWatertp2;
    private List<ROWaterTPModel> roWatertp3;
    private List<ROWaterTPModel> roWatertp4;
    private List<ROWaterTPModel> roWatertp5;
    private String checkQuotation_name;

    public List<ROWaterTPModel> getRoWatertp3() {
        return this.roWatertp3;
    }

    public void setRoWatertp3(List<ROWaterTPModel> roWatertp3) {
        this.roWatertp3 = roWatertp3;
    }

    public List<ROWaterTPModel> getRoWatertp4() {
        return this.roWatertp4;
    }

    public void setRoWatertp4(List<ROWaterTPModel> roWatertp4) {
        this.roWatertp4 = roWatertp4;
    }

    public List<ROWaterTPModel> getRoWatertp5() {
        return this.roWatertp5;
    }

    public void setRoWatertp5(List<ROWaterTPModel> roWatertp5) {
        this.roWatertp5 = roWatertp5;
    }

    public List<ROWaterTPModel> getRoWatertp2() {
        return this.roWatertp2;
    }

    public void setRoWatertp2(List<ROWaterTPModel> roWatertp2) {
        this.roWatertp2 = roWatertp2;
    }

    public List<ROWaterTPModel> getRoWatertp1() {
        return this.roWatertp1;
    }

    public void setRoWatertp1(List<ROWaterTPModel> roWatertp1) {
        this.roWatertp1 = roWatertp1;
    }

    public String execute() {
        return "success";
    }

    public String fetchROConfiguration() {
        this.roWatertp = new ROWaterTPDAO().fetchROConfiguration(this.rowater);
        this.roWatertp1 = new ROWaterTPDAO().fetchROConfiguration1(this.rowater);
        this.roWatertp2 = new ROWaterTPDAO().fetchROConfiguration2(this.rowater);
        this.roWatertp3 = new ROWaterTPDAO().fetchROConfiguration3(this.rowater);
        this.roWatertp4 = new ROWaterTPDAO().fetchROConfiguration4(this.rowater);
        this.roWatertp5 = new ROWaterTPDAO().fetchROConfiguration5(this.rowater);
        System.out.println("max grid 5:" + this.roWatertp5.size());
        System.out.println("max grid 4:" + this.roWatertp4.size());
        System.out.println("max grid 3:" + this.roWatertp3.size());
        System.out.println("max grid 2:" + this.roWatertp2.size());
        System.out.println("max grid 1:" + this.roWatertp1.size());
        String response = this.roWatertp.size() > 0 ? "success" : "fail";
        return response;
    }

    public String insert_ro_water_plant() throws IOException {
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = new ROWaterTPDAO().insert_ro_water_tp(this.rowater);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String checkQuotationName() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String quotation_name = request.getParameter("quotation_name");
        this.checkQuotation_name = new ROWaterTPDAO().checkQuotationName(this.rowater, quotation_name);
        String response = this.checkQuotation_name.equals("Name Of Quotation Already Exits!") ? "success" : "fail";
        return response;
    }

    public String updateROWaterTP() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String ro_id = request.getParameter("ro_id");
        int i = new ROWaterTPDAO().updateROWaterTP(this.rowater, ro_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteRoWatertp() {
        String response;
        HttpServletRequest request = ServletActionContext.getRequest();
        String ro_id = request.getParameter("quotation_id");
        System.out.println("ro_id:" + ro_id);
        int i = new ROWaterTPDAO().deleteRoWatertp(this.rowater, ro_id);
        if (i > 0) {
            System.out.println("success");
            response = "success";
        } else {
            System.out.println("fail");
            response = "fail";
        }
        return response;
    }

    public Object getModel() {
        return this.rowater;
    }

    public ROWaterTPModel getRowater() {
        return this.rowater;
    }

    public void setRowater(ROWaterTPModel rowater) {
        this.rowater = rowater;
    }

    public List<ROWaterTPModel> getRoWatertp() {
        return this.roWatertp;
    }

    public void setRoWatertp(List<ROWaterTPModel> roWatertp) {
        this.roWatertp = roWatertp;
    }

    public String getCheckQuotation_name() {
        return this.checkQuotation_name;
    }

    public void setCheckQuotation_name(String checkQuotation_name) {
        this.checkQuotation_name = checkQuotation_name;
    }
}

