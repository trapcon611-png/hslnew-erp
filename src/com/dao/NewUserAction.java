/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.dao;

import com.Factory.ServiceFactory;
import com.Service.NewUserService;
import com.ValuesToBean.NewUserActionToNewUserBean;
import com.login.loginModel.NewUserBean;
import com.login.loginModel.userinfo;
import com.opensymphony.xwork2.ActionSupport;
import java.sql.SQLException;
import java.util.Map;
import org.apache.struts2.interceptor.SessionAware;

public class NewUserAction
extends ActionSupport
implements SessionAware {
    private Map session;
    private String username;
    private String password;
    private String role_name;
    private String email;
    private String address;
    private String contact_no;
    private String zone_name;
    private String office_name;
    private String dept_name;
    private String city_name;
    private String dealerCode;

    public String getDealerCode() {
        return this.dealerCode;
    }

    public void setDealerCode(String dealerCode) {
        this.dealerCode = dealerCode;
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole_name() {
        return this.role_name;
    }

    public void setRole_name(String role_name) {
        this.role_name = role_name;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact_no() {
        return this.contact_no;
    }

    public void setContact_no(String contact_no) {
        this.contact_no = contact_no;
    }

    public String getZone_name() {
        return this.zone_name;
    }

    public void setZone_name(String zone_name) {
        this.zone_name = zone_name;
    }

    public String getOffice_name() {
        return this.office_name;
    }

    public void setOffice_name(String office_name) {
        this.office_name = office_name;
    }

    public String getDept_name() {
        return this.dept_name;
    }

    public void setDept_name(String dept_name) {
        this.dept_name = dept_name;
    }

    public Map getSession() {
        return this.session;
    }

    public void setSession(Map session) {
        this.session = session;
    }

    public String execute() throws SQLException {
        userinfo lb;
        NewUserBean nub;
        ServiceFactory factory = ServiceFactory.getInstance();
        NewUserService newuserservice = factory.getNewUserService();
        int status = newuserservice.newUserService(nub = new NewUserActionToNewUserBean().setvalues(this), lb = (userinfo)this.session.get("USER_PROFILE"));
        if (status == 1) {
            return "success";
        }
        return "error";
    }

    public void setCity_name(String city_name) {
        this.city_name = city_name;
    }

    public String getCity_name() {
        return this.city_name;
    }
}

