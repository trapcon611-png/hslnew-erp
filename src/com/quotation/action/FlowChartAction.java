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
import com.quotation.dao.FlowChartDAO;
import com.quotation.model.FlowChartModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class FlowChartAction
extends ActionSupport
implements ModelDriven {
    private FlowChartModel flowChart = new FlowChartModel();
    private List<FlowChartModel> flowChart1;
    private List<FlowChartModel> flowChart2;

    public List<FlowChartModel> getFlowChart2() {
        return this.flowChart2;
    }

    public void setFlowChart2(List<FlowChartModel> flowChart2) {
        this.flowChart2 = flowChart2;
    }

    public String execute() {
        return "success";
    }

    public String insert_flowChart_details() {
        int i = new FlowChartDAO().insert_flowChart_details(this.flowChart);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchFlowChartDetails() {
        this.flowChart1 = new FlowChartModel().fetchFlowChartDetails(this.flowChart);
        System.out.println("flowchart:" + this.flowChart1.size());
        String response = this.flowChart1.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String flowcharts_id = request.getParameter("flowCharts_id");
        this.flowChart2 = new FlowChartModel().fetchForUpdate(this.flowChart, flowcharts_id);
        String response = this.flowChart2.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateFlowCharts() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String flowcharts_id = request.getParameter("update_flowCharts");
        int i = new FlowChartModel().updateFlowCharts(this.flowChart, flowcharts_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteFlowCharts() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String flowcharts_id = request.getParameter("flowCharts_id");
        int i = new FlowChartModel().deleteFlowCharts(this.flowChart, flowcharts_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.flowChart;
    }

    public FlowChartModel getFlowChart() {
        return this.flowChart;
    }

    public void setFlowChart(FlowChartModel flowChart) {
        this.flowChart = flowChart;
    }

    public List<FlowChartModel> getFlowChart1() {
        return this.flowChart1;
    }

    public void setFlowChart1(List<FlowChartModel> flowChart1) {
        this.flowChart1 = flowChart1;
    }
}

