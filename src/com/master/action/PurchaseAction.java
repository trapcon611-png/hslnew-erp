/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 *  org.apache.struts2.interceptor.ServletRequestAware
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.master.action;

import com.DB.DBConnection;
import com.master.dao.PurchaseDAO;
import com.master.model.invoicebean;
import com.master.util.AmtInWord;
import com.master.util.EnglishNumberToWords;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.interceptor.SessionAware;

public class PurchaseAction
extends ActionSupport
implements ServletRequestAware,
SessionAware,
ModelDriven<invoicebean> {
    private String po_no;
    private static final long serialVersionUID = 2725869288211208449L;
    private List<invoicebean> invoicebean_1 = new ArrayList<invoicebean>();
    private List<invoicebean> invoicebean_5 = new ArrayList<invoicebean>();
    private List<invoicebean> invoicebean_2 = new ArrayList<invoicebean>();
    private List<invoicebean> invoicebean = new ArrayList<invoicebean>();
    private List<invoicebean> purchaseReport = new ArrayList<invoicebean>();
    private List<invoicebean> purchase_view_details = new ArrayList<invoicebean>();
    HttpServletRequest request;
    private int partscount;
    private int labourcount;
    private invoicebean ib = new invoicebean();
    private String response = "";
    private boolean submit;
    private boolean printbutton2;
    private String answer = "";
    private String nparts = "";
    private String tparts = "";
    private String nntparts = "";
    private String LABAMT = "";
    private String LABTAX = "";
    private String netamt = "";
    private String naettax = "";
    private String gross = "";
    private String LABNET = "";
    double nettparts = 0.0;
    double ttttparts = 0.0;
    double tnttparts = 0.0;
    double labour1 = 0.0;
    double labour2 = 0.0;
    double total1 = 0.0;
    double total2 = 0.0;
    double labour3 = 0.0;
    double total3 = 0.0;
    double sum = 0.0;
    double sum1 = 0.0;
    double sum2 = 0.0;
    double sum3 = 0.0;
    double sum4 = 0.0;
    double sum5 = 0.0;
    double sumt1 = 0.0;
    double sumt2 = 0.0;
    double sumt3 = 0.0;
    double transport = 0.0;
    double freight = 0.0;
    double gtot = 0.0;
    private String pono;
    private String podate;
    private String termcond;
    private String vendor;
    private String dcnox;
    private String dcdatex;
    private String transmode;
    private String contactp;
    private String contactpno;
    private String shipparty;
    private String shipadd;
    private String shipgstn;
    private String shipstate;
    private String vehino;
    private Double tqty;
    private String t11qty;

    public String getPo_no() {
        return this.po_no;
    }

    public void setPo_no(String po_no) {
        this.po_no = po_no;
    }

    public String view_purchase_deatails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String customer_po_no = request.getParameter("purchase_po_no");
        String customer_code = request.getParameter("customer_no");
        String customer_name = request.getParameter("customer_name");
        String date = request.getParameter("date");
        String amount = request.getParameter("total");
        this.purchase_view_details = new PurchaseDAO().fetchForUpdatePurchaseOrder(this.purchase_view_details, customer_po_no, customer_code, date);
        System.out.println("purchase_view_details:" + this.purchase_view_details.size());
        String response = this.purchase_view_details.size() > 0 ? "success" : "fail";
        return response;
    }

    public String purchasereport() {
        this.purchaseReport = new PurchaseDAO().purchasereport(this.invoicebean);
        String response = this.purchaseReport.size() > 0 ? "success" : "fail";
        return response;
    }

    public void setServletRequest(HttpServletRequest request) {
        this.request = request;
    }

    public String FetchspareGatepassAssemblyform745() throws SQLException {
        String autoinvoice = this.request.getParameter("autoinvoice");
        try {
            this.ib = new PurchaseDAO().FetchspareGatepassAssemblyform745(autoinvoice);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String FetchspareGatepassAssemblyform745Igst() throws SQLException {
        String autoinvoice = this.request.getParameter("autoinvoice");
        try {
            this.ib = new PurchaseDAO().FetchspareGatepassAssemblyform745Igst(autoinvoice);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String openbill745() throws IOException, SQLException {
        throw new Error("Unresolved compilation problem: \n\tThe method getnvnumber(userinfo) in the type job_card_dao is not applicable for the arguments ()\n");
    }

    public String Add_New_spare() throws IOException, SQLException {
        String sparename = this.request.getParameter("sparename");
        String model = this.request.getParameter("model");
        String cprice = this.request.getParameter("cprice");
        String comprice = this.request.getParameter("comprice");
        String taxtype = this.request.getParameter("taxtype");
        String taxper = this.request.getParameter("taxper");
        String remark = this.request.getParameter("remark");
        String unit = this.request.getParameter("unit");
        this.response = new PurchaseDAO().insertdescinfo(sparename, model, cprice, comprice, taxtype, taxper, remark, unit);
        System.out.println("answer" + this.response);
        System.out.println(">>>>>>");
        return "success11";
    }

    public String Add_New_spare1() throws IOException, SQLException {
        String service_name = this.request.getParameter("service_name");
        String tax_type = this.request.getParameter("tax_type");
        String taxpercent = this.request.getParameter("taxpercent");
        String amount = this.request.getParameter("amount");
        this.response = new PurchaseDAO().insertdescinfo1(service_name, tax_type, taxpercent, amount);
        return "success11";
    }

    public String FetchspareGatepassAssemblyform() throws SQLException {
        String autoinvoice = this.request.getParameter("autoinvoice");
        try {
            this.ib = new PurchaseDAO().FetchspareGatepassAssemblyform(autoinvoice);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String FetchspareGatepassAssemblyformeway() throws SQLException {
        String autoinvoice = this.request.getParameter("autoinvoice");
        return "success";
    }

    public String FetchspareGatepassAssemblyformSales() throws SQLException {
        String autoinvoice = this.request.getParameter("autoinvoice");
        try {
            this.ib = new PurchaseDAO().FetchspareGatepassAssemblyformSales(autoinvoice);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public String Add_New_invoice_eway() throws IOException, SQLException, ParseException {
        block76: {
            boolean flag = false;
            if (this.response.equals("Notsuffqty")) {
                this.answer = "Notsuffqty";
                flag = true;
            } else {
                flag = false;
            }
            if (!flag) {
                int labourc = 0;
                int partsc = 0;
                this.tqty = 0.0;
                this.pono = this.ib.getPono();
                this.podate = this.ib.getPodate();
                this.termcond = this.ib.getTermcond();
                this.vendor = this.ib.getVendor();
                this.dcnox = this.ib.getDcnox();
                this.dcdatex = this.ib.getDcdatex();
                this.transmode = this.ib.getTransmode();
                this.contactp = this.ib.getContactp();
                this.contactpno = this.ib.getContactpno();
                try {
                    this.shipparty = this.ib.getShipparty().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    this.shipadd = this.ib.getShipadd().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    this.shipgstn = this.ib.getShipgstn().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    this.shipstate = this.ib.getShipstate().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                this.vehino = this.ib.getVehino();
                System.out.println(">>>dcno" + this.dcnox);
                int j1 = 0;
                while (j1 < this.ib.getDescription1().length) {
                    if (!this.ib.getDescription1()[j1].trim().equals("") && !this.ib.getDescription1()[j1].trim().equals(null)) {
                        if (this.ib.getBtype()[j1].equals("parts")) {
                            ++partsc;
                        }
                        if (this.ib.getBtype()[j1].equals("labour")) {
                            ++labourc;
                        }
                    }
                    ++j1;
                }
                this.labourcount = labourc;
                this.partscount = partsc;
                try {
                    DBConnection connection = new DBConnection();
                    Connection con = connection.getConnection();
                    PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master where cust_id='" + this.ib.getCustomer_Id() + "'");
                    ResultSet resultSetx = preparedStatementx.executeQuery();
                    if (resultSetx.next()) {
                        this.ib.setCustomer_name(resultSetx.getString("cust_name"));
                        this.ib.setAddress(resultSetx.getString("cust_address"));
                        this.ib.setVat(resultSetx.getString("company_vat"));
                        this.ib.setCust_subname(resultSetx.getString("cust_subname"));
                        this.ib.setState(resultSetx.getString("eng_no"));
                        String mob = "";
                        try {
                            if (!resultSetx.getString("phone_no").equals("") && !resultSetx.getString("phone_no").equals(null)) {
                                mob = resultSetx.getString("phone_no");
                            }
                        }
                        catch (Exception e) {
                            mob = "";
                        }
                        this.ib.setMobile(String.valueOf(resultSetx.getString("mobile_no")) + " " + mob);
                    }
                    if (!this.ib.getPrintbutton2().equalsIgnoreCase("printbutton2")) break block76;
                    int rr = 0;
                    boolean rr1 = false;
                    double cgst = 0.0;
                    double sgst = 0.0;
                    int j12 = 0;
                    while (j12 < this.ib.getDescription1().length) {
                        if (!this.ib.getDescription1()[j12].trim().equals("") && !this.ib.getDescription1()[j12].trim().equals(null)) {
                            String sn;
                            double tot1;
                            String tot;
                            invoicebean ib1 = new invoicebean();
                            ib1.setType_1(this.ib.getBtype()[j12]);
                            ib1.setDescription(this.ib.getDescription1()[j12]);
                            ib1.setTax_type(this.ib.getTtype()[j12]);
                            ib1.setGr1(this.ib.getGrate1()[j12]);
                            ib1.setGr2(this.ib.getGrate2()[j12]);
                            ib1.setGsa1(this.ib.getGstamount1()[j12]);
                            ib1.setPartnoo(this.ib.getPartno()[j12]);
                            ib1.setPartdatee(this.ib.getPartdate()[j12]);
                            ib1.setPartnoox(this.ib.getPartnox()[j12]);
                            ib1.setGsa2(this.ib.getGstamount2()[j12]);
                            ib1.setDisc1(this.ib.getDisc()[j12]);
                            try {
                                cgst += Double.parseDouble(this.ib.getGstamount1()[j12]);
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            try {
                                sgst += Double.parseDouble(this.ib.getGstamount1()[j12]);
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            ib1.setMyrate1(this.ib.getMyrate()[j12]);
                            PreparedStatement preparedStatementx1 = con.prepareStatement("select unit from spare_master where spare_name='" + this.ib.getDescription1()[j12] + "'");
                            ResultSet resultSetx1 = preparedStatementx1.executeQuery();
                            if (resultSetx1.next()) {
                                ib1.setUnit(resultSetx1.getString("unit"));
                            } else {
                                ib1.setUnit("");
                            }
                            try {
                                if (ib1.getUnit().equals("") || ib1.getUnit().equals(null)) {
                                    ib1.setUnit("");
                                }
                            }
                            catch (Exception e) {
                                ib1.setUnit("");
                            }
                            ib1.setTaxqmount(this.ib.getGstamount1()[j12]);
                            try {
                                ib1.setAmount(this.ib.getAmtwithdisc()[j12]);
                                Double q1 = Double.parseDouble(this.ib.getAmtwithdisc()[j12]);
                                ib1.setAmount(String.format("%.2f", q1));
                            }
                            catch (Exception q1) {
                                // empty catch block
                            }
                            try {
                                Double q = Double.parseDouble(this.ib.getQuantity1()[j12]);
                                System.out.println(">>>" + q);
                                this.tqty = this.tqty + q;
                                ib1.setQuantity(String.format("%.2f", q));
                            }
                            catch (Exception e) {
                                ib1.setQuantity("0.00");
                            }
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                tot = ib1.getAmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum = tot1 + this.sum;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                sn = "" + ++rr;
                                ib1.setSn(sn);
                            }
                            ib1.setVat(this.ib.getVat1()[j12]);
                            ib1.setTaxqmount(this.ib.getTaxqmount1()[j12]);
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                tot = ib1.getTaxqmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum1 = tot1 + this.sum1;
                            }
                            ib1.setVatamount(this.ib.getVatamount1()[j12]);
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                tot = ib1.getVatamount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum2 = tot1 + this.sum2;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                tot = ib1.getAmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum3 = tot1 + this.sum3;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                tot = ib1.getTaxqmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum4 = tot1 + this.sum4;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                tot = ib1.getVatamount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum5 = tot1 + this.sum5;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                sn = "" + ++rr;
                                ib1.setSn(sn);
                                System.out.println("srno" + ib1.getSn());
                            }
                            tot = ib1.getAmount();
                            tot1 = 0.0;
                            try {
                                tot1 = Double.parseDouble(tot);
                            }
                            catch (Exception e) {
                                tot1 = 0.0;
                            }
                            this.sumt1 = tot1 + this.sumt1;
                            ib1.setTaxqmount(this.ib.getGstamount1()[j12]);
                            String tot3 = ib1.getTaxqmount();
                            double tot8 = 0.0;
                            try {
                                tot8 = Double.parseDouble(tot3);
                            }
                            catch (Exception e) {
                                tot8 = 0.0;
                            }
                            this.sumt2 = tot8 + this.sumt2;
                            String tot99 = ib1.getVatamount();
                            double tot88 = 0.0;
                            try {
                                tot88 = Double.parseDouble(tot99);
                            }
                            catch (Exception e) {
                                tot88 = 0.0;
                            }
                            this.sumt3 = tot88 + this.sumt3;
                            this.invoicebean_1.add(ib1);
                        }
                        ++j12;
                    }
                    try {
                        PreparedStatement preparedStatementxh = con.prepareStatement("select * from invoice_hsn_details where invoiceno='" + this.ib.getInvoiceno() + "'");
                        System.out.println(preparedStatementxh);
                        ResultSet resultSetxh = preparedStatementxh.executeQuery();
                        while (resultSetxh.next()) {
                            invoicebean ib2h = new invoicebean();
                            ib2h.setHsn(resultSetxh.getString("hsncode"));
                            ib2h.setTaxablevalue(resultSetxh.getString("taxablevalue"));
                            ib2h.setSrate(resultSetxh.getString("sgstrate"));
                            ib2h.setCrate(resultSetxh.getString("cgstrate"));
                            ib2h.setSamount(resultSetxh.getString("sgstamount"));
                            ib2h.setCamount(resultSetxh.getString("cgstamount"));
                            this.invoicebean.add(ib2h);
                        }
                    }
                    catch (Exception preparedStatementxh) {
                        // empty catch block
                    }
                    this.nettparts = (double)Math.round(this.sum * 100.0) / 100.0;
                    this.nparts = String.format("%.2f", this.nettparts);
                    this.ttttparts = (double)Math.round(this.sum1 * 100.0) / 100.0;
                    this.tparts = String.format("%.2f", this.ttttparts);
                    this.tnttparts = (double)Math.round(this.sum2 * 100.0) / 100.0;
                    this.nntparts = String.format("%.2f", this.tnttparts);
                    this.labour1 = (double)Math.round(this.sum3 * 100.0) / 100.0;
                    this.LABAMT = String.format("%.2f", this.labour1);
                    this.labour2 = (double)Math.round(this.sum4 * 100.0) / 100.0;
                    this.LABTAX = String.format("%.2f", this.labour2);
                    this.labour3 = (double)Math.round(this.sum5 * 100.0) / 100.0;
                    this.LABNET = String.format("%.2f", this.labour3);
                    this.total1 = (double)Math.round(this.sumt1 * 100.0) / 100.0;
                    this.netamt = String.format("%.2f", this.total1);
                    this.total2 = (double)Math.round(this.sumt2 * 100.0) / 100.0;
                    this.naettax = String.format("%.2f", this.total2 + this.total2);
                    this.total3 = Math.round(this.sumt3);
                    this.gross = String.format("%.2f", this.total3);
                    BigDecimal tabono = BigDecimal.ZERO;
                    this.ib.setHh1(String.format("%.2f", this.tqty));
                    this.ib.setTparts(this.tparts);
                    this.ib.setNtparts(this.nparts);
                    this.ib.setLAB2(this.LABTAX);
                    this.ib.setLAB1(this.LABAMT);
                    this.ib.setLAB3(this.LABNET);
                    this.ib.setNntparts(this.nntparts);
                    this.ib.setNetamt(this.netamt);
                    this.ib.setTax(this.naettax);
                    this.ib.setCgst(String.format("%.2f", cgst));
                    this.ib.setSgst(String.format("%.2f", sgst));
                    this.ib.setGrossamt(this.gross);
                    double gtotal = 0.0;
                    double freight = 0.0;
                    double transport = 0.0;
                    try {
                        freight = Double.parseDouble(this.ib.getFreight());
                    }
                    catch (Exception e) {
                        freight = 0.0;
                    }
                    try {
                        transport = Double.parseDouble(this.ib.getTransport());
                    }
                    catch (Exception e) {
                        transport = 0.0;
                    }
                    this.ib.setFreight(String.format("%.2f", freight));
                    this.ib.setTransport(String.format("%.2f", transport));
                    gtotal = this.total3 + freight + transport;
                    this.ib.setGgtotal(String.format("%.2f", gtotal));
                    int j13 = 0;
                    while (j13 < this.ib.getT().length) {
                        invoicebean ib2 = new invoicebean();
                        ib2.setVvtaxtype(this.ib.getT()[j13]);
                        ib2.setVvtaxableamt(this.ib.getA()[j13]);
                        ib2.setVvtax(this.ib.getA2()[j13]);
                        this.invoicebean_5.add(ib2);
                        ++j13;
                    }
                    try {
                        String WholeNumber = "";
                        String Decimal = "";
                        String StringOfOne = this.ib.getGgtotal();
                        boolean isDecimal = false;
                        int decimalIndex = StringOfOne.lastIndexOf(".");
                        if (decimalIndex >= 0) {
                            WholeNumber = StringOfOne.substring(0, decimalIndex);
                            Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                            isDecimal = true;
                        } else {
                            WholeNumber = this.ib.getGrossamt();
                        }
                        if (isDecimal) {
                            String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                            this.ib.setAmountinwords(temp.toUpperCase());
                        } else {
                            String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.ib.getGrossamt())) + "  only";
                            this.ib.setAmountinwords(temp.toUpperCase());
                        }
                    }
                    catch (Exception e) {
                        System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
                    }
                    this.answer = this.response.equalsIgnoreCase("") ? "fail" : "print3";
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
        System.out.println(this.ib.getMobile());
        return this.answer;
    }

    public String Add_New_purchase() throws IOException, SQLException, ParseException {
        block76: {
            boolean flag = false;
            System.out.println("sandeep 1");
            HttpServletRequest request = ServletActionContext.getRequest();
            String invoice_no = request.getParameter("invoice_no");
            String lead_no = request.getParameter("lead_no");
            this.response = new PurchaseDAO().insertCustomerInfo(this.ib, invoice_no, lead_no);
            System.out.println("dsadddddd>>" + this.response);
            if (this.response.equals("Notsuffqty")) {
                this.answer = "Notsuffqty";
                flag = true;
            } else {
                flag = false;
            }
            if (!flag) {
                int labourc = 0;
                int partsc = 0;
                this.tqty = 0.0;
                this.pono = this.ib.getPono();
                this.podate = this.ib.getPodate();
                this.termcond = this.ib.getTermcond();
                this.vendor = this.ib.getVendor();
                this.dcnox = this.ib.getDcnox();
                this.dcdatex = this.ib.getDcdatex();
                this.transmode = this.ib.getTransmode();
                this.contactp = this.ib.getContactp();
                this.contactpno = this.ib.getContactpno();
                try {
                    this.shipparty = this.ib.getShipparty().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    this.shipadd = this.ib.getShipadd().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    this.shipgstn = this.ib.getShipgstn().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    this.shipstate = this.ib.getShipstate().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                this.vehino = this.ib.getVehino();
                System.out.println(">>>dcno" + this.dcnox);
                int j1 = 0;
                while (j1 < this.ib.getDescription1().length) {
                    if (!this.ib.getDescription1()[j1].trim().equals("") && !this.ib.getDescription1()[j1].trim().equals(null)) {
                        if (this.ib.getBtype()[j1].equals("parts")) {
                            ++partsc;
                        }
                        if (this.ib.getBtype()[j1].equals("labour")) {
                            ++labourc;
                        }
                    }
                    ++j1;
                }
                this.labourcount = labourc;
                this.partscount = partsc;
                try {
                    DBConnection connection = new DBConnection();
                    Connection con = connection.getConnection();
                    PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master_details where customer_no='" + this.ib.getCustomer_Id() + "'");
                    ResultSet resultSetx = preparedStatementx.executeQuery();
                    if (resultSetx.next()) {
                        this.ib.setCustomer_name(resultSetx.getString("customer_name"));
                        this.ib.setAddress(resultSetx.getString("customer_address"));
                        this.ib.setVat("");
                        this.ib.setCust_subname("");
                        this.ib.setState("state");
                        String mob = "mobile_no";
                        try {
                            if (!resultSetx.getString("mobile_no").equals("") && !resultSetx.getString("mobile_no").equals(null)) {
                                mob = resultSetx.getString("mobile_no");
                            }
                        }
                        catch (Exception e) {
                            mob = "";
                        }
                        this.ib.setMobile(String.valueOf(resultSetx.getString("mobile_no")) + " " + mob);
                    }
                    if (!this.ib.getPrintbutton2().equalsIgnoreCase("printbutton2")) break block76;
                    int rr = 0;
                    boolean rr1 = false;
                    double cgst = 0.0;
                    double sgst = 0.0;
                    int j12 = 0;
                    while (j12 < this.ib.getDescription1().length) {
                        if (!this.ib.getDescription1()[j12].trim().equals("") && !this.ib.getDescription1()[j12].trim().equals(null)) {
                            String sn;
                            double tot1;
                            String tot;
                            invoicebean ib1 = new invoicebean();
                            ib1.setType_1(this.ib.getBtype()[j12]);
                            ib1.setDescription(this.ib.getDescription1()[j12]);
                            ib1.setTax_type(this.ib.getTtype()[j12]);
                            ib1.setGr1(this.ib.getGrate1()[j12]);
                            ib1.setGr2(this.ib.getGrate2()[j12]);
                            ib1.setGsa1(this.ib.getGstamount1()[j12]);
                            ib1.setPartnoo(this.ib.getPartno()[j12]);
                            ib1.setPartdatee(this.ib.getPartdate()[j12]);
                            ib1.setPartnoox(this.ib.getPartnox()[j12]);
                            ib1.setGsa2(this.ib.getGstamount2()[j12]);
                            ib1.setDisc1(this.ib.getDisc()[j12]);
                            try {
                                cgst += Double.parseDouble(this.ib.getGstamount1()[j12]);
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            try {
                                sgst += Double.parseDouble(this.ib.getGstamount1()[j12]);
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            ib1.setMyrate1(this.ib.getMyrate()[j12]);
                            PreparedStatement preparedStatementx1 = con.prepareStatement("select unit from  item_master where item_name='" + this.ib.getDescription1()[j12] + "'");
                            ResultSet resultSetx1 = preparedStatementx1.executeQuery();
                            if (resultSetx1.next()) {
                                ib1.setUnit(resultSetx1.getString("unit"));
                            } else {
                                ib1.setUnit("");
                            }
                            try {
                                if (ib1.getUnit().equals("") || ib1.getUnit().equals(null)) {
                                    ib1.setUnit("");
                                }
                            }
                            catch (Exception e) {
                                ib1.setUnit("");
                            }
                            ib1.setTaxqmount(this.ib.getGstamount1()[j12]);
                            try {
                                ib1.setAmount(this.ib.getAmtwithdisc()[j12]);
                                Double q1 = Double.parseDouble(this.ib.getAmtwithdisc()[j12]);
                                ib1.setAmount(String.format("%.2f", q1));
                            }
                            catch (Exception q1) {
                                // empty catch block
                            }
                            try {
                                Double q = Double.parseDouble(this.ib.getQuantity1()[j12]);
                                System.out.println(">>>" + q);
                                this.tqty = this.tqty + q;
                                ib1.setQuantity(String.format("%.2f", q));
                            }
                            catch (Exception e) {
                                ib1.setQuantity("0.00");
                            }
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                tot = ib1.getAmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum = tot1 + this.sum;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                sn = "" + ++rr;
                                ib1.setSn(sn);
                            }
                            ib1.setVat(this.ib.getVat1()[j12]);
                            ib1.setTaxqmount(this.ib.getTaxqmount1()[j12]);
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                tot = ib1.getTaxqmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum1 = tot1 + this.sum1;
                            }
                            ib1.setVatamount(this.ib.getVatamount1()[j12]);
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                tot = ib1.getVatamount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum2 = tot1 + this.sum2;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                tot = ib1.getAmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum3 = tot1 + this.sum3;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                tot = ib1.getTaxqmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum4 = tot1 + this.sum4;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                tot = ib1.getVatamount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum5 = tot1 + this.sum5;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                sn = "" + ++rr;
                                ib1.setSn(sn);
                                System.out.println("srno" + ib1.getSn());
                            }
                            tot = ib1.getAmount();
                            tot1 = 0.0;
                            try {
                                tot1 = Double.parseDouble(tot);
                            }
                            catch (Exception e) {
                                tot1 = 0.0;
                            }
                            this.sumt1 = tot1 + this.sumt1;
                            ib1.setTaxqmount(this.ib.getGstamount1()[j12]);
                            String tot3 = ib1.getTaxqmount();
                            double tot8 = 0.0;
                            try {
                                tot8 = Double.parseDouble(tot3);
                            }
                            catch (Exception e) {
                                tot8 = 0.0;
                            }
                            this.sumt2 = tot8 + this.sumt2;
                            String tot99 = ib1.getVatamount();
                            double tot88 = 0.0;
                            try {
                                tot88 = Double.parseDouble(tot99);
                            }
                            catch (Exception e) {
                                tot88 = 0.0;
                            }
                            this.sumt3 = tot88 + this.sumt3;
                            this.invoicebean_1.add(ib1);
                        }
                        ++j12;
                    }
                    try {
                        PreparedStatement preparedStatementxh = con.prepareStatement("select * from invoice_hsn_details where invoiceno='" + this.ib.getInvoiceno() + "'");
                        System.out.println(preparedStatementxh);
                        ResultSet resultSetxh = preparedStatementxh.executeQuery();
                        while (resultSetxh.next()) {
                            invoicebean ib2h = new invoicebean();
                            ib2h.setHsn(resultSetxh.getString("hsncode"));
                            ib2h.setTaxablevalue(resultSetxh.getString("taxablevalue"));
                            ib2h.setSrate(resultSetxh.getString("sgstrate"));
                            ib2h.setCrate(resultSetxh.getString("cgstrate"));
                            ib2h.setSamount(resultSetxh.getString("sgstamount"));
                            ib2h.setCamount(resultSetxh.getString("cgstamount"));
                            this.invoicebean.add(ib2h);
                        }
                    }
                    catch (Exception preparedStatementxh) {
                        // empty catch block
                    }
                    this.nettparts = (double)Math.round(this.sum * 100.0) / 100.0;
                    this.nparts = String.format("%.2f", this.nettparts);
                    this.ttttparts = (double)Math.round(this.sum1 * 100.0) / 100.0;
                    this.tparts = String.format("%.2f", this.ttttparts);
                    this.tnttparts = (double)Math.round(this.sum2 * 100.0) / 100.0;
                    this.nntparts = String.format("%.2f", this.tnttparts);
                    this.labour1 = (double)Math.round(this.sum3 * 100.0) / 100.0;
                    this.LABAMT = String.format("%.2f", this.labour1);
                    this.labour2 = (double)Math.round(this.sum4 * 100.0) / 100.0;
                    this.LABTAX = String.format("%.2f", this.labour2);
                    this.labour3 = (double)Math.round(this.sum5 * 100.0) / 100.0;
                    this.LABNET = String.format("%.2f", this.labour3);
                    this.total1 = (double)Math.round(this.sumt1 * 100.0) / 100.0;
                    this.netamt = String.format("%.2f", this.total1);
                    this.total2 = (double)Math.round(this.sumt2 * 100.0) / 100.0;
                    this.naettax = String.format("%.2f", this.total2 + this.total2);
                    this.total3 = Math.round(this.sumt3);
                    this.gross = String.format("%.2f", this.total3);
                    BigDecimal tabono = BigDecimal.ZERO;
                    this.ib.setHh1(String.format("%.2f", this.tqty));
                    this.ib.setTparts(this.tparts);
                    this.ib.setNtparts(this.nparts);
                    this.ib.setLAB2(this.LABTAX);
                    this.ib.setLAB1(this.LABAMT);
                    this.ib.setLAB3(this.LABNET);
                    this.ib.setNntparts(this.nntparts);
                    this.ib.setNetamt(this.netamt);
                    this.ib.setTax(this.naettax);
                    this.ib.setCgst(String.format("%.2f", cgst));
                    this.ib.setSgst(String.format("%.2f", sgst));
                    this.ib.setGrossamt(this.gross);
                    double gtotal = 0.0;
                    double freight = 0.0;
                    double transport = 0.0;
                    try {
                        freight = Double.parseDouble(this.ib.getFreight());
                    }
                    catch (Exception e) {
                        freight = 0.0;
                    }
                    try {
                        transport = Double.parseDouble(this.ib.getTransport());
                    }
                    catch (Exception e) {
                        transport = 0.0;
                    }
                    this.ib.setFreight(String.format("%.2f", freight));
                    this.ib.setTransport(String.format("%.2f", transport));
                    gtotal = this.total3 + freight + transport;
                    this.ib.setGgtotal(String.format("%.2f", gtotal));
                    int j13 = 0;
                    while (j13 < this.ib.getT().length) {
                        invoicebean ib2 = new invoicebean();
                        ib2.setVvtaxtype(this.ib.getT()[j13]);
                        ib2.setVvtaxableamt(this.ib.getA()[j13]);
                        ib2.setVvtax(this.ib.getA2()[j13]);
                        this.invoicebean_5.add(ib2);
                        ++j13;
                    }
                    try {
                        String WholeNumber = "";
                        String Decimal = "";
                        String StringOfOne = this.ib.getGgtotal();
                        boolean isDecimal = false;
                        int decimalIndex = StringOfOne.lastIndexOf(".");
                        if (decimalIndex >= 0) {
                            WholeNumber = StringOfOne.substring(0, decimalIndex);
                            Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                            isDecimal = true;
                        } else {
                            WholeNumber = this.ib.getGrossamt();
                        }
                        if (isDecimal) {
                            String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                            this.ib.setAmountinwords(temp.toUpperCase());
                        } else {
                            String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.ib.getGrossamt())) + "  only";
                            this.ib.setAmountinwords(temp.toUpperCase());
                        }
                    }
                    catch (Exception e) {
                        System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
                    }
                    this.answer = this.response.equalsIgnoreCase("") ? "fail" : "print3";
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
        System.out.println(this.ib.getMobile());
        return this.answer;
    }

    public String Add_New_invoice_igst() throws IOException, SQLException, ParseException {
        block65: {
            boolean flag = false;
            this.response = new PurchaseDAO().insertCustomerInfoIgst(this.ib);
            int labourc = 0;
            int partsc = 0;
            this.pono = this.ib.getPono();
            this.podate = this.ib.getPodate();
            this.termcond = this.ib.getTermcond();
            this.vendor = this.ib.getVendor();
            int j1 = 0;
            while (j1 < this.ib.getDescription1().length) {
                if (!this.ib.getDescription1()[j1].trim().equals("") && !this.ib.getDescription1()[j1].trim().equals(null)) {
                    if (this.ib.getBtype()[j1].equals("parts")) {
                        ++partsc;
                    }
                    if (this.ib.getBtype()[j1].equals("labour")) {
                        ++labourc;
                    }
                }
                ++j1;
            }
            this.labourcount = labourc;
            this.partscount = partsc;
            try {
                DBConnection connection = new DBConnection();
                Connection con = connection.getConnection();
                PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master where cust_id='" + this.ib.getCustomer_Id() + "'");
                ResultSet resultSetx = preparedStatementx.executeQuery();
                if (resultSetx.next()) {
                    this.ib.setCustomer_name(resultSetx.getString("cust_name"));
                    this.ib.setAddress(resultSetx.getString("cust_address"));
                    this.ib.setVat(resultSetx.getString("company_vat"));
                    this.ib.setCust_subname(resultSetx.getString("cust_subname"));
                    this.ib.setState(resultSetx.getString("eng_no"));
                    String mob = "";
                    try {
                        if (!resultSetx.getString("phone_no").equals("") && !resultSetx.getString("phone_no").equals(null)) {
                            mob = resultSetx.getString("phone_no");
                        }
                    }
                    catch (Exception e) {
                        mob = "";
                    }
                    this.ib.setMobile(String.valueOf(resultSetx.getString("mobile_no")) + " " + mob);
                }
                if (!this.ib.getPrintbutton2().equalsIgnoreCase("printbutton2")) break block65;
                int rr = 0;
                boolean rr1 = false;
                double cgst = 0.0;
                double sgst = 0.0;
                int j12 = 0;
                while (j12 < this.ib.getDescription1().length) {
                    if (!this.ib.getDescription1()[j12].trim().equals("") && !this.ib.getDescription1()[j12].trim().equals(null)) {
                        String sn;
                        double tot1;
                        String tot;
                        invoicebean ib1 = new invoicebean();
                        ib1.setType_1(this.ib.getBtype()[j12]);
                        ib1.setDescription(this.ib.getDescription1()[j12]);
                        ib1.setTax_type(this.ib.getTtype()[j12]);
                        ib1.setGr1(this.ib.getGrate1()[j12]);
                        ib1.setGr2(this.ib.getGrate2()[j12]);
                        ib1.setGsa1(this.ib.getGstamount1()[j12]);
                        ib1.setPartnoo(this.ib.getPartno()[j12]);
                        ib1.setPartdatee(this.ib.getPartdate()[j12]);
                        ib1.setPartnoox(this.ib.getPartnox()[j12]);
                        ib1.setDisc1(this.ib.getDisc()[j12]);
                        ib1.setGsa2(this.ib.getGstamount2()[j12]);
                        try {
                            cgst += Double.parseDouble(this.ib.getGstamount1()[j12]);
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        try {
                            sgst += Double.parseDouble(this.ib.getGstamount1()[j12]);
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        ib1.setMyrate1(this.ib.getMyrate()[j12]);
                        PreparedStatement preparedStatementx1 = con.prepareStatement("select unit from spare_master where spare_name='" + this.ib.getDescription1()[j12] + "'");
                        ResultSet resultSetx1 = preparedStatementx1.executeQuery();
                        if (resultSetx1.next()) {
                            ib1.setUnit(resultSetx1.getString("unit"));
                        } else {
                            ib1.setUnit("");
                        }
                        try {
                            if (ib1.getUnit().equals("") || ib1.getUnit().equals(null)) {
                                ib1.setUnit("");
                            }
                        }
                        catch (Exception e) {
                            ib1.setUnit("");
                        }
                        try {
                            ib1.setAmount(this.ib.getAmount1()[j12]);
                            Double q1 = Double.parseDouble(this.ib.getAmount1()[j12]);
                            ib1.setAmount(String.format("%.2f", q1));
                        }
                        catch (Exception q1) {
                            // empty catch block
                        }
                        try {
                            Double q = Double.parseDouble(this.ib.getQuantity1()[j12]);
                            System.out.println(">>>" + q);
                            ib1.setQuantity(String.format("%.2f", q));
                        }
                        catch (Exception e) {
                            ib1.setQuantity("0.00");
                        }
                        if (ib1.getType_1().equalsIgnoreCase("parts")) {
                            tot = ib1.getAmount();
                            tot1 = 0.0;
                            try {
                                tot1 = Double.parseDouble(tot);
                            }
                            catch (Exception e) {
                                tot1 = 0.0;
                            }
                            this.sum = tot1 + this.sum;
                        }
                        if (ib1.getType_1().equalsIgnoreCase("parts")) {
                            sn = "" + ++rr;
                            ib1.setSn(sn);
                        }
                        ib1.setVat(this.ib.getVat1()[j12]);
                        ib1.setTaxqmount(this.ib.getTaxqmount1()[j12]);
                        if (ib1.getType_1().equalsIgnoreCase("parts")) {
                            tot = ib1.getTaxqmount();
                            tot1 = 0.0;
                            try {
                                tot1 = Double.parseDouble(tot);
                            }
                            catch (Exception e) {
                                tot1 = 0.0;
                            }
                            this.sum1 = tot1 + this.sum1;
                        }
                        ib1.setVatamount(this.ib.getVatamount1()[j12]);
                        if (ib1.getType_1().equalsIgnoreCase("parts")) {
                            tot = ib1.getVatamount();
                            tot1 = 0.0;
                            try {
                                tot1 = Double.parseDouble(tot);
                            }
                            catch (Exception e) {
                                tot1 = 0.0;
                            }
                            this.sum2 = tot1 + this.sum2;
                        }
                        if (ib1.getType_1().equalsIgnoreCase("labour")) {
                            tot = ib1.getAmount();
                            tot1 = 0.0;
                            try {
                                tot1 = Double.parseDouble(tot);
                            }
                            catch (Exception e) {
                                tot1 = 0.0;
                            }
                            this.sum3 = tot1 + this.sum3;
                        }
                        if (ib1.getType_1().equalsIgnoreCase("labour")) {
                            tot = ib1.getTaxqmount();
                            tot1 = 0.0;
                            try {
                                tot1 = Double.parseDouble(tot);
                            }
                            catch (Exception e) {
                                tot1 = 0.0;
                            }
                            this.sum4 = tot1 + this.sum4;
                        }
                        if (ib1.getType_1().equalsIgnoreCase("labour")) {
                            tot = ib1.getVatamount();
                            tot1 = 0.0;
                            try {
                                tot1 = Double.parseDouble(tot);
                            }
                            catch (Exception e) {
                                tot1 = 0.0;
                            }
                            this.sum5 = tot1 + this.sum5;
                        }
                        if (ib1.getType_1().equalsIgnoreCase("labour")) {
                            sn = "" + ++rr;
                            ib1.setSn(sn);
                            System.out.println("srno" + ib1.getSn());
                        }
                        tot = ib1.getAmount();
                        tot1 = 0.0;
                        try {
                            tot1 = Double.parseDouble(tot);
                        }
                        catch (Exception e) {
                            tot1 = 0.0;
                        }
                        this.sumt1 = tot1 + this.sumt1;
                        String tot3 = ib1.getTaxqmount();
                        double tot8 = 0.0;
                        try {
                            tot8 = Double.parseDouble(tot3);
                        }
                        catch (Exception e) {
                            tot8 = 0.0;
                        }
                        this.sumt2 = tot8 + this.sumt2;
                        String tot99 = ib1.getVatamount();
                        double tot88 = 0.0;
                        try {
                            tot88 = Double.parseDouble(tot99);
                        }
                        catch (Exception e) {
                            tot88 = 0.0;
                        }
                        this.sumt3 = tot88 + this.sumt3;
                        this.invoicebean_1.add(ib1);
                    }
                    ++j12;
                }
                try {
                    PreparedStatement preparedStatementxh = con.prepareStatement("select * from invoice_hsn_details where invoiceno='" + this.ib.getInvoiceno() + "'");
                    System.out.println(preparedStatementxh);
                    ResultSet resultSetxh = preparedStatementxh.executeQuery();
                    while (resultSetxh.next()) {
                        invoicebean ib2h = new invoicebean();
                        ib2h.setHsn(resultSetxh.getString("hsncode"));
                        ib2h.setTaxablevalue(resultSetxh.getString("taxablevalue"));
                        ib2h.setSrate(resultSetxh.getString("sgstrate"));
                        ib2h.setCrate(resultSetxh.getString("cgstrate"));
                        ib2h.setSamount(resultSetxh.getString("sgstamount"));
                        ib2h.setCamount(resultSetxh.getString("cgstamount"));
                        this.invoicebean.add(ib2h);
                    }
                }
                catch (Exception preparedStatementxh) {
                    // empty catch block
                }
                this.nettparts = (double)Math.round(this.sum * 100.0) / 100.0;
                this.nparts = String.format("%.2f", this.nettparts);
                this.ttttparts = (double)Math.round(this.sum1 * 100.0) / 100.0;
                this.tparts = String.format("%.2f", this.ttttparts);
                this.tnttparts = (double)Math.round(this.sum2 * 100.0) / 100.0;
                this.nntparts = String.format("%.2f", this.tnttparts);
                this.labour1 = (double)Math.round(this.sum3 * 100.0) / 100.0;
                this.LABAMT = String.format("%.2f", this.labour1);
                this.labour2 = (double)Math.round(this.sum4 * 100.0) / 100.0;
                this.LABTAX = String.format("%.2f", this.labour2);
                this.labour3 = (double)Math.round(this.sum5 * 100.0) / 100.0;
                this.LABNET = String.format("%.2f", this.labour3);
                this.total1 = (double)Math.round(this.sumt1 * 100.0) / 100.0;
                this.netamt = String.format("%.2f", this.total1);
                this.total2 = (double)Math.round(this.sumt2 * 100.0) / 100.0;
                this.naettax = String.format("%.2f", this.total2);
                this.total3 = Math.round(this.sumt3);
                this.gross = String.format("%.2f", this.total3);
                BigDecimal tabono = BigDecimal.ZERO;
                this.ib.setTparts(this.tparts);
                this.ib.setNtparts(this.nparts);
                this.ib.setLAB2(this.LABTAX);
                this.ib.setLAB1(this.LABAMT);
                this.ib.setLAB3(this.LABNET);
                this.ib.setNntparts(this.nntparts);
                this.ib.setNetamt(this.netamt);
                this.ib.setTax(String.valueOf(cgst));
                this.ib.setCgst(String.format("%.2f", cgst));
                this.ib.setSgst(String.format("%.2f", sgst));
                this.ib.setGrossamt(this.gross);
                double gtotal = 0.0;
                double freight = 0.0;
                double transport = 0.0;
                try {
                    freight = Double.parseDouble(this.ib.getFreight());
                }
                catch (Exception e) {
                    freight = 0.0;
                }
                try {
                    transport = Double.parseDouble(this.ib.getTransport());
                }
                catch (Exception e) {
                    transport = 0.0;
                }
                this.ib.setFreight(String.format("%.2f", freight));
                this.ib.setTransport(String.format("%.2f", transport));
                gtotal = this.total3 + freight + transport;
                this.ib.setGgtotal(String.format("%.2f", gtotal));
                int j13 = 0;
                while (j13 < this.ib.getT().length) {
                    invoicebean ib2 = new invoicebean();
                    ib2.setVvtaxtype(this.ib.getT()[j13]);
                    ib2.setVvtaxableamt(this.ib.getA()[j13]);
                    ib2.setVvtax(this.ib.getA2()[j13]);
                    this.invoicebean_5.add(ib2);
                    ++j13;
                }
                try {
                    String WholeNumber = "";
                    String Decimal = "";
                    String StringOfOne = this.ib.getGgtotal();
                    boolean isDecimal = false;
                    int decimalIndex = StringOfOne.lastIndexOf(".");
                    if (decimalIndex >= 0) {
                        WholeNumber = StringOfOne.substring(0, decimalIndex);
                        Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                        isDecimal = true;
                    } else {
                        WholeNumber = this.ib.getGgtotal();
                    }
                    if (isDecimal) {
                        String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                        this.ib.setAmountinwords(temp.toUpperCase());
                    } else {
                        String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.ib.getGrossamt())) + "  only";
                        this.ib.setAmountinwords(temp.toUpperCase());
                    }
                }
                catch (Exception e) {
                    System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
                }
                this.answer = this.response.equalsIgnoreCase("") ? "fail" : "print3";
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return this.answer;
    }

    public String Add_Sales_Return() throws IOException, SQLException, ParseException {
        boolean flag = false;
        this.response = new PurchaseDAO().insertSalesReturn(this.ib);
        if (this.response.equals("Notsuffqty")) {
            this.answer = "Notsuffqty";
        }
        this.answer = this.response.equals("success") ? "success" : "fail";
        return this.answer;
    }

    public String Add_Sales_Return_Igst() throws IOException, SQLException, ParseException {
        boolean flag = false;
        this.response = new PurchaseDAO().insertSalesReturnIgst(this.ib);
        if (this.response.equals("Notsuffqty")) {
            this.answer = "Notsuffqty";
        }
        this.answer = this.response.equals("success") ? "success" : "fail";
        return this.answer;
    }

    public String Add_New_invoice_wotax() throws IOException, SQLException, ParseException {
        block76: {
            boolean flag = false;
            this.response = new PurchaseDAO().insertCustomerInfowotax(this.ib);
            if (this.response.equals("Notsuffqty")) {
                this.answer = "Notsuffqty";
                flag = true;
            } else {
                flag = false;
            }
            if (!flag) {
                int labourc = 0;
                int partsc = 0;
                this.tqty = 0.0;
                this.pono = this.ib.getPono();
                this.podate = this.ib.getPodate();
                this.termcond = this.ib.getTermcond();
                this.vendor = this.ib.getVendor();
                this.dcnox = this.ib.getDcnox();
                this.dcdatex = this.ib.getDcdatex();
                this.transmode = this.ib.getTransmode();
                this.contactp = this.ib.getContactp();
                this.contactpno = this.ib.getContactpno();
                try {
                    this.shipparty = this.ib.getShipparty().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    this.shipadd = this.ib.getShipadd().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    this.shipgstn = this.ib.getShipgstn().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    this.shipstate = this.ib.getShipstate().trim();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                this.vehino = this.ib.getVehino();
                System.out.println(">>>dcno" + this.dcnox);
                int j1 = 0;
                while (j1 < this.ib.getDescription1().length) {
                    if (!this.ib.getDescription1()[j1].trim().equals("") && !this.ib.getDescription1()[j1].trim().equals(null)) {
                        if (this.ib.getBtype()[j1].equals("parts")) {
                            ++partsc;
                        }
                        if (this.ib.getBtype()[j1].equals("labour")) {
                            ++labourc;
                        }
                    }
                    ++j1;
                }
                this.labourcount = labourc;
                this.partscount = partsc;
                try {
                    DBConnection connection = new DBConnection();
                    Connection con = connection.getConnection();
                    PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master where cust_id='" + this.ib.getCustomer_Id() + "'");
                    ResultSet resultSetx = preparedStatementx.executeQuery();
                    if (resultSetx.next()) {
                        this.ib.setCustomer_name(resultSetx.getString("cust_name"));
                        this.ib.setAddress(resultSetx.getString("cust_address"));
                        this.ib.setVat(resultSetx.getString("company_vat"));
                        this.ib.setCust_subname(resultSetx.getString("cust_subname"));
                        this.ib.setState(resultSetx.getString("eng_no"));
                        String mob = "";
                        try {
                            if (!resultSetx.getString("phone_no").equals("") && !resultSetx.getString("phone_no").equals(null)) {
                                mob = resultSetx.getString("phone_no");
                            }
                        }
                        catch (Exception e) {
                            mob = "";
                        }
                        this.ib.setMobile(String.valueOf(resultSetx.getString("mobile_no")) + " " + mob);
                    }
                    if (!this.ib.getPrintbutton2().equalsIgnoreCase("printbutton2")) break block76;
                    int rr = 0;
                    boolean rr1 = false;
                    double cgst = 0.0;
                    double sgst = 0.0;
                    int j12 = 0;
                    while (j12 < this.ib.getDescription1().length) {
                        if (!this.ib.getDescription1()[j12].trim().equals("") && !this.ib.getDescription1()[j12].trim().equals(null)) {
                            String sn;
                            double tot1;
                            String tot;
                            invoicebean ib1 = new invoicebean();
                            ib1.setType_1(this.ib.getBtype()[j12]);
                            ib1.setDescription(this.ib.getDescription1()[j12]);
                            ib1.setTax_type(this.ib.getTtype()[j12]);
                            ib1.setGr1(this.ib.getGrate1()[j12]);
                            ib1.setGr2(this.ib.getGrate2()[j12]);
                            ib1.setGsa1(this.ib.getGstamount1()[j12]);
                            ib1.setPartnoo(this.ib.getPartno()[j12]);
                            ib1.setPartdatee(this.ib.getPartdate()[j12]);
                            ib1.setPartnoox(this.ib.getPartnox()[j12]);
                            ib1.setGsa2(this.ib.getGstamount2()[j12]);
                            ib1.setDisc1(this.ib.getDisc()[j12]);
                            try {
                                cgst += Double.parseDouble(this.ib.getGstamount1()[j12]);
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            try {
                                sgst += Double.parseDouble(this.ib.getGstamount1()[j12]);
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            ib1.setMyrate1(this.ib.getMyrate()[j12]);
                            PreparedStatement preparedStatementx1 = con.prepareStatement("select unit from spare_master where spare_name='" + this.ib.getDescription1()[j12] + "'");
                            ResultSet resultSetx1 = preparedStatementx1.executeQuery();
                            if (resultSetx1.next()) {
                                ib1.setUnit(resultSetx1.getString("unit"));
                            } else {
                                ib1.setUnit("");
                            }
                            try {
                                if (ib1.getUnit().equals("") || ib1.getUnit().equals(null)) {
                                    ib1.setUnit("");
                                }
                            }
                            catch (Exception e) {
                                ib1.setUnit("");
                            }
                            ib1.setTaxqmount(this.ib.getGstamount1()[j12]);
                            try {
                                ib1.setAmount(this.ib.getAmtwithdisc()[j12]);
                                Double q1 = Double.parseDouble(this.ib.getAmtwithdisc()[j12]);
                                ib1.setAmount(String.format("%.2f", q1));
                            }
                            catch (Exception q1) {
                                // empty catch block
                            }
                            try {
                                Double q = Double.parseDouble(this.ib.getQuantity1()[j12]);
                                System.out.println(">>>" + q);
                                this.tqty = this.tqty + q;
                                ib1.setQuantity(String.format("%.2f", q));
                            }
                            catch (Exception e) {
                                ib1.setQuantity("0.00");
                            }
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                tot = ib1.getAmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum = tot1 + this.sum;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                sn = "" + ++rr;
                                ib1.setSn(sn);
                            }
                            ib1.setVat(this.ib.getVat1()[j12]);
                            ib1.setTaxqmount(this.ib.getTaxqmount1()[j12]);
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                tot = ib1.getTaxqmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum1 = tot1 + this.sum1;
                            }
                            ib1.setVatamount(this.ib.getVatamount1()[j12]);
                            if (ib1.getType_1().equalsIgnoreCase("parts")) {
                                tot = ib1.getVatamount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum2 = tot1 + this.sum2;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                tot = ib1.getAmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum3 = tot1 + this.sum3;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                tot = ib1.getTaxqmount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum4 = tot1 + this.sum4;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                tot = ib1.getVatamount();
                                tot1 = 0.0;
                                try {
                                    tot1 = Double.parseDouble(tot);
                                }
                                catch (Exception e) {
                                    tot1 = 0.0;
                                }
                                this.sum5 = tot1 + this.sum5;
                            }
                            if (ib1.getType_1().equalsIgnoreCase("labour")) {
                                sn = "" + ++rr;
                                ib1.setSn(sn);
                                System.out.println("srno" + ib1.getSn());
                            }
                            tot = ib1.getAmount();
                            tot1 = 0.0;
                            try {
                                tot1 = Double.parseDouble(tot);
                            }
                            catch (Exception e) {
                                tot1 = 0.0;
                            }
                            this.sumt1 = tot1 + this.sumt1;
                            ib1.setTaxqmount(this.ib.getGstamount1()[j12]);
                            String tot3 = ib1.getTaxqmount();
                            double tot8 = 0.0;
                            try {
                                tot8 = Double.parseDouble(tot3);
                            }
                            catch (Exception e) {
                                tot8 = 0.0;
                            }
                            this.sumt2 = tot8 + this.sumt2;
                            String tot99 = ib1.getAmount();
                            double tot88 = 0.0;
                            try {
                                tot88 = Double.parseDouble(tot99);
                            }
                            catch (Exception e) {
                                tot88 = 0.0;
                            }
                            this.sumt3 = tot88 + this.sumt3;
                            this.invoicebean_1.add(ib1);
                        }
                        ++j12;
                    }
                    try {
                        PreparedStatement preparedStatementxh = con.prepareStatement("select * from invoice_hsn_details where invoiceno='" + this.ib.getInvoiceno() + "'");
                        System.out.println(preparedStatementxh);
                        ResultSet resultSetxh = preparedStatementxh.executeQuery();
                        while (resultSetxh.next()) {
                            invoicebean ib2h = new invoicebean();
                            ib2h.setHsn(resultSetxh.getString("hsncode"));
                            ib2h.setTaxablevalue(resultSetxh.getString("taxablevalue"));
                            ib2h.setSrate(resultSetxh.getString("sgstrate"));
                            ib2h.setCrate(resultSetxh.getString("cgstrate"));
                            ib2h.setSamount(resultSetxh.getString("sgstamount"));
                            ib2h.setCamount(resultSetxh.getString("cgstamount"));
                            this.invoicebean.add(ib2h);
                        }
                    }
                    catch (Exception preparedStatementxh) {
                        // empty catch block
                    }
                    this.nettparts = (double)Math.round(this.sum * 100.0) / 100.0;
                    this.nparts = String.format("%.2f", this.nettparts);
                    this.ttttparts = (double)Math.round(this.sum1 * 100.0) / 100.0;
                    this.tparts = String.format("%.2f", this.ttttparts);
                    this.tnttparts = (double)Math.round(this.sum2 * 100.0) / 100.0;
                    this.nntparts = String.format("%.2f", this.tnttparts);
                    this.labour1 = (double)Math.round(this.sum3 * 100.0) / 100.0;
                    this.LABAMT = String.format("%.2f", this.labour1);
                    this.labour2 = (double)Math.round(this.sum4 * 100.0) / 100.0;
                    this.LABTAX = String.format("%.2f", this.labour2);
                    this.labour3 = (double)Math.round(this.sum5 * 100.0) / 100.0;
                    this.LABNET = String.format("%.2f", this.labour3);
                    this.total1 = (double)Math.round(this.sumt1 * 100.0) / 100.0;
                    this.netamt = String.format("%.2f", this.total1);
                    this.total2 = (double)Math.round(this.sumt2 * 100.0) / 100.0;
                    this.naettax = String.format("%.2f", this.total2 + this.total2);
                    this.total3 = Math.round(this.sumt3);
                    this.gross = String.format("%.2f", this.total3);
                    BigDecimal tabono = BigDecimal.ZERO;
                    this.ib.setHh1(String.format("%.2f", this.tqty));
                    this.ib.setTparts(this.tparts);
                    this.ib.setNtparts(this.nparts);
                    this.ib.setLAB2(this.LABTAX);
                    this.ib.setLAB1(this.LABAMT);
                    this.ib.setLAB3(this.LABNET);
                    this.ib.setNntparts(this.nntparts);
                    this.ib.setNetamt(this.netamt);
                    this.ib.setTax(this.naettax);
                    this.ib.setCgst(String.format("%.2f", cgst));
                    this.ib.setSgst(String.format("%.2f", sgst));
                    this.ib.setGrossamt(this.gross);
                    double gtotal = 0.0;
                    double freight = 0.0;
                    double transport = 0.0;
                    try {
                        freight = Double.parseDouble(this.ib.getFreight());
                    }
                    catch (Exception e) {
                        freight = 0.0;
                    }
                    try {
                        transport = Double.parseDouble(this.ib.getTransport());
                    }
                    catch (Exception e) {
                        transport = 0.0;
                    }
                    this.ib.setFreight(String.format("%.2f", freight));
                    this.ib.setTransport(String.format("%.2f", transport));
                    gtotal = this.total3 + freight + transport;
                    this.ib.setGgtotal(String.format("%.2f", gtotal));
                    int j13 = 0;
                    while (j13 < this.ib.getT().length) {
                        invoicebean ib2 = new invoicebean();
                        ib2.setVvtaxtype(this.ib.getT()[j13]);
                        ib2.setVvtaxableamt(this.ib.getA()[j13]);
                        ib2.setVvtax(this.ib.getA2()[j13]);
                        this.invoicebean_5.add(ib2);
                        ++j13;
                    }
                    try {
                        String WholeNumber = "";
                        String Decimal = "";
                        String StringOfOne = this.ib.getGgtotal();
                        boolean isDecimal = false;
                        int decimalIndex = StringOfOne.lastIndexOf(".");
                        if (decimalIndex >= 0) {
                            WholeNumber = StringOfOne.substring(0, decimalIndex);
                            Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                            isDecimal = true;
                        } else {
                            WholeNumber = this.ib.getGrossamt();
                        }
                        if (isDecimal) {
                            String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                            this.ib.setAmountinwords(temp.toUpperCase());
                        } else {
                            String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.ib.getGrossamt())) + "  only";
                            this.ib.setAmountinwords(temp.toUpperCase());
                        }
                    }
                    catch (Exception e) {
                        System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
                    }
                    this.answer = this.response.equalsIgnoreCase("") ? "fail" : "print3";
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
        System.out.println(this.ib.getMobile());
        return this.answer;
    }

    public void setSession(Map<String, Object> arg0) {
    }

    public invoicebean getIb() {
        return this.ib;
    }

    public void setIb(invoicebean ib) {
        this.ib = ib;
    }

    public invoicebean getModel() {
        return this.ib;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getAnswer() {
        return this.answer;
    }

    public void setInvoicebean_1(List<invoicebean> invoicebean_1) {
        this.invoicebean_1 = invoicebean_1;
    }

    public List<invoicebean> getInvoicebean_1() {
        return this.invoicebean_1;
    }

    public void setInvoicebean_2(List<invoicebean> invoicebean_2) {
        this.invoicebean_2 = invoicebean_2;
    }

    public List<invoicebean> getInvoicebean_2() {
        return this.invoicebean_2;
    }

    public void setNparts(String nparts) {
        this.nparts = nparts;
    }

    public String getNparts() {
        return this.nparts;
    }

    public void setTparts(String tparts) {
        this.tparts = tparts;
    }

    public String getTparts() {
        return this.tparts;
    }

    public void setNntparts(String nntparts) {
        this.nntparts = nntparts;
    }

    public String getNntparts() {
        return this.nntparts;
    }

    public void setLABAMT(String lABAMT) {
        this.LABAMT = lABAMT;
    }

    public String getLABAMT() {
        return this.LABAMT;
    }

    public void setLABTAX(String lABTAX) {
        this.LABTAX = lABTAX;
    }

    public String getLABTAX() {
        return this.LABTAX;
    }

    public void setLABNET(String lABNET) {
        this.LABNET = lABNET;
    }

    public String getLABNET() {
        return this.LABNET;
    }

    public void setNetamt(String netamt) {
        this.netamt = netamt;
    }

    public String getNetamt() {
        return this.netamt;
    }

    public void setNaettax(String naettax) {
        this.naettax = naettax;
    }

    public String getNaettax() {
        return this.naettax;
    }

    public void setGross(String gross) {
        this.gross = gross;
    }

    public String getGross() {
        return this.gross;
    }

    public void setInvoicebean_5(List<invoicebean> invoicebean_5) {
        this.invoicebean_5 = invoicebean_5;
    }

    public List<invoicebean> getInvoicebean_5() {
        return this.invoicebean_5;
    }

    public void setPartscount(int partscount) {
        this.partscount = partscount;
    }

    public int getPartscount() {
        return this.partscount;
    }

    public void setLabourcount(int labourcount) {
        this.labourcount = labourcount;
    }

    public int getLabourcount() {
        return this.labourcount;
    }

    public String getPono() {
        return this.pono;
    }

    public void setPono(String pono) {
        this.pono = pono;
    }

    public String getPodate() {
        return this.podate;
    }

    public void setPodate(String podate) {
        this.podate = podate;
    }

    public String getTermcond() {
        return this.termcond;
    }

    public void setTermcond(String termcond) {
        this.termcond = termcond;
    }

    public String getVendor() {
        return this.vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public String Add_purchaseorder() throws SQLException, ParseException {
        this.response = new PurchaseDAO().Add_purchaseorder(this.ib);
        return "success";
    }

    public String getDcnox() {
        return this.dcnox;
    }

    public void setDcnox(String dcnox) {
        this.dcnox = dcnox;
    }

    public String getDcdatex() {
        return this.dcdatex;
    }

    public void setDcdatex(String dcdatex) {
        this.dcdatex = dcdatex;
    }

    public String getTransmode() {
        return this.transmode;
    }

    public void setTransmode(String transmode) {
        this.transmode = transmode;
    }

    public String getContactp() {
        return this.contactp;
    }

    public void setContactp(String contactp) {
        this.contactp = contactp;
    }

    public String getContactpno() {
        return this.contactpno;
    }

    public void setContactpno(String contactpno) {
        this.contactpno = contactpno;
    }

    public String getShipparty() {
        return this.shipparty;
    }

    public void setShipparty(String shipparty) {
        this.shipparty = shipparty;
    }

    public String getShipadd() {
        return this.shipadd;
    }

    public void setShipadd(String shipadd) {
        this.shipadd = shipadd;
    }

    public String getShipgstn() {
        return this.shipgstn;
    }

    public void setShipgstn(String shipgstn) {
        this.shipgstn = shipgstn;
    }

    public String getShipstate() {
        return this.shipstate;
    }

    public void setShipstate(String shipstate) {
        this.shipstate = shipstate;
    }

    public String getVehino() {
        return this.vehino;
    }

    public void setVehino(String vehino) {
        this.vehino = vehino;
    }

    public double getTransport() {
        return this.transport;
    }

    public void setTransport(double transport) {
        this.transport = transport;
    }

    public double getFreight() {
        return this.freight;
    }

    public void setFreight(double freight) {
        this.freight = freight;
    }

    public double getGtot() {
        return this.gtot;
    }

    public void setGtot(double gtot) {
        this.gtot = gtot;
    }

    public List<invoicebean> getInvoicebean() {
        return this.invoicebean;
    }

    public void setInvoicebean(List<invoicebean> invoicebean2) {
        this.invoicebean = invoicebean2;
    }

    public Double getTqty() {
        return this.tqty;
    }

    public void setTqty(Double tqty) {
        this.tqty = tqty;
    }

    public String getT11qty() {
        return this.t11qty;
    }

    public void setT11qty(String t11qty) {
        this.t11qty = t11qty;
    }

    public List<invoicebean> getPurchaseReport() {
        return this.purchaseReport;
    }

    public void setPurchaseReport(List<invoicebean> purchaseReport) {
        this.purchaseReport = purchaseReport;
    }
}

