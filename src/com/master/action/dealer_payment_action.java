/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.master.action;

import com.master.dao.dealer_payment_dao;
import com.master.model.Dealer_Payment_Bean;
import com.master.model.LoginBean;
import com.master.model.expenses_Bean;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.SessionAware;

public class dealer_payment_action
extends ActionSupport
implements SessionAware {
    private static final long serialVersionUID = 1L;
    private Map session;
    private Dealer_Payment_Bean dpb;
    private expenses_Bean bean1;
    private String voucher_no;
    private String recpco = "";
    private String paymode = "";
    private String bankname = "";
    private String chequeno = "";
    private String checkdate = "";
    private String amount = "";
    private String user;
    private String date;
    private String recno;
    private String name;
    List<Dealer_Payment_Bean> bankledger = new ArrayList<Dealer_Payment_Bean>();
    List<expenses_Bean> expprint = new ArrayList<expenses_Bean>();
    private String initialbalance;
    private String finalbalance;
    private String dealer_id;
    private String dealerid1;
    private String dealerid2;
    private String fromdate;
    private String todate;
    private String companyname;
    HttpServletRequest request;

    public Map getSession() {
        return this.session;
    }

    public List<Dealer_Payment_Bean> getBankledger() {
        return this.bankledger;
    }

    public void setBankledger(List<Dealer_Payment_Bean> bankledger) {
        this.bankledger = bankledger;
    }

    public void setSession(Map session) {
        this.session = session;
    }

    public List<expenses_Bean> getExpprint() {
        return this.expprint;
    }

    public void setExpprint(List<expenses_Bean> expprint) {
        this.expprint = expprint;
    }

    public static long getSerialversionuid() {
        return 1L;
    }

    public String insertexpenses() {
        LoginBean bean = new LoginBean();
        bean = (LoginBean)this.session.get("USER_PROFILE");
        String status = new dealer_payment_dao().insertexpenses(this.dpb, bean);
        this.recpco = this.dpb.getVoucher_no();
        this.paymode = this.dpb.getPaymod();
        this.bankname = this.dpb.getBankname();
        this.chequeno = this.dpb.getCheque_no();
        this.amount = this.dpb.getCheque_amt();
        this.date = this.dpb.getCheque_date();
        this.name = this.dpb.getEmp_name();
        this.recno = this.dpb.getRecno();
        System.out.println(this.recpco);
        System.out.println("Paymode:" + this.paymode);
        System.out.println("Bank:" + this.bankname);
        System.out.println("Cheque No:" + this.chequeno);
        System.out.println("Amount:" + this.amount);
        System.out.println("Date:" + this.date);
        System.out.println("Name:" + this.name);
        System.out.println("Rec No:" + this.recno);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "already";
        }
        return "fail";
    }

    public String insertdepwitbank() {
        LoginBean bean = new LoginBean();
        bean = (LoginBean)this.session.get("USER_PROFILE");
        String status = new dealer_payment_dao().InsertDepositWithraw(this.dpb, bean);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "already";
        }
        return "fail";
    }

    public String InsertCustCreditDebit() {
        LoginBean bean = new LoginBean();
        bean = (LoginBean)this.session.get("USER_PROFILE");
        String status = new dealer_payment_dao().insertcustcreditdebitnote(this.dpb, bean);
        this.recpco = this.dpb.getVoucher_no();
        System.out.println(this.recpco);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "already";
        }
        return "fail";
    }

    public String InsertSupplierCreditDebit() {
        LoginBean bean = new LoginBean();
        bean = (LoginBean)this.session.get("USER_PROFILE");
        String status = new dealer_payment_dao().insertsupcreditdebitnote(this.dpb, bean);
        this.recpco = this.dpb.getVoucher_no();
        System.out.println(this.recpco);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "already";
        }
        return "fail";
    }

    public String insertdealerpaymentv() {
        LoginBean bean = new LoginBean();
        bean = (LoginBean)this.session.get("USER_PROFILE");
        String status = new dealer_payment_dao().insertdealerpaymentv(this.dpb, bean);
        this.recpco = this.dpb.getVoucher_no();
        System.out.println(this.recpco);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "already";
        }
        return "fail";
    }

    public String insertsupplierpaymentv() {
        LoginBean bean = new LoginBean();
        bean = (LoginBean)this.session.get("USER_PROFILE");
        String status = new dealer_payment_dao().insertsupplierpaymentv(this.dpb, bean);
        this.recpco = this.dpb.getVoucher_no();
        this.paymode = this.dpb.getPaymod();
        this.bankname = this.dpb.getBankname();
        this.chequeno = this.dpb.getCheque_no();
        this.amount = this.dpb.getCheque_amt();
        this.date = this.dpb.getCheque_date();
        this.name = this.dpb.getEmp_name();
        this.recno = this.dpb.getRecno();
        System.out.println(this.recpco);
        System.out.println("Paymode:" + this.paymode);
        System.out.println("Bank:" + this.bankname);
        System.out.println("Cheque No:" + this.chequeno);
        System.out.println("Amount:" + this.amount);
        System.out.println("Date:" + this.date);
        System.out.println("Name:" + this.name);
        System.out.println("Rec No:" + this.recno);
        System.out.println(this.recpco);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "already";
        }
        if (status.equals("AlreadyCheque")) {
            return "AlreadyCheque";
        }
        return "fail";
    }

    public String insertcustomerpaymentv() {
        LoginBean bean = new LoginBean();
        bean = (LoginBean)this.session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String customer_name = request.getParameter("customer_name");
        String WithGrid = request.getParameter("WithGrid");
        String WithoutGrid = request.getParameter("WithoutGrid");
        String status = "";
        String lead_no = request.getParameter("lead_no");
        String invoice_no = request.getParameter("invoice_no");
        System.out.println("invoice_no:" + invoice_no);
        if (WithGrid.equals("1")) {
            System.out.println("withgrid:" + WithGrid);
            status = new dealer_payment_dao().insertcustomerpaymentv(this.dpb, bean, customer_name, WithGrid, lead_no, invoice_no);
            System.out.println("status1:" + status);
        } else if (WithoutGrid.equals("2")) {
            System.out.println("withoutgrid:" + WithoutGrid);
            status = new dealer_payment_dao().insertcustomerpaymentv(this.dpb, bean, customer_name, WithoutGrid, lead_no, invoice_no);
            System.out.println("status2:" + status);
        }
        this.recpco = this.dpb.getVoucher_no();
        System.out.println(this.recpco);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "already";
        }
        return "fail";
    }

    public String openform() {
        try {
            LoginBean bean = new LoginBean();
            bean = (LoginBean)this.session.get("USER_PROFILE");
            this.user = String.valueOf(bean.getUid());
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public HttpServletRequest getRequest() {
        return this.request;
    }

    public void setRequest(HttpServletRequest request) {
        this.request = request;
    }

    public void setServletRequest(HttpServletRequest request) {
        this.request = request;
    }

    public String bankledger() throws Exception {
        new dealer_payment_dao();
        this.bankledger = dealer_payment_dao.fetchBankLedger(this.dpb);
        int i = 0;
        while (i < this.bankledger.size()) {
            this.initialbalance = this.bankledger.get(i).getInitialbalance();
            this.finalbalance = this.bankledger.get(i).getFinalbalance();
            String s = "";
            try {
                s = this.dpb.getDealer_id();
                s = s.substring(s.indexOf("(") + 1);
                s = s.substring(0, s.indexOf(")"));
            }
            catch (Exception e) {
                s = "";
            }
            this.bankname = this.bankledger.get(i).getBankname();
            System.out.println("Bank Name:" + this.bankname);
            this.fromdate = this.bankledger.get(i).getFrom_date();
            this.todate = this.bankledger.get(i).getTo_date();
            ++i;
        }
        try {
            this.request.setAttribute("initialbalance", (Object)this.initialbalance);
            this.request.setAttribute("finalbalance", (Object)this.finalbalance);
            this.request.setAttribute("bankname", (Object)this.bankname);
            this.request.setAttribute("fromdate", (Object)this.fromdate);
            this.request.setAttribute("todate", (Object)this.todate);
        }
        catch (Exception exception) {
            // empty catch block
        }
        System.out.println("Size:" + this.bankledger.size());
        return "success";
    }

    public String cashledger() throws Exception {
        new dealer_payment_dao();
        this.bankledger = dealer_payment_dao.fetchCashLedger(this.dpb);
        int i = 0;
        while (i < this.bankledger.size()) {
            this.initialbalance = this.bankledger.get(i).getInitialbalance();
            this.finalbalance = this.bankledger.get(i).getFinalbalance();
            String s = "";
            try {
                s = this.dpb.getDealer_id();
                s = s.substring(s.indexOf("(") + 1);
                s = s.substring(0, s.indexOf(")"));
            }
            catch (Exception e) {
                s = "";
            }
            this.dealerid1 = String.valueOf(this.bankledger.get(i).getDelader()) + "(" + s + ")~" + s;
            this.fromdate = this.bankledger.get(i).getFrom_date();
            this.todate = this.bankledger.get(i).getTo_date();
            ++i;
        }
        try {
            this.request.setAttribute("initialbalance", (Object)this.initialbalance);
            this.request.setAttribute("finalbalance", (Object)this.finalbalance);
            this.request.setAttribute("dealerid1", (Object)this.dealerid1);
            this.request.setAttribute("fromdate", (Object)this.fromdate);
            this.request.setAttribute("todate", (Object)this.todate);
        }
        catch (Exception exception) {
            // empty catch block
        }
        System.out.println("Size:" + this.bankledger.size());
        return "success";
    }

    public String CustCreditNoteReport() throws Exception {
        new dealer_payment_dao();
        this.bankledger = dealer_payment_dao.fetchCreditDebitNoteCust(this.dpb);
        System.out.println("Size:" + this.bankledger.size());
        return "success";
    }

    public String SupCreditNoteReport() throws Exception {
        new dealer_payment_dao();
        this.bankledger = dealer_payment_dao.fetchCreditDebitNoteSup(this.dpb);
        System.out.println("Size:" + this.bankledger.size());
        return "success";
    }

    public String chequelinksupplier() throws IOException, SQLException {
        new dealer_payment_dao();
        this.bankledger = dealer_payment_dao.fetchChequeLinkSup(this.dpb);
        System.out.println("Size:" + this.bankledger.size());
        return "success";
    }

    public String ChequeLinkCust() throws IOException, SQLException {
        new dealer_payment_dao();
        this.bankledger = dealer_payment_dao.fetchChequeLinkCust(this.dpb);
        return "success";
    }

    public String ExpensePrint444() {
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String voucher_no = request1.getParameter("voucher_no");
        System.out.println("Voucher...id.." + voucher_no);
        try {
            this.expprint = new dealer_payment_dao().Print44(voucher_no);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public void setDpb(Dealer_Payment_Bean dpb) {
        this.dpb = dpb;
    }

    public String getInitialbalance() {
        return this.initialbalance;
    }

    public void setInitialbalance(String initialbalance) {
        this.initialbalance = initialbalance;
    }

    public String getFinalbalance() {
        return this.finalbalance;
    }

    public void setFinalbalance(String finalbalance) {
        this.finalbalance = finalbalance;
    }

    public String getDealer_id() {
        return this.dealer_id;
    }

    public void setDealer_id(String dealer_id) {
        this.dealer_id = dealer_id;
    }

    public String getDealerid1() {
        return this.dealerid1;
    }

    public void setDealerid1(String dealerid1) {
        this.dealerid1 = dealerid1;
    }

    public String getDealerid2() {
        return this.dealerid2;
    }

    public void setDealerid2(String dealerid2) {
        this.dealerid2 = dealerid2;
    }

    public String getFromdate() {
        return this.fromdate;
    }

    public void setFromdate(String fromdate) {
        this.fromdate = fromdate;
    }

    public String getTodate() {
        return this.todate;
    }

    public void setTodate(String todate) {
        this.todate = todate;
    }

    public String getCompanyname() {
        return this.companyname;
    }

    public void setCompanyname(String companyname) {
        this.companyname = companyname;
    }

    public Dealer_Payment_Bean getDpb() {
        return this.dpb;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getUser() {
        return this.user;
    }

    public void setRecpco(String recpco) {
        this.recpco = recpco;
    }

    public String getRecpco() {
        return this.recpco;
    }

    public void setVoucher_no(String voucher_no) {
        this.voucher_no = voucher_no;
    }

    public String getVoucher_no() {
        return this.voucher_no;
    }

    public String getPaymode() {
        return this.paymode;
    }

    public void setPaymode(String paymode) {
        this.paymode = paymode;
    }

    public expenses_Bean getBean1() {
        return this.bean1;
    }

    public void setBean1(expenses_Bean bean1) {
        this.bean1 = bean1;
    }

    public String getBankname() {
        return this.bankname;
    }

    public void setBankname(String bankname) {
        this.bankname = bankname;
    }

    public String getChequeno() {
        return this.chequeno;
    }

    public void setChequeno(String chequeno) {
        this.chequeno = chequeno;
    }

    public String getCheckdate() {
        return this.checkdate;
    }

    public void setCheckdate(String checkdate) {
        this.checkdate = checkdate;
    }

    public String getAmount() {
        return this.amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getRecno() {
        return this.recno;
    }

    public void setRecno(String recno) {
        this.recno = recno;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

