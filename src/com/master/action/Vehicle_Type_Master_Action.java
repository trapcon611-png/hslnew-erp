/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 *  org.apache.struts2.interceptor.ServletRequestAware
 */
package com.master.action;

import com.login.loginModel.userinfo;
import com.master.dao.Vehicle_Type_Master_Dao;
import com.master.model.TransportBean;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;

public class Vehicle_Type_Master_Action
extends ActionSupport
implements ModelDriven<TransportBean>,
ServletRequestAware {
    private static final long serialVersionUID = 1L;
    HttpServletRequest request;
    private TransportBean bin = new TransportBean();
    private List<TransportBean> ProductReport = new ArrayList<TransportBean>();
    private Map session;
    private String price1;

    public void setServletRequest(HttpServletRequest request) {
        this.request = request;
    }

    public String insertVehicleTypeMaster() throws SQLException, ParseException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String response = new Vehicle_Type_Master_Dao().insertVehicleTypeMaster(this.bin, bean);
        response = response.equals("Already") ? "already" : (response.equals("success") ? "success" : "fail");
        return response;
    }

    public String execute() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String displayVehicleTypeMaster() throws SQLException, ParseException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.ProductReport = new Vehicle_Type_Master_Dao().displayVehicleTypeMaster(bean);
        return "display";
    }

    public String editVehicleTypeMaster() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String id = request.getParameter("id");
        this.ProductReport = new Vehicle_Type_Master_Dao().displayVehicleTypeMasterEdit(bean, id);
        String response = this.ProductReport.size() > 0 ? "editVehicleTypeMaster" : "fail";
        return response;
    }

    public String updateVehicleTypeMaster() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        List<TransportBean> ss = Vehicle_Type_Master_Dao.updateVehicleTypeMaster(this.bin, bean);
        this.ProductReport = new Vehicle_Type_Master_Dao().displayVehicleTypeMaster(bean);
        return "updateVehicleTypeMaster";
    }

    public String deleteVehicleTypeMaster() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String id = request.getParameter("id");
        String delete = Vehicle_Type_Master_Dao.deleteVehicleTypeMaster(this.bin, bean, id);
        this.ProductReport = new Vehicle_Type_Master_Dao().displayVehicleTypeMaster(bean);
        return "deleteVehicleTypeMaster";
    }

    public String getPrice1() {
        return this.price1;
    }

    public void setPrice1(String price1) {
        this.price1 = price1;
    }

    public Map getSession() {
        return this.session;
    }

    public void setSession(Map session) {
        this.session = session;
    }

    public HttpServletRequest getRequest() {
        return this.request;
    }

    public void setRequest(HttpServletRequest request) {
        this.request = request;
    }

    public TransportBean getBin() {
        return this.bin;
    }

    public void setBin(TransportBean bin) {
        this.bin = bin;
    }

    public List<TransportBean> getProductReport() {
        return this.ProductReport;
    }

    public void setProductReport(List<TransportBean> productReport) {
        this.ProductReport = productReport;
    }

    public TransportBean getModel() {
        return this.bin;
    }
}

