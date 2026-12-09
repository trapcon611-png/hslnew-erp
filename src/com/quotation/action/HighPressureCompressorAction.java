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
import com.quotation.dao.HighPressureCompressorDAO;
import com.quotation.model.HighPressureCompressorModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class HighPressureCompressorAction
extends ActionSupport
implements ModelDriven {
    private HighPressureCompressorModel highpressurecompressor = new HighPressureCompressorModel();
    private List<HighPressureCompressorModel> hpc;
    private List<HighPressureCompressorModel> hpc1;
    private List<HighPressureCompressorModel> hpc2;
    private List<HighPressureCompressorModel> hpc3;
    private List<HighPressureCompressorModel> hpc4;
    private List<HighPressureCompressorModel> hpc5;
    private List<HighPressureCompressorModel> hpc6;
    private List<HighPressureCompressorModel> hpc7;

    public List<HighPressureCompressorModel> getHpc4() {
        return this.hpc4;
    }

    public void setHpc4(List<HighPressureCompressorModel> hpc4) {
        this.hpc4 = hpc4;
    }

    public List<HighPressureCompressorModel> getHpc5() {
        return this.hpc5;
    }

    public void setHpc5(List<HighPressureCompressorModel> hpc5) {
        this.hpc5 = hpc5;
    }

    public List<HighPressureCompressorModel> getHpc6() {
        return this.hpc6;
    }

    public void setHpc6(List<HighPressureCompressorModel> hpc6) {
        this.hpc6 = hpc6;
    }

    public List<HighPressureCompressorModel> getHpc7() {
        return this.hpc7;
    }

    public void setHpc7(List<HighPressureCompressorModel> hpc7) {
        this.hpc7 = hpc7;
    }

    public List<HighPressureCompressorModel> getHpc() {
        return this.hpc;
    }

    public void setHpc(List<HighPressureCompressorModel> hpc) {
        this.hpc = hpc;
    }

    public List<HighPressureCompressorModel> getHpc1() {
        return this.hpc1;
    }

    public void setHpc1(List<HighPressureCompressorModel> hpc1) {
        this.hpc1 = hpc1;
    }

    public List<HighPressureCompressorModel> getHpc2() {
        return this.hpc2;
    }

    public void setHpc2(List<HighPressureCompressorModel> hpc2) {
        this.hpc2 = hpc2;
    }

    public List<HighPressureCompressorModel> getHpc3() {
        return this.hpc3;
    }

    public void setHpc3(List<HighPressureCompressorModel> hpc3) {
        this.hpc3 = hpc3;
    }

    public HighPressureCompressorModel getHighpressurecompressor() {
        return this.highpressurecompressor;
    }

    public void setHighpressurecompressor(HighPressureCompressorModel highpressurecompressor) {
        this.highpressurecompressor = highpressurecompressor;
    }

    public String execute() {
        return "success";
    }

    public String insert_high_pressure_compressormaster() {
        int i = new HighPressureCompressorDAO().insert_high_pressure_compressor(this.highpressurecompressor);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchHPCDetails() {
        this.hpc = new HighPressureCompressorDAO().fetchHPCDetails(this.highpressurecompressor);
        this.hpc1 = new HighPressureCompressorDAO().fetchHPCDetails1(this.highpressurecompressor);
        this.hpc2 = new HighPressureCompressorDAO().fetchHPCDetails2(this.highpressurecompressor);
        this.hpc3 = new HighPressureCompressorDAO().fetchHPCDetails3(this.highpressurecompressor);
        System.out.println("max size of hpc:" + this.hpc.size());
        String response = this.hpc.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String hpcId = request.getParameter("hpc_id");
        this.hpc4 = new HighPressureCompressorDAO().fetchHPCDetails4(this.highpressurecompressor, hpcId);
        this.hpc5 = new HighPressureCompressorDAO().fetchHPCDetails5(this.highpressurecompressor, hpcId);
        this.hpc6 = new HighPressureCompressorDAO().fetchHPCDetails6(this.highpressurecompressor, hpcId);
        this.hpc7 = new HighPressureCompressorDAO().fetchHPCDetails7(this.highpressurecompressor, hpcId);
        String response = this.hpc4.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateHPCDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String hpc_Id = request.getParameter("update_id");
        int i = new HighPressureCompressorDAO().updateHPCDetails(this.highpressurecompressor, hpc_Id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteHPCDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String hpc_Id = request.getParameter("hpc_id");
        int i = new HighPressureCompressorDAO().deleteHPCDetails(this.highpressurecompressor, hpc_Id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.highpressurecompressor;
    }
}

