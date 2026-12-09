/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.login.loginAction;

import com.Factory.ServiceFactory;
import com.Service.LoginService;
import com.dao.Impl.Authorization;
import com.login.loginDao.LoginDAO;
import com.login.loginModel.userinfo;
import com.master.dao.DeliveryDoneDao;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.Map;
import org.apache.struts2.interceptor.SessionAware;

public class LoginAction
extends ActionSupport
implements ModelDriven,
SessionAware {
    private userinfo userinfo = new userinfo();
    private String total_outstanding = "";
    private String graph1;
    private String graph2;
    private String graph3;
    private String graph4;
    private String graph5;
    private String graph6;
    private String graph7;
    private String graph8;
    private String graph9;
    private String graph10;
    Map session;

    public String getTotal_outstanding() {
        return this.total_outstanding;
    }

    public void setTotal_outstanding(String total_outstanding) {
        this.total_outstanding = total_outstanding;
    }

    public userinfo getUserinfo() {
        return this.userinfo;
    }

    public void setUserinfo(userinfo userinfo2) {
        this.userinfo = userinfo2;
    }

    public String getAccess() throws Exception {
        System.out.println("check=" + this.userinfo.getUsername());
        ServiceFactory factory = ServiceFactory.getInstance();
        LoginService loginservice = factory.getLoginService();
        userinfo loginbean = loginservice.loginService(this.userinfo.getUsername(), this.userinfo.getPassword());
        System.out.println("ok3" + loginbean.getInvaliduser());
        if (loginbean.getInvaliduser() == "0" || loginbean.getInvaliduser() == "1") {
            userinfo lb = loginbean;
            lb.setUsername(loginbean.getUsername());
            Authorization a = new Authorization();
            System.out.println("qqqqqqqqqqqqqqq===" + loginbean.getType());
            this.session = ActionContext.getContext().getSession();
            this.session.put("USER_PROFILE", loginbean);
            this.session.put("username", loginbean.getUsername());
            this.session.put("type", loginbean.getType());
            System.out.println("test check");
            Map menus = a.menu(lb);
            System.out.println("test check1");
            if (menus != null) {
                this.session.put("menus", menus);
            }
            this.total_outstanding = new LoginDAO().getTotalOutstanding();
            try {
                this.graph1 = new DeliveryDoneDao().getBusinessGraph();
                this.graph2 = new DeliveryDoneDao().getOrderLostGraph();
                this.graph3 = new DeliveryDoneDao().getResourceEnquiryGraph();
                this.graph4 = new DeliveryDoneDao().getResourceEnquiryGraph1();
                this.graph5 = new DeliveryDoneDao().businessGraph();
                this.graph6 = new DeliveryDoneDao().eximyGraph();
                this.graph7 = new DeliveryDoneDao().eximyGraph1();
                this.graph8 = new DeliveryDoneDao().eximyGraph123();
            }
            catch (Exception e1) {
                e1.printStackTrace();
            }
            if (loginbean.getInvaliduser() == "1") {
                return "success";
            }
            return "SUCCESSV";
        }
        if (loginbean.getInvaliduser().equals("invalidusername")) {
            return "ERRORUSERNAME";
        }
        return "error";
    }

    public String getdashboard() {
        try {
            this.graph1 = new DeliveryDoneDao().getBusinessGraph();
            this.graph2 = new DeliveryDoneDao().getOrderLostGraph();
            this.graph3 = new DeliveryDoneDao().getResourceEnquiryGraph();
            this.graph4 = new DeliveryDoneDao().getResourceEnquiryGraph1();
            this.total_outstanding = new LoginDAO().getTotalOutstanding();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String getLogout() {
        return "success";
    }

    public Object getModel() {
        return this.userinfo;
    }

    public String getGraph1() {
        return this.graph1;
    }

    public void setGraph1(String graph1) {
        this.graph1 = graph1;
    }

    public String getGraph2() {
        return this.graph2;
    }

    public void setGraph2(String graph2) {
        this.graph2 = graph2;
    }

    public String getGraph3() {
        return this.graph3;
    }

    public void setGraph3(String graph3) {
        this.graph3 = graph3;
    }

    public String getGraph4() {
        return this.graph4;
    }

    public void setGraph4(String graph4) {
        this.graph4 = graph4;
    }

    public String getGraph5() {
        return this.graph5;
    }

    public void setGraph5(String graph5) {
        this.graph5 = graph5;
    }

    public String getGraph6() {
        return this.graph6;
    }

    public void setGraph6(String graph6) {
        this.graph6 = graph6;
    }

    public String getGraph7() {
        return this.graph7;
    }

    public void setGraph7(String graph7) {
        this.graph7 = graph7;
    }

    public String getGraph8() {
        return this.graph8;
    }

    public void setGraph8(String graph8) {
        this.graph8 = graph8;
    }

    public String getGraph9() {
        return this.graph9;
    }

    public void setGraph9(String graph9) {
        this.graph9 = graph9;
    }

    public String getGraph10() {
        return this.graph10;
    }

    public void setGraph10(String graph10) {
        this.graph10 = graph10;
    }

    public Map getSession() {
        return this.session;
    }

    public void setSession(Map session) {
        this.session = session;
    }
}

