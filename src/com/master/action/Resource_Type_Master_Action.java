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
import com.master.dao.Resource_Type_Master_Dao;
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

public class Resource_Type_Master_Action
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

    public String insertResourceTypeMaster() throws SQLException, ParseException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String response = new Resource_Type_Master_Dao().insertResourceTypeMaster(this.bin, bean);
        response = response.equals("Already") ? "already" : (response.equals("success") ? "success" : "fail");
        return response;
    }

    public String execute() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String displayResourceTypeMaster() throws SQLException, ParseException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.ProductReport = new Resource_Type_Master_Dao().displayResourceTypeMaster(bean);
        return "display";
    }

    public String editResourceTypeMaster() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String id = request.getParameter("id");
        this.ProductReport = new Resource_Type_Master_Dao().displayResourceTypeMasterEdit(bean, id);
        String response = this.ProductReport.size() > 0 ? "editResourceTypeMaster" : "fail";
        return response;
    }

    public String updateResourceTypeMaster() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        List<TransportBean> ss = Resource_Type_Master_Dao.updateResourceTypeMaster(this.bin, bean);
        this.ProductReport = new Resource_Type_Master_Dao().displayResourceTypeMaster(bean);
        return "updateResourceTypeMaster";
    }

    public String deleteResourceTypeMaster() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String id = request.getParameter("id");
        String delete = Resource_Type_Master_Dao.deleteResourceTypeMaster(this.bin, bean, id);
        this.ProductReport = new Resource_Type_Master_Dao().displayResourceTypeMaster(bean);
        return "deleteResourceTypeMaster";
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

