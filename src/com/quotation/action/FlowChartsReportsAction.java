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
import com.quotation.dao.FlowChartsReportsDAO;
import com.quotation.model.FlowChartsReportsModel;
import java.util.List;

public class FlowChartsReportsAction
extends ActionSupport
implements ModelDriven {
    private FlowChartsReportsModel flowchartrepo = new FlowChartsReportsModel();
    private List<FlowChartsReportsModel> flowcharts;

    public FlowChartsReportsModel getFlowchartrepo() {
        return this.flowchartrepo;
    }

    public void setFlowchartrepo(FlowChartsReportsModel flowchartrepo) {
        this.flowchartrepo = flowchartrepo;
    }

    public List<FlowChartsReportsModel> getFlowcharts() {
        return this.flowcharts;
    }

    public void setFlowcharts(List<FlowChartsReportsModel> flowcharts) {
        this.flowcharts = flowcharts;
    }

    public String execute() {
        return "success";
    }

    public String fetchFlowchartsReports() {
        this.flowcharts = new FlowChartsReportsDAO().fetchFlowchartsReports(this.flowcharts);
        String response = this.flowcharts.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.flowchartrepo;
    }
}

