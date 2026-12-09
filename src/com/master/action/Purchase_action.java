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
package com.master.action;

import com.master.dao.prn_Dao;
import com.master.model.purchase_bean;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.interceptor.SessionAware;

public class Purchase_action
extends ActionSupport
implements ModelDriven<purchase_bean>,
SessionAware,
ServletRequestAware {
    private String df = "";
    private String dt = "";
    private int i = 0;
    private int l = 0;
    private String iccr_no;
    private String Customer_Name;
    private String Address;
    private String Outstanding_Amount;
    private String paidamount;
    private String mode = "";
    private purchase_bean psb = new purchase_bean();
    private String totalbalance;
    private purchase_bean psb1;
    private purchase_bean psb2;
    private double tot;
    private String tota44;
    private String tparts;
    private String tcgst25;
    private String tcgst6;
    private String tcgst9;
    private String tcgst14;
    private String tsgst25;
    private String tsgst6;
    private String tsgst9;
    private String tsgst14;
    private String tigst5;
    private String tigst12;
    private String tigst18;
    private String tigst28;
    private String tlabour;
    private String tlabourwct;
    private String tot1;
    List<purchase_bean> report = new ArrayList<purchase_bean>();
    List<purchase_bean> stockreport = new ArrayList<purchase_bean>();
    List<purchase_bean> report1 = new ArrayList<purchase_bean>();

    public String getIccr_no() {
        return this.iccr_no;
    }

    public void setIccr_no(String iccr_no) {
        this.iccr_no = iccr_no;
    }

    public String getCustomer_Name() {
        return this.Customer_Name;
    }

    public void setCustomer_Name(String customer_Name) {
        this.Customer_Name = customer_Name;
    }

    public String getAddress() {
        return this.Address;
    }

    public void setAddress(String address) {
        this.Address = address;
    }

    public String getOutstanding_Amount() {
        return this.Outstanding_Amount;
    }

    public void setOutstanding_Amount(String outstanding_Amount) {
        this.Outstanding_Amount = outstanding_Amount;
    }

    public String getPaidamount() {
        return this.paidamount;
    }

    public void setPaidamount(String paidamount) {
        this.paidamount = paidamount;
    }

    public void setSession(Map<String, Object> arg0) {
    }

    public void setServletRequest(HttpServletRequest arg0) {
    }

    public purchase_bean getPsb() {
        return this.psb;
    }

    public void setPsb(purchase_bean psb) {
        this.psb = psb;
    }

    public List<purchase_bean> getReport() {
        return this.report;
    }

    public void setReport(List<purchase_bean> report) {
        this.report = report;
    }

    public String getTlabourwct() {
        return this.tlabourwct;
    }

    public List<purchase_bean> getStockreport() {
        return this.stockreport;
    }

    public void setStockreport(List<purchase_bean> stockreport) {
        this.stockreport = stockreport;
    }

    public void setTlabourwct(String tlabourwct) {
        this.tlabourwct = tlabourwct;
    }

    public List<purchase_bean> getReport1() {
        return this.report1;
    }

    public void setReport1(List<purchase_bean> report1) {
        this.report1 = report1;
    }

    public String prod1() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().prodd(datefrom, dateto);
        }
        catch (Exception e) {
            System.out.println("Error in prod1 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        String totalamount = "";
        int i = 0;
        while (i < this.report.size()) {
            try {
                totalamount = this.report.get(i).getTotalamount1();
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++i;
        }
        System.out.println("totalamount " + totalamount);
        try {
            request.setAttribute("totalamount", (Object)totalamount);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String displaysalesRegister() {
        return "success";
    }

    public String enquiryReport() {
        return "success";
    }

    public String LRReport2() {
        return "success";
    }

    public String monthlybooking() {
        return "success";
    }

    public String salereportsubmit() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        double twct = 0.0;
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().salereportsubmit(datefrom, dateto);
            int i = 0;
            while (i < this.report.size()) {
                this.tcgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst25()));
                this.tcgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst6()));
                this.tcgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst9()));
                this.tcgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst14()));
                this.tsgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst25()));
                this.tsgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst6()));
                this.tsgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst9()));
                this.tsgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst14()));
                this.tigst5 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst5()));
                this.tigst12 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst12()));
                this.tigst18 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst18()));
                this.tigst28 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst28()));
                this.totalbalance = "" + Math.round(Double.parseDouble(this.report.get(i).getTotalamount1()));
                ++i;
            }
        }
        catch (Exception e) {
            System.out.println("Error in prod2 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        System.out.println(">>>1");
        try {
            request.setAttribute("tcgst25", (Object)this.tcgst25);
            request.setAttribute("tcgst6", (Object)this.tcgst6);
            request.setAttribute("tcgst9", (Object)this.tcgst9);
            request.setAttribute("tcgst14", (Object)this.tcgst14);
            request.setAttribute("tsgst25", (Object)this.tsgst25);
            request.setAttribute("tsgst6", (Object)this.tsgst6);
            request.setAttribute("tsgst9", (Object)this.tsgst9);
            request.setAttribute("tsgst14", (Object)this.tsgst14);
            request.setAttribute("tigst5", (Object)this.tigst5);
            request.setAttribute("tigst12", (Object)this.tigst12);
            request.setAttribute("tigst18", (Object)this.tigst18);
            request.setAttribute("tigst28", (Object)this.tigst28);
            request.setAttribute("totalbalance", (Object)this.totalbalance);
        }
        catch (Exception exception) {
            // empty catch block
        }
        System.out.println(">>>2");
        return "success";
    }

    public String salereturnreportsubmit() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        double twct = 0.0;
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().salereturnreportsubmit(datefrom, dateto);
            int i = 0;
            while (i < this.report.size()) {
                this.tcgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst25()));
                this.tcgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst6()));
                this.tcgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst9()));
                this.tcgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst14()));
                this.tsgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst25()));
                this.tsgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst6()));
                this.tsgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst9()));
                this.tsgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst14()));
                this.tigst5 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst5()));
                this.tigst12 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst12()));
                this.tigst18 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst18()));
                this.tigst28 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst28()));
                this.totalbalance = "" + Math.round(Double.parseDouble(this.report.get(i).getTotalamount1()));
                ++i;
            }
        }
        catch (Exception e) {
            System.out.println("Error in prod2 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        System.out.println(">>>1");
        try {
            request.setAttribute("tcgst25", (Object)this.tcgst25);
            request.setAttribute("tcgst6", (Object)this.tcgst6);
            request.setAttribute("tcgst9", (Object)this.tcgst9);
            request.setAttribute("tcgst14", (Object)this.tcgst14);
            request.setAttribute("tsgst25", (Object)this.tsgst25);
            request.setAttribute("tsgst6", (Object)this.tsgst6);
            request.setAttribute("tsgst9", (Object)this.tsgst9);
            request.setAttribute("tsgst14", (Object)this.tsgst14);
            request.setAttribute("tigst5", (Object)this.tigst5);
            request.setAttribute("tigst12", (Object)this.tigst12);
            request.setAttribute("tigst18", (Object)this.tigst18);
            request.setAttribute("tigst28", (Object)this.tigst28);
            request.setAttribute("totalbalance", (Object)this.totalbalance);
        }
        catch (Exception exception) {
            // empty catch block
        }
        System.out.println(">>>2");
        return "success";
    }

    public String collection_summary_tax() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        double twct = 0.0;
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().collection_summary_tax(datefrom, dateto);
            int i = 0;
            while (i < this.report.size()) {
                this.tcgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst25()));
                this.tcgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst6()));
                this.tcgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst9()));
                this.tcgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst14()));
                this.tsgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst25()));
                this.tsgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst6()));
                this.tsgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst9()));
                this.tsgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst14()));
                this.tigst5 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst5()));
                this.tigst12 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst12()));
                this.tigst18 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst18()));
                this.tigst28 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst28()));
                ++i;
            }
        }
        catch (Exception e) {
            System.out.println("Error in prod2 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        try {
            request.setAttribute("tcgst25", (Object)this.tcgst25);
            request.setAttribute("tcgst6", (Object)this.tcgst6);
            request.setAttribute("tcgst9", (Object)this.tcgst9);
            request.setAttribute("tcgst14", (Object)this.tcgst14);
            request.setAttribute("tsgst25", (Object)this.tsgst25);
            request.setAttribute("tsgst6", (Object)this.tsgst6);
            request.setAttribute("tsgst9", (Object)this.tsgst9);
            request.setAttribute("tsgst14", (Object)this.tsgst14);
            request.setAttribute("tigst5", (Object)this.tigst5);
            request.setAttribute("tigst12", (Object)this.tigst12);
            request.setAttribute("tigst18", (Object)this.tigst18);
            request.setAttribute("tigst28", (Object)this.tigst28);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String enquiryReportDetails() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        try {
            this.report = new prn_Dao().enquiryReportDetails(datefrom, dateto);
            System.out.println("report" + this.report.size());
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String LRReportDetails() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        String customer = this.psb.getCustomer();
        String transp = this.psb.getTransporter();
        try {
            this.report = new prn_Dao().LRReportDetails(datefrom, dateto, customer, transp);
            System.out.println("report" + this.report.size());
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String monthlybookingdetails() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        try {
            this.report = new prn_Dao().monthlybookingdetails(datefrom, dateto);
            System.out.println("report" + this.report.size());
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String collection_summary_taxactual() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.setDf(datefrom);
        this.setDt(dateto);
        double twct = 0.0;
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().collection_summary_taxactual(datefrom, dateto);
        }
        catch (Exception e) {
            System.out.println("Error in prod2 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        try {
            request.setAttribute("tcgst25", (Object)this.tcgst25);
            request.setAttribute("tcgst6", (Object)this.tcgst6);
            request.setAttribute("tcgst9", (Object)this.tcgst9);
            request.setAttribute("tcgst14", (Object)this.tcgst14);
            request.setAttribute("tsgst25", (Object)this.tsgst25);
            request.setAttribute("tsgst6", (Object)this.tsgst6);
            request.setAttribute("tsgst9", (Object)this.tsgst9);
            request.setAttribute("tsgst14", (Object)this.tsgst14);
            request.setAttribute("tigst5", (Object)this.tigst5);
            request.setAttribute("tigst12", (Object)this.tigst12);
            request.setAttribute("tigst18", (Object)this.tigst18);
            request.setAttribute("tigst28", (Object)this.tigst28);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String collection_summary_taxip() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        double twct = 0.0;
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().collection_summary_taxip(datefrom, dateto);
            int i = 0;
            while (i < this.report.size()) {
                this.tcgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst25()));
                this.tcgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst6()));
                this.tcgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst9()));
                this.tcgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst14()));
                this.tsgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst25()));
                this.tsgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst6()));
                this.tsgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst9()));
                this.tsgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst14()));
                this.tigst5 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst5()));
                this.tigst12 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst12()));
                this.tigst18 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst18()));
                this.tigst28 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst28()));
                ++i;
            }
        }
        catch (Exception e) {
            System.out.println("Error in prod2 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        try {
            request.setAttribute("tcgst25", (Object)this.tcgst25);
            request.setAttribute("tcgst6", (Object)this.tcgst6);
            request.setAttribute("tcgst9", (Object)this.tcgst9);
            request.setAttribute("tcgst14", (Object)this.tcgst14);
            request.setAttribute("tsgst25", (Object)this.tsgst25);
            request.setAttribute("tsgst6", (Object)this.tsgst6);
            request.setAttribute("tsgst9", (Object)this.tsgst9);
            request.setAttribute("tsgst14", (Object)this.tsgst14);
            request.setAttribute("tigst5", (Object)this.tigst5);
            request.setAttribute("tigst12", (Object)this.tigst12);
            request.setAttribute("tigst18", (Object)this.tigst18);
            request.setAttribute("tigst28", (Object)this.tigst28);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String purchasereturnreport() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        double twct = 0.0;
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().PurchaseReturnReport(datefrom, dateto);
            int i = 0;
            while (i < this.report.size()) {
                this.tcgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst25()));
                this.tcgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst6()));
                this.tcgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst9()));
                this.tcgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTcgst14()));
                this.tsgst25 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst25()));
                this.tsgst6 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst6()));
                this.tsgst9 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst9()));
                this.tsgst14 = "" + Math.round(Double.parseDouble(this.report.get(i).getTsgst14()));
                this.tigst5 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst5()));
                this.tigst12 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst12()));
                this.tigst18 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst18()));
                this.tigst28 = "" + Math.round(Double.parseDouble(this.report.get(i).getTigst28()));
                ++i;
            }
        }
        catch (Exception e) {
            System.out.println("Error in prod2 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        try {
            request.setAttribute("tcgst25", (Object)this.tcgst25);
            request.setAttribute("tcgst6", (Object)this.tcgst6);
            request.setAttribute("tcgst9", (Object)this.tcgst9);
            request.setAttribute("tcgst14", (Object)this.tcgst14);
            request.setAttribute("tsgst25", (Object)this.tsgst25);
            request.setAttribute("tsgst6", (Object)this.tsgst6);
            request.setAttribute("tsgst9", (Object)this.tsgst9);
            request.setAttribute("tsgst14", (Object)this.tsgst14);
            request.setAttribute("tigst5", (Object)this.tigst5);
            request.setAttribute("tigst12", (Object)this.tigst12);
            request.setAttribute("tigst18", (Object)this.tigst18);
            request.setAttribute("tigst28", (Object)this.tigst28);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String prod2() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        double twct = 0.0;
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().prodd1(datefrom, dateto);
            int i = 0;
            while (i < this.report.size()) {
                this.tparts = "" + Math.round(Double.parseDouble(this.report.get(i).getTparts()));
                this.tlabour = "" + Math.round(Double.parseDouble(this.report.get(i).getTlabour()));
                twct = Double.parseDouble(this.report.get(i).getTlabourwct());
                this.tot1 = "" + Math.round(Double.parseDouble(this.report.get(i).getTot()));
                ++i;
            }
            this.tlabourwct = "" + Math.round(twct);
            System.out.println("totallabourwct" + this.tlabourwct);
        }
        catch (Exception e) {
            System.out.println("Error in prod2 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        try {
            request.setAttribute("tparts", (Object)this.tparts);
            request.setAttribute("tlabour", (Object)this.tlabour);
            request.setAttribute("tlabourwct", (Object)this.tlabourwct);
            request.setAttribute("tot1", (Object)this.tot1);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String prod22() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date22();
        String dateto = this.psb.getTo_date122();
        this.df = datefrom;
        this.dt = dateto;
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.psb1 = new prn_Dao().prodd122(datefrom, dateto);
        }
        catch (Exception e) {
            System.out.println("Error in prod2 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        return "success";
    }

    public String inv22() {
        boolean k = false;
        boolean j = false;
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String status = "";
        String Paid_amt = "";
        String date = "";
        String vehicleno = "";
        String jobcardno = "";
        String tot = "";
        String invsatus = "";
        try {
            this.report = new prn_Dao().inv22();
            System.out.println("size" + this.report.size());
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String purchasereport() {
        try {
            this.report = new prn_Dao().purchasereport();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String ageingreport() {
        try {
            this.report = new prn_Dao().AgeingReport();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String out221() {
        try {
            this.report = new prn_Dao().out221();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        int i = 0;
        while (i < this.report.size()) {
            this.totalbalance = this.report.get(i).getBalance_amount();
            this.tot += Double.parseDouble(this.totalbalance);
            this.tota44 = "" + Math.round(this.tot);
            HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
            request.setAttribute("tot", (Object)this.tota44);
            ++i;
        }
        return "success";
    }

    public String Add_invoice445() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        purchase_bean bean1 = new purchase_bean();
        bean1 = new prn_Dao().insert(this.psb);
        if (bean1.getResponse().equals("success")) {
            return "success";
        }
        if (bean1.getResponse().equals("fail")) {
            return "fail";
        }
        return "success";
    }

    public String addcustpayment() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        purchase_bean bean1 = new purchase_bean();
        bean1 = new prn_Dao().insertcustpayment(this.psb);
        if (bean1.getResponse().equals("success")) {
            return "success";
        }
        if (bean1.getResponse().equals("fail")) {
            return "fail";
        }
        return "success";
    }

    public String openbill() {
        return "success";
    }

    public String openpayform() {
        return "success";
    }

    public String Print() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String invoiceno = request1.getParameter("invoice_no");
        String jobcardno = request1.getParameter("job_card_no");
        System.out.println("invoiceno" + invoiceno);
        System.out.println("jobcardno" + jobcardno);
        try {
            this.psb = new prn_Dao().Print22(invoiceno, jobcardno);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String Print444() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String invoiceno = request1.getParameter("invoice_no");
        String jobcardno = request1.getParameter("job_card_no");
        System.out.println("invoiceno" + invoiceno);
        System.out.println("jobcardno" + jobcardno);
        try {
            this.psb = new prn_Dao().Print44(invoiceno, jobcardno);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String prod3() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        String mode = this.psb.getMode();
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        this.df = datefrom;
        this.dt = dateto;
        try {
            this.report = new prn_Dao().prodd2(datefrom, dateto, mode);
        }
        catch (Exception e) {
            System.out.println("Error in prod3 " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        String totalamount = "";
        int i = 0;
        while (i < this.report.size()) {
            try {
                totalamount = this.report.get(i).getTotalamount1();
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++i;
        }
        try {
            request.setAttribute("totalamount", (Object)totalamount);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String tax() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().tax(datefrom, dateto);
        }
        catch (Exception e) {
            System.out.println("Error in tax " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        String totalamount = "";
        int i = 0;
        while (i < this.report.size()) {
            try {
                totalamount = this.report.get(i).getTotalamount1();
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++i;
        }
        try {
            request.setAttribute("totalamount", (Object)totalamount);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String tax22() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        this.df = datefrom;
        this.dt = dateto;
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.psb2 = new prn_Dao().tax22(datefrom, dateto);
        }
        catch (Exception e) {
            System.out.println("Error in tax " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        return "success";
    }

    public String viewpo() {
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String pono = request1.getParameter("pono");
        try {
            this.psb = new prn_Dao().viewpo(pono);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String out22() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        try {
            this.report = new prn_Dao().out22();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        int i = 0;
        while (i < this.report.size()) {
            this.totalbalance = this.report.get(i).getTotalamtlabour();
            this.tot = Double.parseDouble(this.totalbalance);
            ++i;
        }
        return "success";
    }

    public String Stockreport() throws Exception {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.stockreport = new prn_Dao().StockReport();
        System.out.println("Size:" + this.stockreport.size());
        return "success";
    }

    public String alert22() {
        try {
            this.report = new prn_Dao().alert22();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String tax_detail_report() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().tax_detail_report(datefrom, dateto);
        }
        catch (Exception e) {
            System.out.println("Error in tax_detail_report " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        String totalamount = "";
        int i = 0;
        while (i < this.report.size()) {
            try {
                totalamount = this.report.get(i).getTotalamount1();
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++i;
        }
        try {
            request.setAttribute("totalamount", (Object)totalamount);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String estimate_search() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().estimate_search(datefrom, dateto);
        }
        catch (Exception e) {
            System.out.println("Error in tax_detail_report " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        String totalamount = "";
        int i = 0;
        while (i < this.report.size()) {
            try {
                totalamount = this.report.get(i).getTotalamount1();
            }
            catch (Exception exception) {
                // empty catch block
            }
            ++i;
        }
        try {
            request.setAttribute("totalamount", (Object)totalamount);
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "success";
    }

    public String invoice_report() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String datefrom = this.psb.getFrom_date();
        String dateto = this.psb.getTo_date1();
        System.out.println("datefrom" + datefrom + "dateto" + dateto);
        try {
            this.report = new prn_Dao().invoice_report(datefrom, dateto);
        }
        catch (Exception e) {
            System.out.println("Error in invoice_report " + datefrom + " " + dateto);
            e.printStackTrace();
        }
        return "success";
    }

    public String invoicesearch() throws SQLException {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String autoinvoice = request.getParameter("autoinvoice");
        System.out.println("Product:" + autoinvoice);
        try {
            this.psb = new prn_Dao().FetchspareMaterial(autoinvoice);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String invoicesearch1() throws SQLException {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String autoinvoice = request.getParameter("customer_no");
        System.out.println("Product:" + autoinvoice);
        try {
            this.psb = new prn_Dao().FetchspareMaterial12(autoinvoice);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String purchaseorderreport() {
        try {
            this.report = new prn_Dao().purchaseorderreport();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String DcOsReport() {
        try {
            this.report = new prn_Dao().DcOsReport();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String DcOwSrcOsReport() {
        try {
            this.report = new prn_Dao().DcOwSrcOsReport();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public void setPsb1(purchase_bean psb1) {
        this.psb1 = psb1;
    }

    public purchase_bean getPsb1() {
        return this.psb1;
    }

    public void setPsb2(purchase_bean psb2) {
        this.psb2 = psb2;
    }

    public purchase_bean getPsb2() {
        return this.psb2;
    }

    public void setTotalbalance(String totalbalance) {
        this.totalbalance = totalbalance;
    }

    public String getTotalbalance() {
        return this.totalbalance;
    }

    public void setTot(double tot) {
        this.tot = tot;
    }

    public double getTot() {
        return this.tot;
    }

    public void setTparts(String tparts) {
        this.tparts = tparts;
    }

    public String getTparts() {
        return this.tparts;
    }

    public String getTigst5() {
        return this.tigst5;
    }

    public void setTigst5(String tigst5) {
        this.tigst5 = tigst5;
    }

    public String getTigst12() {
        return this.tigst12;
    }

    public void setTigst12(String tigst12) {
        this.tigst12 = tigst12;
    }

    public String getTigst18() {
        return this.tigst18;
    }

    public void setTigst18(String tigst18) {
        this.tigst18 = tigst18;
    }

    public String getTigst28() {
        return this.tigst28;
    }

    public void setTigst28(String tigst28) {
        this.tigst28 = tigst28;
    }

    public void setTlabour(String tlabour) {
        this.tlabour = tlabour;
    }

    public String getTlabour() {
        return this.tlabour;
    }

    public void setTot1(String tot1) {
        this.tot1 = tot1;
    }

    public String getTot1() {
        return this.tot1;
    }

    public void setDf(String df) {
        this.df = df;
    }

    public String getDf() {
        return this.df;
    }

    public void setDt(String dt) {
        this.dt = dt;
    }

    public String getDt() {
        return this.dt;
    }

    public void setI(int i) {
        this.i = i;
    }

    public int getI() {
        return this.i;
    }

    public void setL(int l) {
        this.l = l;
    }

    public int getL() {
        return this.l;
    }

    public purchase_bean getModel() {
        return this.psb;
    }

    public void setTota44(String tota44) {
        this.tota44 = tota44;
    }

    public String getTcgst25() {
        return this.tcgst25;
    }

    public void setTcgst25(String tcgst25) {
        this.tcgst25 = tcgst25;
    }

    public String getTcgst6() {
        return this.tcgst6;
    }

    public void setTcgst6(String tcgst6) {
        this.tcgst6 = tcgst6;
    }

    public String getTcgst9() {
        return this.tcgst9;
    }

    public void setTcgst9(String tcgst9) {
        this.tcgst9 = tcgst9;
    }

    public String getTcgst14() {
        return this.tcgst14;
    }

    public void setTcgst14(String tcgst14) {
        this.tcgst14 = tcgst14;
    }

    public String getTsgst25() {
        return this.tsgst25;
    }

    public void setTsgst25(String tsgst25) {
        this.tsgst25 = tsgst25;
    }

    public String getTsgst6() {
        return this.tsgst6;
    }

    public void setTsgst6(String tsgst6) {
        this.tsgst6 = tsgst6;
    }

    public String getTsgst9() {
        return this.tsgst9;
    }

    public void setTsgst9(String tsgst9) {
        this.tsgst9 = tsgst9;
    }

    public String getTsgst14() {
        return this.tsgst14;
    }

    public void setTsgst14(String tsgst14) {
        this.tsgst14 = tsgst14;
    }

    public String getTota44() {
        return this.tota44;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }

    public String getMode() {
        return this.mode;
    }
}

