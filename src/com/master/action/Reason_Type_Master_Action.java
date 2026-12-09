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
import com.master.dao.Reason_Type_Master_Dao;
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

public class Reason_Type_Master_Action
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

    public String insertReasonTypeMaster() throws SQLException, ParseException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String response = new Reason_Type_Master_Dao().insertReasonTypeMaster(this.bin, bean);
        response = response.equals("Already") ? "already" : (response.equals("success") ? "success" : "fail");
        return response;
    }

    public String execute() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String displayReasonTypeMaster() throws SQLException, ParseException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.ProductReport = new Reason_Type_Master_Dao().displayReasonTypeMaster(bean);
        return "display";
    }

    public String editReasonTypeMaster() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String id = request.getParameter("id");
        this.ProductReport = new Reason_Type_Master_Dao().displayReasonTypeMasterEdit(bean, id);
        String response = this.ProductReport.size() > 0 ? "editReasonTypeMaster" : "fail";
        return response;
    }

    public String updateReasonTypeMaster() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        List<TransportBean> ss = Reason_Type_Master_Dao.updateReasonTypeMaster(this.bin, bean);
        this.ProductReport = new Reason_Type_Master_Dao().displayReasonTypeMaster(bean);
        return "updateReasonTypeMaster";
    }

    public String deleteReasonTypeMaster() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String id = request.getParameter("id");
        String delete = Reason_Type_Master_Dao.deleteReasonTypeMaster(this.bin, bean, id);
        this.ProductReport = new Reason_Type_Master_Dao().displayReasonTypeMaster(bean);
        return "deleteReasonTypeMaster";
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

