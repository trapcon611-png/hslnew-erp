/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.master.action;

import com.login.loginModel.userinfo;
import com.master.dao.Dc_Dao;
import com.master.dao.job_card_dao;
import com.master.model.Dc_bean;
import com.master.model.LoginBean;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.SessionAware;

public class Dc_action
extends ActionSupport
implements ModelDriven<Dc_bean>,
SessionAware {
    private int total_amount = 0;
    private double total_amount1 = 0.0;
    private int partscount;
    private int labourcount;
    private int repaircount;
    private int paintingcount;
    private int refittingcount;
    private String estimateno;
    private String checkme1;
    private String checkme2;
    private String cust_info;
    private String Dc_id;
    List<Dc_bean> report12 = new ArrayList<Dc_bean>();
    private static final long serialVersionUID = 1L;
    private Dc_bean eb = new Dc_bean();
    private Dc_bean eb1 = new Dc_bean();
    private int length = 0;
    HttpServletRequest request;
    private String response;
    private Map session;
    private List<Dc_bean> rpt = new ArrayList<Dc_bean>();

    public int getTotal_amount() {
        return this.total_amount;
    }

    public void setTotal_amount(int total_amount) {
        this.total_amount = total_amount;
    }

    public String execute() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String v = request.getParameter("cust_name");
        System.out.println("cust_name" + v);
        return "success";
    }

    public String Opennew() {
        Map session = ActionContext.getContext().getSession();
        LoginBean bean = new LoginBean();
        bean = (LoginBean)session.get("USER_PROFILE");
        return "SUCCESS";
    }

    public static long getSerialversionuid() {
        return 1L;
    }

    public String displayBillReport() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.report12 = new Dc_Dao().displayBillReport(bean, this.eb);
        return "display";
    }

    public String displayInvoiceReport() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.report12 = new Dc_Dao().displayInvoiceReport(bean, this.eb);
        return "display";
    }

    public String invoice() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String MakeInvoice() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String lr = request1.getParameter("lr_number");
        this.eb = Dc_Dao.makeInvoiceFromReady(this.eb, lr, bean);
        return "success";
    }

    public String CommonInvoiceCgst() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.response = new job_card_dao().getnvnumber(bean);
        String lr = request1.getParameter("lr_no");
        this.eb = Dc_Dao.CommonInvoiceCgst(this.eb, lr, bean, this.response);
        System.out.println("Size:" + this.eb.getGridsize());
        System.out.println("AA:" + this.eb.getDcnot().size());
        return "success";
    }

    public String CommonInvoiceIgst() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.response = new job_card_dao().getnvnumber(bean);
        String lr = request1.getParameter("lr_no");
        this.eb = Dc_Dao.CommonInvoiceIgst(this.eb, lr, bean, this.response);
        return "success";
    }

    public String MakeInvoiceIgst() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.response = new job_card_dao().getnvnumber(bean);
        String invoiceno = request1.getParameter("order_id");
        String des = request1.getParameter("despatch_id");
        String remain = "";
        this.eb = Dc_Dao.makeInvoiceFromReadyIgst(this.eb, invoiceno, remain, bean, des);
        return "success";
    }

    public String billView() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String invoiceno = request1.getParameter("invoice");
        String type = request1.getParameter("type");
        String remain = "";
        System.out.println("aaaaa------" + type);
        if (type.equals("sgst")) {
            this.eb = Dc_Dao.BillView(this.eb, invoiceno, remain, bean);
            return "success";
        }
        if (type.equals("igst")) {
            this.eb = Dc_Dao.BillViewIgst(this.eb, invoiceno, remain, bean);
            return "success1";
        }
        if (type.equals("WithoutTax")) {
            this.eb = Dc_Dao.BillViewWithoutTax(this.eb, invoiceno, remain, bean);
            return "success2";
        }
        return "fail";
    }

    public String pi_billView() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String invoiceno = request1.getParameter("invoice");
        String type = request1.getParameter("type");
        String remain = "";
        if (type.equals("WithoutTax")) {
            this.eb = Dc_Dao.pi_BillViewWithoutTax(this.eb, invoiceno, remain, bean);
            return "success2";
        }
        return "fail";
    }

    public String MakeInvoice1() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.response = new job_card_dao().getnvnumber(bean);
        String invoiceno = request1.getParameter("order_id");
        String remain = "";
        this.eb = Dc_Dao.makeInvoiceFromReady1(this.eb, invoiceno, remain, bean);
        return "success";
    }

    public String pi_displayInvoiceReport() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.report12 = new Dc_Dao().pi_displayInvoiceReport(bean, this.eb);
        return "display";
    }

    public Dc_bean getModel() {
        return this.eb;
    }

    public Dc_bean getEb() {
        return this.eb;
    }

    public void setEb(Dc_bean eb) {
        this.eb = eb;
    }

    public int getLength() {
        return this.length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public List<Dc_bean> getRpt() {
        return this.rpt;
    }

    public void setRpt(List<Dc_bean> rpt) {
        this.rpt = rpt;
    }

    public void setLabourcount(int labourcount) {
        this.labourcount = labourcount;
    }

    public int getLabourcount() {
        return this.labourcount;
    }

    public void setPartscount(int partscount) {
        this.partscount = partscount;
    }

    public int getPartscount() {
        return this.partscount;
    }

    public void setTotal_amount1(double total_amount1) {
        this.total_amount1 = total_amount1;
    }

    public double getTotal_amount1() {
        return this.total_amount1;
    }

    public void setRepaircount(int repaircount) {
        this.repaircount = repaircount;
    }

    public int getRepaircount() {
        return this.repaircount;
    }

    public void setPaintingcount(int paintingcount) {
        this.paintingcount = paintingcount;
    }

    public int getPaintingcount() {
        return this.paintingcount;
    }

    public void setRefittingcount(int refittingcount) {
        this.refittingcount = refittingcount;
    }

    public int getRefittingcount() {
        return this.refittingcount;
    }

    public void setEstimateno(String estimateno) {
        this.estimateno = estimateno;
    }

    public String getEstimateno() {
        return this.estimateno;
    }

    public void setCheckme1(String checkme1) {
        this.checkme1 = checkme1;
    }

    public String getCheckme1() {
        return this.checkme1;
    }

    public void setCheckme2(String checkme2) {
        this.checkme2 = checkme2;
    }

    public String getCheckme2() {
        return this.checkme2;
    }

    public String getCust_info() {
        return this.cust_info;
    }

    public void setCust_info(String cust_info) {
        this.cust_info = cust_info;
    }

    public String getDc_id() {
        return this.Dc_id;
    }

    public void setDc_id(String dc_id) {
        this.Dc_id = dc_id;
    }

    public List<Dc_bean> getReport12() {
        return this.report12;
    }

    public void setReport12(List<Dc_bean> report12) {
        this.report12 = report12;
    }

    public HttpServletRequest getRequest() {
        return this.request;
    }

    public void setRequest(HttpServletRequest request) {
        this.request = request;
    }

    public String getResponse() {
        return this.response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public Map getSession() {
        return this.session;
    }

    public void setSession(Map session) {
        this.session = session;
    }
}

