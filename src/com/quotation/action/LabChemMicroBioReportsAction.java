/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.quotation.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.LabChemMicroBioREportsDAO;
import com.quotation.model.LabChemMicroBioReportsModel;
import java.util.List;

public class LabChemMicroBioReportsAction
extends ActionSupport
implements ModelDriven {
    private LabChemMicroBioReportsModel lab = new LabChemMicroBioReportsModel();
    private List<LabChemMicroBioReportsModel> labList;

    public LabChemMicroBioReportsModel getLab() {
        return this.lab;
    }

    public void setLab(LabChemMicroBioReportsModel lab) {
        this.lab = lab;
    }

    public List<LabChemMicroBioReportsModel> getLabList() {
        return this.labList;
    }

    public void setLabList(List<LabChemMicroBioReportsModel> labList) {
        this.labList = labList;
    }

    public String execute() {
        return "success";
    }

    public String fetchLabChemicalMicrobiology() {
        this.labList = new LabChemMicroBioREportsDAO().fetchLabChemicalMicrobiology(this.lab);
        String response = this.labList.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return null;
    }
}

