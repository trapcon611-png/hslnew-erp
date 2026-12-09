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
import com.quotation.dao.FABLabellingMachineDAO;
import com.quotation.model.FABLabellingMachineModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class FABLabellingMachineAction
extends ActionSupport
implements ModelDriven {
    private FABLabellingMachineModel FABLabellingMachine = new FABLabellingMachineModel();
    private List<FABLabellingMachineModel> fablabelingmc1;
    private List<FABLabellingMachineModel> fablabelingmc2;
    private List<FABLabellingMachineModel> fablabelingmc3;
    private List<FABLabellingMachineModel> fablabelingmc4;
    private List<FABLabellingMachineModel> fablabelingmc5;
    private List<FABLabellingMachineModel> fablabelingmc6;

    public List<FABLabellingMachineModel> getFablabelingmc4() {
        return this.fablabelingmc4;
    }

    public void setFablabelingmc4(List<FABLabellingMachineModel> fablabelingmc4) {
        this.fablabelingmc4 = fablabelingmc4;
    }

    public List<FABLabellingMachineModel> getFablabelingmc5() {
        return this.fablabelingmc5;
    }

    public void setFablabelingmc5(List<FABLabellingMachineModel> fablabelingmc5) {
        this.fablabelingmc5 = fablabelingmc5;
    }

    public List<FABLabellingMachineModel> getFablabelingmc6() {
        return this.fablabelingmc6;
    }

    public void setFablabelingmc6(List<FABLabellingMachineModel> fablabelingmc6) {
        this.fablabelingmc6 = fablabelingmc6;
    }

    public List<FABLabellingMachineModel> getFablabelingmc1() {
        return this.fablabelingmc1;
    }

    public void setFablabelingmc1(List<FABLabellingMachineModel> fablabelingmc1) {
        this.fablabelingmc1 = fablabelingmc1;
    }

    public List<FABLabellingMachineModel> getFablabelingmc2() {
        return this.fablabelingmc2;
    }

    public void setFablabelingmc2(List<FABLabellingMachineModel> fablabelingmc2) {
        this.fablabelingmc2 = fablabelingmc2;
    }

    public List<FABLabellingMachineModel> getFablabelingmc3() {
        return this.fablabelingmc3;
    }

    public void setFablabelingmc3(List<FABLabellingMachineModel> fablabelingmc3) {
        this.fablabelingmc3 = fablabelingmc3;
    }

    public String execute() {
        return "success";
    }

    public String insert_FABLabellingMachine() {
        int i = new FABLabellingMachineDAO().insert_FABLabellingMachine(this.FABLabellingMachine);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchFabLabelingMC() {
        this.fablabelingmc3 = new FABLabellingMachineDAO().fetchFabLabelingMC2(this.FABLabellingMachine);
        this.fablabelingmc2 = new FABLabellingMachineDAO().fetchFabLabelingMC1(this.FABLabellingMachine);
        this.fablabelingmc1 = new FABLabellingMachineDAO().fetchFabLabelingMC(this.FABLabellingMachine);
        System.out.println("max Size:" + this.fablabelingmc1.size());
        String response = this.fablabelingmc1.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchFABLabelingForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String fablabeling = request.getParameter("labeling_id");
        this.fablabelingmc4 = new FABLabellingMachineDAO().fetchFabLabelingMC4(this.FABLabellingMachine, fablabeling);
        this.fablabelingmc5 = new FABLabellingMachineDAO().fetchFabLabelingMC5(this.FABLabellingMachine, fablabeling);
        this.fablabelingmc6 = new FABLabellingMachineDAO().fetchFabLabelingMC6(this.FABLabellingMachine, fablabeling);
        String response = this.fablabelingmc4.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateFABLabelingMC() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String fablabeling = request.getParameter("update_fablabelingId");
        int i = new FABLabellingMachineDAO().updateFABLabelingMC(this.FABLabellingMachine, fablabeling);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteFABLabelingmc() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_id = request.getParameter("labeling_id");
        int i = new FABLabellingMachineDAO().deleteFABLabelingmc(this.FABLabellingMachine, delete_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.FABLabellingMachine;
    }

    public FABLabellingMachineModel getFABLabellingMachine() {
        return this.FABLabellingMachine;
    }

    public void setFABLabellingMachine(FABLabellingMachineModel fABLabellingMachine) {
        this.FABLabellingMachine = fABLabellingMachine;
    }
}

