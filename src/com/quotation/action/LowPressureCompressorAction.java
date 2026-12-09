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
import com.quotation.dao.LowPressureCompressorDAO;
import com.quotation.model.LowPressureCompressorModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class LowPressureCompressorAction
extends ActionSupport
implements ModelDriven {
    private LowPressureCompressorModel lowPressureCompressor = new LowPressureCompressorModel();
    private List<LowPressureCompressorModel> lowPressureCompressure;
    private List<LowPressureCompressorModel> lowPressureCompressure1;
    private List<LowPressureCompressorModel> lowPressureCompressure2;
    private List<LowPressureCompressorModel> lowPressureCompressure3;
    private List<LowPressureCompressorModel> lowPressureCompressure4;
    private List<LowPressureCompressorModel> lowPressureCompressure5;

    public List<LowPressureCompressorModel> getLowPressureCompressure3() {
        return this.lowPressureCompressure3;
    }

    public void setLowPressureCompressure3(List<LowPressureCompressorModel> lowPressureCompressure3) {
        this.lowPressureCompressure3 = lowPressureCompressure3;
    }

    public List<LowPressureCompressorModel> getLowPressureCompressure4() {
        return this.lowPressureCompressure4;
    }

    public void setLowPressureCompressure4(List<LowPressureCompressorModel> lowPressureCompressure4) {
        this.lowPressureCompressure4 = lowPressureCompressure4;
    }

    public List<LowPressureCompressorModel> getLowPressureCompressure5() {
        return this.lowPressureCompressure5;
    }

    public void setLowPressureCompressure5(List<LowPressureCompressorModel> lowPressureCompressure5) {
        this.lowPressureCompressure5 = lowPressureCompressure5;
    }

    public List<LowPressureCompressorModel> getLowPressureCompressure() {
        return this.lowPressureCompressure;
    }

    public void setLowPressureCompressure(List<LowPressureCompressorModel> lowPressureCompressure) {
        this.lowPressureCompressure = lowPressureCompressure;
    }

    public List<LowPressureCompressorModel> getLowPressureCompressure1() {
        return this.lowPressureCompressure1;
    }

    public void setLowPressureCompressure1(List<LowPressureCompressorModel> lowPressureCompressure1) {
        this.lowPressureCompressure1 = lowPressureCompressure1;
    }

    public List<LowPressureCompressorModel> getLowPressureCompressure2() {
        return this.lowPressureCompressure2;
    }

    public void setLowPressureCompressure2(List<LowPressureCompressorModel> lowPressureCompressure2) {
        this.lowPressureCompressure2 = lowPressureCompressure2;
    }

    public String execute() {
        return "success";
    }

    public String insert_lowPressureCompressorMaster() {
        int i = new LowPressureCompressorDAO().insert_lowPressureCompressorMaster(this.lowPressureCompressor);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchLowPressureCompressure() {
        this.lowPressureCompressure2 = new LowPressureCompressorDAO().fetchLowPressureCompressure2(this.lowPressureCompressor);
        this.lowPressureCompressure1 = new LowPressureCompressorDAO().fetchLowPressureCompressure1(this.lowPressureCompressor);
        this.lowPressureCompressure = new LowPressureCompressorDAO().fetchLowPressureCompressure(this.lowPressureCompressor);
        String response = this.lowPressureCompressure.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lpc_id = request.getParameter("lpc_id");
        this.lowPressureCompressure3 = new LowPressureCompressorDAO().fetchLowPressureCompressure3(this.lowPressureCompressor, lpc_id);
        this.lowPressureCompressure4 = new LowPressureCompressorDAO().fetchLowPressureCompressure4(this.lowPressureCompressor, lpc_id);
        this.lowPressureCompressure5 = new LowPressureCompressorDAO().fetchLowPressureCompressure5(this.lowPressureCompressor, lpc_id);
        String response = this.lowPressureCompressure3.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateLPCDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lpc_id = request.getParameter("update_id");
        int i = new LowPressureCompressorDAO().updateLPCDetails(this.lowPressureCompressor, lpc_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteLPCDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lpc_id = request.getParameter("lpc_id");
        int i = new LowPressureCompressorDAO().deleteLPCDetails(this.lowPressureCompressor, lpc_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.lowPressureCompressor;
    }

    public LowPressureCompressorModel getLowPressureCompressor() {
        return this.lowPressureCompressor;
    }

    public void setLowPressureCompressor(LowPressureCompressorModel lowPressureCompressor) {
        this.lowPressureCompressor = lowPressureCompressor;
    }
}

