/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.interceptor.ServletRequestAware
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.master.action.LRmodule;

import com.master.dao.LRmodule.LRform_Dao;
import com.master.model.LoginBean;
import com.master.model.estimate_bean;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.interceptor.SessionAware;

public class LR_module_Action
extends ActionSupport
implements ModelDriven<estimate_bean>,
ServletRequestAware,
Serializable,
SessionAware {
    private static final long serialVersionUID = 1L;
    private Map session;
    private estimate_bean prb;
    private estimate_bean purchase_Order_bean;
    private List<estimate_bean> po_details_products = new ArrayList<estimate_bean>();
    private String price;
    private String company_name;
    private String to_date;
    private String lrno;
    private String lrnumber;
    private String lastmonthjccount;
    private String currentmonthjccount;
    private String lastmonthxcoolection;
    private String currmoncoll;
    private String hsn;
    private String lastmonthlvt;
    private String currmonthlvt;
    private String currmonthlvt1;
    private String lastmonthstax;
    private String lastmonthstax1;
    private String cust_name;
    private String currmonthstax;
    private String currmonosbill;
    private String lastpendingjc;
    private String currpendingjc;
    private String alertt;

    public String getLastmonthstax1() {
        return this.lastmonthstax1;
    }

    public void setLastmonthstax1(String lastmonthstax1) {
        this.lastmonthstax1 = lastmonthstax1;
    }

    public Map getSession() {
        return this.session;
    }

    public void setSession(Map session) {
        this.session = session;
    }

    public static long getSerialversionuid() {
        return 1L;
    }

    public String getpmsamount() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String description = request.getParameter("description");
        String qty = request.getParameter("qty");
        this.price = new LRform_Dao().getpmsamount(description, qty, bean);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String Fetchlasmothjobcardcount() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.setLastmonthjccount(new LRform_Dao().getlastmonthjccount(bean));
        return "success";
    }

    public String Fetchcurrmothjobcardcount() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.setCurrentmonthjccount(new LRform_Dao().getcurrentmonthjccount(bean));
        return "success";
    }

    public String Fetlatsmothcollection() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.setLastmonthxcoolection(new LRform_Dao().getlastmonthjcoll(bean));
        return "success";
    }

    public String Fetcurrmothcollection() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.setCurrmoncoll(new LRform_Dao().getcurrmonthjcoll(bean));
        return "success";
    }

    public String Fetlasrmothvat() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.setLastmonthlvt(new LRform_Dao().getlastmonthlvtl(bean));
        return "success";
    }

    public String Fetcurrmothvat() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.currmonthlvt1 = new LRform_Dao().getcurrmonthlvtl(bean);
        System.out.println("currmonthlvt1>>>" + this.currmonthlvt1);
        return "success";
    }

    public String Fetlastrmothstax() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.lastmonthstax1 = new LRform_Dao().getlastmonthstax(bean);
        System.out.println("currmonthlvt11>" + this.lastmonthstax1);
        return "success";
    }

    public String Fetcurrrmothstax() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.setCurrmonthstax(new LRform_Dao().getcurrmonthstax(bean));
        return "success";
    }

    public String Fetcurrrmothosbills() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.setCurrmonosbill(new LRform_Dao().getcurrmonthosbill(bean));
        return "success";
    }

    public String Fetpendingjbc() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.setLastpendingjc(new LRform_Dao().getlastpendingjc(bean));
        return "success";
    }

    public String Fetcurrpendingjbc() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.currpendingjc = new LRform_Dao().getcurrpendingjc(bean);
        System.out.println("currpendingjc" + this.currpendingjc);
        return "success";
    }

    public String Fetcalert() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        this.alertt = new LRform_Dao().getalertt(bean);
        System.out.println("alert" + this.alertt);
        return "success";
    }

    public String Get_datails() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String vehicle_no = request.getParameter("vehicle_no");
        this.price = new LRform_Dao().getvehicle(vehicle_no, bean);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String getpmsamount1purchase() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String description = request.getParameter("description");
        String qty = request.getParameter("qty");
        String btype = request.getParameter("btype");
        String model = request.getParameter("model");
        this.price = new LRform_Dao().getpmsamount1purchase(description, qty, btype, bean, model);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String getpmsamount1() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String description = request.getParameter("description");
        String qty = request.getParameter("qty");
        String btype = request.getParameter("btype");
        this.price = new LRform_Dao().getpmsamount1(description, qty, btype, bean);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String getRemainingAmount() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String emp_name = request.getParameter("emp_name");
        String exp_amount = request.getParameter("exp_amount");
        System.out.println("emp_name: " + emp_name);
        System.out.println("exp_amount: " + exp_amount);
        this.price = new LRform_Dao().getRemainingAmount(emp_name, exp_amount);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String getAddress1() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String transporter_code = request.getParameter("transporter_code");
        String customer_code = request.getParameter("customer_code");
        this.price = new LRform_Dao().getAddress(transporter_code, customer_code);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String gettaxnhsn() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String description = request.getParameter("description");
        this.price = new LRform_Dao().gettaxnhsn(description);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String getjobamount1() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String Vehicle_no = request.getParameter("Vehicle_no");
        this.price = new LRform_Dao().getjobamount1(Vehicle_no, bean);
        return "success";
    }

    public String getjobamountagain() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String invno = request.getParameter("Vehicle_no");
        System.out.println("<<<" + invno);
        this.price = new LRform_Dao().getjobamountagain(invno, bean);
        return "success";
    }

    public String getjobamountagainsales() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String invno = request.getParameter("Vehicle_no");
        System.out.println("<<<" + invno);
        this.price = new LRform_Dao().getjobamountagainsales(invno, bean);
        return "success";
    }

    public String getjobamountagain1() {
        System.out.println("<<<,,,,,,,,,,,,,,,,");
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String estno = request.getParameter("Vehicle_no");
        System.out.println("<<<" + estno);
        this.price = new LRform_Dao().getjobamountagain1(estno, bean);
        return "success";
    }

    public String gettaxpercent() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String model = request.getParameter("taxtype");
        System.out.println("HSN:" + this.hsn);
        return "success";
    }

    public String gettaxpercentxxx() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String model = request.getParameter("model");
        System.out.println("HSN:" + this.hsn);
        return "success";
    }

    public String getpmsvalue1() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String vehicleno1 = request.getParameter("vehicleno1");
        this.price = new LRform_Dao().getpmsvalue1(vehicleno1, bean);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String getpmsvalue1112() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String vehicleno1 = request.getParameter("vehicleno1");
        this.price = new LRform_Dao().getpmsvalue1112(vehicleno1, bean);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String getcustdetails() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String cust_id = request.getParameter("cust_id");
        this.cust_name = new LRform_Dao().getcustname(cust_id);
        return "success";
    }

    public String getbillamount() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String billbo = request.getParameter("billbo");
        System.out.println("kkkkkkkkkkkkkkkk------" + billbo);
        this.price = new LRform_Dao().getbillamount(billbo);
        return "success";
    }

    public String getcustdetailsnew() throws Exception {
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa0000");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa111");
        String cust_id = request.getParameter("name");
        this.price = new LRform_Dao().getcustnamegst(cust_id);
        return "success";
    }

    public estimate_bean getPrb() {
        return this.prb;
    }

    public void setPrb(estimate_bean prb) {
        this.prb = prb;
    }

    public estimate_bean getPurchase_Order_bean() {
        return this.purchase_Order_bean;
    }

    public void setPurchase_Order_bean(estimate_bean purchase_Order_bean) {
        this.purchase_Order_bean = purchase_Order_bean;
    }

    public List<estimate_bean> getPo_details_products() {
        return this.po_details_products;
    }

    public void setPo_details_products(List<estimate_bean> po_details_products) {
        this.po_details_products = po_details_products;
    }

    public void setCompany_name(String company_name) {
        this.company_name = company_name;
    }

    public String getCompany_name() {
        return this.company_name;
    }

    public void setTo_date(String to_date) {
        this.to_date = to_date;
    }

    public String getTo_date() {
        return this.to_date;
    }

    public void setLrno(String lrno) {
        this.lrno = lrno;
    }

    public String getLrno() {
        return this.lrno;
    }

    public void setLrnumber(String lrnumber) {
        this.lrnumber = lrnumber;
    }

    public String getLrnumber() {
        return this.lrnumber;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getPrice() {
        return this.price;
    }

    public void setServletRequest(HttpServletRequest arg0) {
    }

    public estimate_bean getModel() {
        return null;
    }

    public String getLastmonthjccount() {
        return this.lastmonthjccount;
    }

    public void setLastmonthjccount(String lastmonthjccount) {
        this.lastmonthjccount = lastmonthjccount;
    }

    public String getCurrentmonthjccount() {
        return this.currentmonthjccount;
    }

    public void setCurrentmonthjccount(String currentmonthjccount) {
        this.currentmonthjccount = currentmonthjccount;
    }

    public String getLastmonthxcoolection() {
        return this.lastmonthxcoolection;
    }

    public void setLastmonthxcoolection(String lastmonthxcoolection) {
        this.lastmonthxcoolection = lastmonthxcoolection;
    }

    public String getLastmonthstax() {
        return this.lastmonthstax;
    }

    public void setLastmonthstax(String lastmonthstax) {
        this.lastmonthstax = lastmonthstax;
    }

    public String getLastpendingjc() {
        return this.lastpendingjc;
    }

    public void setLastpendingjc(String lastpendingjc) {
        this.lastpendingjc = lastpendingjc;
    }

    public String getCurrmonthstax() {
        return this.currmonthstax;
    }

    public void setCurrmonthstax(String currmonthstax) {
        this.currmonthstax = currmonthstax;
    }

    public String getCurrmonosbill() {
        return this.currmonosbill;
    }

    public void setCurrmonosbill(String currmonosbill) {
        this.currmonosbill = currmonosbill;
    }

    public String getLastmonthlvt() {
        return this.lastmonthlvt;
    }

    public void setLastmonthlvt(String lastmonthlvt) {
        this.lastmonthlvt = lastmonthlvt;
    }

    public String getCurrmoncoll() {
        return this.currmoncoll;
    }

    public void setCurrmoncoll(String currmoncoll) {
        this.currmoncoll = currmoncoll;
    }

    public String getCurrmonthlvt1() {
        return this.currmonthlvt1;
    }

    public void setCurrmonthlvt1(String currmonthlvt1) {
        this.currmonthlvt1 = currmonthlvt1;
    }

    public String getpmsamount1x() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String description = request.getParameter("description");
        String qty = request.getParameter("qty");
        String btype = request.getParameter("btype");
        this.price = new LRform_Dao().getpmsamount1x(description, qty, btype, bean);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String getpmsamount11x() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        System.out.println("aaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String description = request.getParameter("description");
        this.price = new LRform_Dao().getpmsamount11x(description, bean);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String custdetails() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String customer_code = request.getParameter("customer_code");
        this.price = new LRform_Dao().getcustditeals(customer_code);
        System.out.println("price in action" + this.price);
        return "success";
    }

    public String getHsn() {
        return this.hsn;
    }

    public void setHsn(String hsn) {
        this.hsn = hsn;
    }

    public String getCust_name() {
        return this.cust_name;
    }

    public void setCust_name(String cust_name) {
        this.cust_name = cust_name;
    }
}

