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
import com.quotation.dao.ShrinkMachineDAO;
import com.quotation.model.ShrinkMachineModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class ShrinkMachineAction
extends ActionSupport
implements ModelDriven {
    private ShrinkMachineModel shrinkmachine = new ShrinkMachineModel();
    private List<ShrinkMachineModel> shrinkmachine1;
    private List<ShrinkMachineModel> shrinkmachine2;
    private List<ShrinkMachineModel> shrinkmachine3;
    private List<ShrinkMachineModel> shrinkmachine4;
    private List<ShrinkMachineModel> shrinkmachine5;
    private List<ShrinkMachineModel> shrinkmachine6;

    public List<ShrinkMachineModel> getShrinkmachine4() {
        return this.shrinkmachine4;
    }

    public void setShrinkmachine4(List<ShrinkMachineModel> shrinkmachine4) {
        this.shrinkmachine4 = shrinkmachine4;
    }

    public List<ShrinkMachineModel> getShrinkmachine5() {
        return this.shrinkmachine5;
    }

    public void setShrinkmachine5(List<ShrinkMachineModel> shrinkmachine5) {
        this.shrinkmachine5 = shrinkmachine5;
    }

    public List<ShrinkMachineModel> getShrinkmachine6() {
        return this.shrinkmachine6;
    }

    public void setShrinkmachine6(List<ShrinkMachineModel> shrinkmachine6) {
        this.shrinkmachine6 = shrinkmachine6;
    }

    public String execute() {
        return "success";
    }

    public List<ShrinkMachineModel> getShrinkmachine1() {
        return this.shrinkmachine1;
    }

    public void setShrinkmachine1(List<ShrinkMachineModel> shrinkmachine1) {
        this.shrinkmachine1 = shrinkmachine1;
    }

    public List<ShrinkMachineModel> getShrinkmachine2() {
        return this.shrinkmachine2;
    }

    public void setShrinkmachine2(List<ShrinkMachineModel> shrinkmachine2) {
        this.shrinkmachine2 = shrinkmachine2;
    }

    public List<ShrinkMachineModel> getShrinkmachine3() {
        return this.shrinkmachine3;
    }

    public void setShrinkmachine3(List<ShrinkMachineModel> shrinkmachine3) {
        this.shrinkmachine3 = shrinkmachine3;
    }

    public String insert_shrinkMachineMaster() {
        int i = new ShrinkMachineDAO().insert_shrink_machine(this.shrinkmachine);
        String response = i > 0 ? "success" : "success";
        return response;
    }

    public String fetchShrinkMachineMaster() {
        this.shrinkmachine3 = new ShrinkMachineDAO().fetchShrinkMachineMaster2(this.shrinkmachine);
        this.shrinkmachine2 = new ShrinkMachineDAO().fetchShrinkMachineMaster1(this.shrinkmachine);
        this.shrinkmachine1 = new ShrinkMachineDAO().fetchShrinkMachineMaster(this.shrinkmachine);
        String response = this.shrinkmachine1.size() > 0 ? "success" : "success";
        return response;
    }

    public String fetchForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String shrinkId = request.getParameter("shrink_id");
        this.shrinkmachine4 = new ShrinkMachineDAO().fetchShrinkMachineMaster4(this.shrinkmachine, shrinkId);
        this.shrinkmachine5 = new ShrinkMachineDAO().fetchShrinkMachineMaster5(this.shrinkmachine, shrinkId);
        this.shrinkmachine6 = new ShrinkMachineDAO().fetchShrinkMachineMaster6(this.shrinkmachine, shrinkId);
        String response = this.shrinkmachine4.size() > 0 ? "success" : "success";
        return response;
    }

    public String updateShrinkMC() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String shrinkId = request.getParameter("update_shrink_id");
        int i = new ShrinkMachineDAO().updateShrinkMC(this.shrinkmachine, shrinkId);
        String response = i > 0 ? "success" : "success";
        return response;
    }

    public String deleteShrinkMachine() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String shrinkId = request.getParameter("shrink_id");
        int i = new ShrinkMachineDAO().deleteShrinkMachine(this.shrinkmachine, shrinkId);
        String response = i > 0 ? "success" : "success";
        return response;
    }

    public Object getModel() {
        return this.shrinkmachine;
    }

    public ShrinkMachineModel getShrinkmachine() {
        return this.shrinkmachine;
    }

    public void setShrinkmachine(ShrinkMachineModel shrinkmachine) {
        this.shrinkmachine = shrinkmachine;
    }
}

