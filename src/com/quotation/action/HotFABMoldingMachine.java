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
import com.quotation.dao.HotFABMoldingMachineDAO;
import com.quotation.model.HotFABMoldingMachineModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class HotFABMoldingMachine
extends ActionSupport
implements ModelDriven {
    private HotFABMoldingMachineModel hotfabmoldingmc = new HotFABMoldingMachineModel();
    private List<HotFABMoldingMachineModel> hotfabmolding;
    private List<HotFABMoldingMachineModel> hotfabmolding1;
    private List<HotFABMoldingMachineModel> hotfabmolding2;
    private List<HotFABMoldingMachineModel> hotfabmolding3;
    private List<HotFABMoldingMachineModel> hotfabmolding4;
    private List<HotFABMoldingMachineModel> hotfabmolding5;
    private List<HotFABMoldingMachineModel> hotfabmolding6;
    private List<HotFABMoldingMachineModel> hotfabmolding7;

    public List<HotFABMoldingMachineModel> getHotfabmolding4() {
        return this.hotfabmolding4;
    }

    public void setHotfabmolding4(List<HotFABMoldingMachineModel> hotfabmolding4) {
        this.hotfabmolding4 = hotfabmolding4;
    }

    public List<HotFABMoldingMachineModel> getHotfabmolding5() {
        return this.hotfabmolding5;
    }

    public void setHotfabmolding5(List<HotFABMoldingMachineModel> hotfabmolding5) {
        this.hotfabmolding5 = hotfabmolding5;
    }

    public List<HotFABMoldingMachineModel> getHotfabmolding6() {
        return this.hotfabmolding6;
    }

    public void setHotfabmolding6(List<HotFABMoldingMachineModel> hotfabmolding6) {
        this.hotfabmolding6 = hotfabmolding6;
    }

    public List<HotFABMoldingMachineModel> getHotfabmolding7() {
        return this.hotfabmolding7;
    }

    public void setHotfabmolding7(List<HotFABMoldingMachineModel> hotfabmolding7) {
        this.hotfabmolding7 = hotfabmolding7;
    }

    public List<HotFABMoldingMachineModel> getHotfabmolding1() {
        return this.hotfabmolding1;
    }

    public void setHotfabmolding1(List<HotFABMoldingMachineModel> hotfabmolding1) {
        this.hotfabmolding1 = hotfabmolding1;
    }

    public List<HotFABMoldingMachineModel> getHotfabmolding2() {
        return this.hotfabmolding2;
    }

    public void setHotfabmolding2(List<HotFABMoldingMachineModel> hotfabmolding2) {
        this.hotfabmolding2 = hotfabmolding2;
    }

    public List<HotFABMoldingMachineModel> getHotfabmolding3() {
        return this.hotfabmolding3;
    }

    public void setHotfabmolding3(List<HotFABMoldingMachineModel> hotfabmolding3) {
        this.hotfabmolding3 = hotfabmolding3;
    }

    public List<HotFABMoldingMachineModel> getHotfabmolding() {
        return this.hotfabmolding;
    }

    public void setHotfabmolding(List<HotFABMoldingMachineModel> hotfabmolding) {
        this.hotfabmolding = hotfabmolding;
    }

    public String execute() {
        return "success";
    }

    public String insert_hot_fabmoldingmc() {
        int i = new HotFABMoldingMachineDAO().insert_hot_fab_moldingmc(this.hotfabmoldingmc);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchHotFABModlingMC() {
        this.hotfabmolding3 = new HotFABMoldingMachineDAO().fetchHotFABModlingMC3(this.hotfabmoldingmc);
        this.hotfabmolding2 = new HotFABMoldingMachineDAO().fetchHotFABModlingMC2(this.hotfabmoldingmc);
        this.hotfabmolding1 = new HotFABMoldingMachineDAO().fetchHotFABModlingMC1(this.hotfabmoldingmc);
        this.hotfabmolding = new HotFABMoldingMachineDAO().fetchHotFABModlingMC(this.hotfabmoldingmc);
        String response = this.hotfabmolding.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateHOTFAVMolding() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String hotfabmolding_id = request.getParameter("hotfabmolding_id");
        this.hotfabmolding4 = new HotFABMoldingMachineDAO().fetchHotFABModlingMC4(this.hotfabmoldingmc, hotfabmolding_id);
        this.hotfabmolding5 = new HotFABMoldingMachineDAO().fetchHotFABModlingMC5(this.hotfabmoldingmc, hotfabmolding_id);
        this.hotfabmolding6 = new HotFABMoldingMachineDAO().fetchHotFABModlingMC6(this.hotfabmoldingmc, hotfabmolding_id);
        this.hotfabmolding7 = new HotFABMoldingMachineDAO().fetchHotFABModlingMC7(this.hotfabmoldingmc, hotfabmolding_id);
        String response = this.hotfabmolding4.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateHOTFABMoldingMc() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String hotfabmolding_id = request.getParameter("update_hotfabmolding_id");
        int i = new HotFABMoldingMachineDAO().updateHOTFABMoldingMc(this.hotfabmoldingmc, hotfabmolding_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteHOTFABMoldingmc() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String hotfabmolding_id = request.getParameter("hotfabmolding_id");
        int i = new HotFABMoldingMachineDAO().deleteHOTFABMoldingmc(this.hotfabmoldingmc, hotfabmolding_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.hotfabmoldingmc;
    }

    public HotFABMoldingMachineModel getHotfabmoldingmc() {
        return this.hotfabmoldingmc;
    }

    public void setHotfabmoldingmc(HotFABMoldingMachineModel hotfabmoldingmc) {
        this.hotfabmoldingmc = hotfabmoldingmc;
    }
}

