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
import com.quotation.dao.FABRFCDAO;
import com.quotation.model.FABRFCModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class FABRFCAction
extends ActionSupport
implements ModelDriven {
    private FABRFCModel fabrfc = new FABRFCModel();
    private List<FABRFCModel> fabrfc1;
    private List<FABRFCModel> fabrfc2;
    private List<FABRFCModel> fabrfc3;
    private List<FABRFCModel> fabrfc4;
    private List<FABRFCModel> fabrfc5;
    private List<FABRFCModel> fabrfc6;
    private List<FABRFCModel> fabrfc7;
    private List<FABRFCModel> fabrfc8;
    private List<FABRFCModel> fabrfc9;
    private List<FABRFCModel> fabrfc10;

    public List<FABRFCModel> getFabrfc6() {
        return this.fabrfc6;
    }

    public void setFabrfc6(List<FABRFCModel> fabrfc6) {
        this.fabrfc6 = fabrfc6;
    }

    public List<FABRFCModel> getFabrfc7() {
        return this.fabrfc7;
    }

    public void setFabrfc7(List<FABRFCModel> fabrfc7) {
        this.fabrfc7 = fabrfc7;
    }

    public List<FABRFCModel> getFabrfc8() {
        return this.fabrfc8;
    }

    public void setFabrfc8(List<FABRFCModel> fabrfc8) {
        this.fabrfc8 = fabrfc8;
    }

    public List<FABRFCModel> getFabrfc9() {
        return this.fabrfc9;
    }

    public void setFabrfc9(List<FABRFCModel> fabrfc9) {
        this.fabrfc9 = fabrfc9;
    }

    public List<FABRFCModel> getFabrfc10() {
        return this.fabrfc10;
    }

    public void setFabrfc10(List<FABRFCModel> fabrfc10) {
        this.fabrfc10 = fabrfc10;
    }

    public List<FABRFCModel> getFabrfc5() {
        return this.fabrfc5;
    }

    public void setFabrfc5(List<FABRFCModel> fabrfc5) {
        this.fabrfc5 = fabrfc5;
    }

    public List<FABRFCModel> getFabrfc1() {
        return this.fabrfc1;
    }

    public void setFabrfc1(List<FABRFCModel> fabrfc1) {
        this.fabrfc1 = fabrfc1;
    }

    public List<FABRFCModel> getFabrfc2() {
        return this.fabrfc2;
    }

    public void setFabrfc2(List<FABRFCModel> fabrfc2) {
        this.fabrfc2 = fabrfc2;
    }

    public List<FABRFCModel> getFabrfc3() {
        return this.fabrfc3;
    }

    public void setFabrfc3(List<FABRFCModel> fabrfc3) {
        this.fabrfc3 = fabrfc3;
    }

    public List<FABRFCModel> getFabrfc4() {
        return this.fabrfc4;
    }

    public void setFabrfc4(List<FABRFCModel> fabrfc4) {
        this.fabrfc4 = fabrfc4;
    }

    public String execute() {
        return "success";
    }

    public String insert_fabrfcMaster() {
        int i = new FABRFCDAO().insert_fabrfc_master(this.fabrfc);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetch_fab_rfc_master_details() {
        this.fabrfc1 = new FABRFCDAO().fectrfcMasterDetails(this.fabrfc);
        this.fabrfc2 = new FABRFCDAO().fectrfcMasterDetails1(this.fabrfc);
        this.fabrfc3 = new FABRFCDAO().fectrfcMasterDetails2(this.fabrfc);
        this.fabrfc4 = new FABRFCDAO().fectrfcMasterDetails3(this.fabrfc);
        this.fabrfc5 = new FABRFCDAO().fectrfcMasterDetails4(this.fabrfc);
        System.out.println("max size Of fabrfc001:" + this.fabrfc1.size());
        System.out.println("max size Of fabrfc002:" + this.fabrfc2.size());
        System.out.println("max size Of fabrfc003:" + this.fabrfc3.size());
        String response = this.fabrfc1.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateFABRFCDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String fabrfc_id = request.getParameter("update_id");
        int i = new FABRFCDAO().updateFABRFCDetails(this.fabrfc, fabrfc_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchFABRFCFOrUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String fabrfc_id = request.getParameter("fabrfc_id");
        this.fabrfc6 = new FABRFCDAO().fectrfcMasterDetails6(this.fabrfc, fabrfc_id);
        this.fabrfc7 = new FABRFCDAO().fectrfcMasterDetail7(this.fabrfc, fabrfc_id);
        this.fabrfc8 = new FABRFCDAO().fectrfcMasterDetails8(this.fabrfc, fabrfc_id);
        this.fabrfc9 = new FABRFCDAO().fectrfcMasterDetails9(this.fabrfc, fabrfc_id);
        this.fabrfc10 = new FABRFCDAO().fectrfcMasterDetails10(this.fabrfc, fabrfc_id);
        String response = this.fabrfc6.size() > 0 ? "success" : "fail";
        return response;
    }

    public String deleteFABRFC() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String fabrfc_id = request.getParameter("fabrfc_id");
        int i = new FABRFCDAO().deleteFABRFC(this.fabrfc, fabrfc_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.fabrfc;
    }

    public FABRFCModel getFabrfc() {
        return this.fabrfc;
    }

    public void setFabrfc(FABRFCModel fabrfc) {
        this.fabrfc = fabrfc;
    }
}

