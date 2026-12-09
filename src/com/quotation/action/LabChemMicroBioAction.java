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
import com.quotation.dao.LabChemMicroBioDAO;
import com.quotation.model.LabChemMicroBioModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class LabChemMicroBioAction
extends ActionSupport
implements ModelDriven {
    private LabChemMicroBioModel labChemicalMicro = new LabChemMicroBioModel();
    private List<LabChemMicroBioModel> labchemicalbiology;
    private List<LabChemMicroBioModel> labchemicalbiology1;
    private List<LabChemMicroBioModel> labchemicalbiology2;
    private List<LabChemMicroBioModel> labchemicalbiology3;
    private List<LabChemMicroBioModel> labchemicalbiology4;
    private List<LabChemMicroBioModel> labchemicalbiology5;
    private List<LabChemMicroBioModel> labchemicalbiology6;
    private List<LabChemMicroBioModel> labchemicalbiology7;
    private List<LabChemMicroBioModel> labchemicalbiology8;
    private List<LabChemMicroBioModel> labchemicalbiology9;
    private List<LabChemMicroBioModel> labchemicalbiology10;
    private List<LabChemMicroBioModel> labchemicalbiology11;

    public List<LabChemMicroBioModel> getLabchemicalbiology6() {
        return this.labchemicalbiology6;
    }

    public void setLabchemicalbiology6(List<LabChemMicroBioModel> labchemicalbiology6) {
        this.labchemicalbiology6 = labchemicalbiology6;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology7() {
        return this.labchemicalbiology7;
    }

    public void setLabchemicalbiology7(List<LabChemMicroBioModel> labchemicalbiology7) {
        this.labchemicalbiology7 = labchemicalbiology7;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology8() {
        return this.labchemicalbiology8;
    }

    public void setLabchemicalbiology8(List<LabChemMicroBioModel> labchemicalbiology8) {
        this.labchemicalbiology8 = labchemicalbiology8;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology9() {
        return this.labchemicalbiology9;
    }

    public void setLabchemicalbiology9(List<LabChemMicroBioModel> labchemicalbiology9) {
        this.labchemicalbiology9 = labchemicalbiology9;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology10() {
        return this.labchemicalbiology10;
    }

    public void setLabchemicalbiology10(List<LabChemMicroBioModel> labchemicalbiology10) {
        this.labchemicalbiology10 = labchemicalbiology10;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology11() {
        return this.labchemicalbiology11;
    }

    public void setLabchemicalbiology11(List<LabChemMicroBioModel> labchemicalbiology11) {
        this.labchemicalbiology11 = labchemicalbiology11;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology() {
        return this.labchemicalbiology;
    }

    public void setLabchemicalbiology(List<LabChemMicroBioModel> labchemicalbiology) {
        this.labchemicalbiology = labchemicalbiology;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology1() {
        return this.labchemicalbiology1;
    }

    public void setLabchemicalbiology1(List<LabChemMicroBioModel> labchemicalbiology1) {
        this.labchemicalbiology1 = labchemicalbiology1;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology2() {
        return this.labchemicalbiology2;
    }

    public void setLabchemicalbiology2(List<LabChemMicroBioModel> labchemicalbiology2) {
        this.labchemicalbiology2 = labchemicalbiology2;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology3() {
        return this.labchemicalbiology3;
    }

    public void setLabchemicalbiology3(List<LabChemMicroBioModel> labchemicalbiology3) {
        this.labchemicalbiology3 = labchemicalbiology3;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology4() {
        return this.labchemicalbiology4;
    }

    public void setLabchemicalbiology4(List<LabChemMicroBioModel> labchemicalbiology4) {
        this.labchemicalbiology4 = labchemicalbiology4;
    }

    public String execute() {
        return "success";
    }

    public String insert_lab_chemical_microbiology() {
        int i = new LabChemMicroBioDAO().insert_lab_chemical_microbiology(this.labChemicalMicro);
        String response = i > 0 ? "success" : "success";
        return response;
    }

    public String fetchLab_chemical_microbiology() {
        this.labchemicalbiology5 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology5(this.labChemicalMicro);
        this.labchemicalbiology4 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology4(this.labChemicalMicro);
        this.labchemicalbiology3 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology3(this.labChemicalMicro);
        this.labchemicalbiology2 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology2(this.labChemicalMicro);
        this.labchemicalbiology1 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology1(this.labChemicalMicro);
        this.labchemicalbiology = new LabChemMicroBioDAO().fetchLab_chemical_microbiology(this.labChemicalMicro);
        String response = this.labchemicalbiology.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateLCMDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lcmid = request.getParameter("update_lcm_id");
        int i = new LabChemMicroBioDAO().updateLCMDetails(this.labChemicalMicro, lcmid);
        String response = i > 0 ? "success" : "success";
        return response;
    }

    public String fetchForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lcmid = request.getParameter("updatelcm_id");
        this.labchemicalbiology6 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology6(this.labChemicalMicro, lcmid);
        this.labchemicalbiology7 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology71(this.labChemicalMicro, lcmid);
        this.labchemicalbiology8 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology8(this.labChemicalMicro, lcmid);
        this.labchemicalbiology9 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology9(this.labChemicalMicro, lcmid);
        this.labchemicalbiology10 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology10(this.labChemicalMicro, lcmid);
        this.labchemicalbiology11 = new LabChemMicroBioDAO().fetchLab_chemical_microbiology11(this.labChemicalMicro, lcmid);
        String response = this.labchemicalbiology6.size() > 0 ? "success" : "fail";
        return response;
    }

    public String deleteLCMDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lcmid = request.getParameter("updatelcm_id");
        int i = new LabChemMicroBioDAO().deleteLCMDetails(this.labChemicalMicro, lcmid);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.labChemicalMicro;
    }

    public LabChemMicroBioModel getLabChemicalMicro() {
        return this.labChemicalMicro;
    }

    public void setLabChemicalMicro(LabChemMicroBioModel labChemicalMicro) {
        this.labChemicalMicro = labChemicalMicro;
    }

    public List<LabChemMicroBioModel> getLabchemicalbiology5() {
        return this.labchemicalbiology5;
    }

    public void setLabchemicalbiology5(List<LabChemMicroBioModel> labchemicalbiology5) {
        this.labchemicalbiology5 = labchemicalbiology5;
    }
}

