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
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.master.action;

import com.DB.DBConnection;
import com.login.loginModel.userinfo;
import com.master.dao.DeliveryDoneDao;
import com.master.model.DeliveryModel;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.IOException;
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

public class DeliveryDoneAction
extends ActionSupport
implements ServletRequestAware,
SessionAware,
ModelDriven {
    private DeliveryModel deliverymodel = new DeliveryModel();
    private String response;
    private String sparesize;
    private String graph;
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
    private String vname = "";
    private String vid = "";
    private String bill_no = "";
    private String delivery_done_id = "";
    private String transporter_name = "";
    private String transporter_code = "";
    private String date = "";
    private String total_amount = "";
    HttpServletRequest request;
    private List<DeliveryModel> deliveryDetails;
    private List<DeliveryModel> deliveryDetails1 = new ArrayList<DeliveryModel>();

    public String getBill_no() {
        return this.bill_no;
    }

    public void setBill_no(String bill_no) {
        this.bill_no = bill_no;
    }

    public String getDelivery_done_id() {
        return this.delivery_done_id;
    }

    public void setDelivery_done_id(String delivery_done_id) {
        this.delivery_done_id = delivery_done_id;
    }

    public String getTransporter_name() {
        return this.transporter_name;
    }

    public void setTransporter_name(String transporter_name) {
        this.transporter_name = transporter_name;
    }

    public String getTransporter_code() {
        return this.transporter_code;
    }

    public void setTransporter_code(String transporter_code) {
        this.transporter_code = transporter_code;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTotal_amount() {
        return this.total_amount;
    }

    public void setTotal_amount(String total_amount) {
        this.total_amount = total_amount;
    }

    public String getVname() {
        return this.vname;
    }

    public void setVname(String vname) {
        this.vname = vname;
    }

    public String getVid() {
        return this.vid;
    }

    public void setVid(String vid) {
        this.vid = vid;
    }

    public String deliveryDoneForm() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String trip_id = request.getParameter("trip_id");
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");
        String vehicle_no = request.getParameter("vehicle_no");
        String driver_name = request.getParameter("driver_name");
        String updown_id = request.getParameter("updown_id");
        String updown = request.getParameter("updown");
        String customer_name = request.getParameter("customer_name");
        String lr_number = request.getParameter("lr_number");
        String inquiry_id = request.getParameter("inquiry_id");
        this.deliveryDetails = new DeliveryDoneDao().fetchDeliveryDoneDetails(trip_id, source, destination, vehicle_no, driver_name, updown_id, updown, customer_name, lr_number, bean, inquiry_id);
        System.out.println("Size : " + this.deliveryDetails.size());
        if (this.deliveryDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public String deliverydoneinsert() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        boolean sms = false;
        String status = new DeliveryDoneDao().insertDeliveryDoneDetails(this.deliverymodel, bean);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String commissioninsert() throws SQLException {
        HttpServletRequest request = ServletActionContext.getRequest();
        String status = new DeliveryDoneDao().insertCommissionDetails(this.deliverymodel);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String commissioninsert1() throws SQLException {
        HttpServletRequest request = ServletActionContext.getRequest();
        String transporter_name = request.getParameter("transporter_name");
        String status = new DeliveryDoneDao().insertCommissionDetails1(this.deliverymodel, transporter_name);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String fetchShortDetails1() {
        return "success";
    }

    public String fetchShortDetails() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        String customer_name = request.getParameter("customer_name");
        String driver_name = request.getParameter("driver_name");
        System.out.println("from date: " + from_date);
        System.out.println("to date: " + to_date);
        System.out.println("customer_name: " + customer_name);
        System.out.println("driver_name: " + driver_name);
        this.deliveryDetails = new DeliveryDoneDao().fetchShortDetails(from_date, to_date, customer_name, driver_name);
        System.out.println("Size -- -- - " + this.deliveryDetails.size());
        String response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchDeliveryDoneDetails() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.deliveryDetails = new DeliveryDoneDao().fetchDeliveryDoneDetails();
        System.out.println("Size -- -- - " + this.deliveryDetails.size());
        String response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchPIDoneDetails() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.deliveryDetails = new DeliveryDoneDao().fetchPIDoneDetails();
        System.out.println("Size -- -- - " + this.deliveryDetails.size());
        String response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String commisionForm() {
        return "success";
    }

    public String invoiceForm() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String trip_id = request.getParameter("trip_id");
        String customer_name = request.getParameter("customer_name");
        String transporter_name = request.getParameter("transporter_name");
        String updown_id = request.getParameter("updown_id");
        String lr_number = request.getParameter("lr_number");
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");
        String vehicle_no = request.getParameter("vehicle_no");
        String driver_name = request.getParameter("driver_name");
        String total_amount = request.getParameter("total_amount");
        System.out.println("Lr number : " + lr_number);
        this.deliveryDetails = new DeliveryDoneDao().fetchForInvoice(lr_number);
        System.out.println("size : " + this.deliveryDetails.size());
        this.deliverymodel = new DeliveryDoneDao().fetchCustDetails(lr_number);
        if (this.deliveryDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public String invoiceFormwoTax() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String trip_id = request.getParameter("trip_id");
        String customer_name = request.getParameter("customer_name");
        String transporter_name = request.getParameter("transporter_name");
        String updown_id = request.getParameter("updown_id");
        String lr_number = request.getParameter("lr_number");
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");
        String vehicle_no = request.getParameter("vehicle_no");
        String driver_name = request.getParameter("driver_name");
        String total_amount = request.getParameter("total_amount");
        this.deliveryDetails = new DeliveryDoneDao().invoiceFormwoTax(lr_number);
        this.deliverymodel = new DeliveryDoneDao().fetchCustDetails(lr_number);
        if (this.deliveryDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public String invoiceFormIgst() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String trip_id = request.getParameter("trip_id");
        String customer_name = request.getParameter("customer_name");
        String transporter_name = request.getParameter("transporter_name");
        String updown_id = request.getParameter("updown_id");
        String lr_number = request.getParameter("lr_number");
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");
        String vehicle_no = request.getParameter("vehicle_no");
        String driver_name = request.getParameter("driver_name");
        String total_amount = request.getParameter("total_amount");
        System.out.println("Lr number : " + lr_number);
        this.deliveryDetails = new DeliveryDoneDao().fetchForInvoiceIgst(lr_number);
        System.out.println("size : " + this.deliveryDetails.size());
        this.deliverymodel = new DeliveryDoneDao().fetchCustDetailsIgst(lr_number);
        if (this.deliveryDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public String commisionForm1() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String str = request.getParameter("str");
        System.out.println("str  :" + str);
        this.deliveryDetails = new DeliveryDoneDao().fetchForMultiCommision(str);
        System.out.println("Size -- -- - " + this.deliveryDetails.size());
        String response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.deliverymodel;
    }

    public DeliveryModel getDeliverymodel() {
        return this.deliverymodel;
    }

    public void setDeliverymodel(DeliveryModel deliverymodel) {
        this.deliverymodel = deliverymodel;
    }

    public List<DeliveryModel> getDeliveryDetails() {
        return this.deliveryDetails;
    }

    public void setDeliveryDetails(List<DeliveryModel> deliveryDetails) {
        this.deliveryDetails = deliveryDetails;
    }

    public String Add_New_invoice1() throws IOException, SQLException, ParseException {
        System.out.println("1");
        boolean flag = false;
        HttpServletRequest request = ServletActionContext.getRequest();
        String lr_number = request.getParameter("lr_number");
        String answer = "";
        this.response = new DeliveryDoneDao().insertInvoiceInfo(this.deliverymodel, lr_number);
        this.sparesize = String.valueOf(this.deliverymodel.getDescription().length);
        System.out.println("sparesize >>" + this.sparesize);
        if (this.response.equals("Notsuffqty")) {
            answer = "Notsuffqty";
            flag = true;
        } else {
            flag = false;
        }
        if (!flag) {
            boolean labourc = false;
            boolean partsc = false;
            try {
                DBConnection connection = new DBConnection();
                Connection con = connection.getConnection();
                PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master_details where customer_name='" + this.deliverymodel.getCustomer_name() + "'");
                ResultSet resultSetx = preparedStatementx.executeQuery();
                if (resultSetx.next()) {
                    this.deliverymodel.setCustomer_no(resultSetx.getString("customer_no"));
                    this.deliverymodel.setAddress(resultSetx.getString("customer_address"));
                    this.deliverymodel.setState(resultSetx.getString("state"));
                    String mob = "mobile_no";
                    try {
                        if (!resultSetx.getString("mobile_no").equals("") && !resultSetx.getString("mobile_no").equals(null)) {
                            mob = resultSetx.getString("mobile_no");
                        }
                    }
                    catch (Exception e) {
                        mob = "";
                    }
                    this.deliverymodel.setMobile(String.valueOf(resultSetx.getString("mobile_no")) + " " + mob);
                }
                boolean rr = false;
                boolean rr1 = false;
                double cgst = 0.0;
                double sgst = 0.0;
                int j1 = 0;
                while (j1 < this.deliverymodel.getDescription().length) {
                    if (!this.deliverymodel.getDescription()[j1].trim().equals("") && !this.deliverymodel.getDescription()[j1].trim().equals(null)) {
                        System.out.println("101");
                        DeliveryModel deliverymodel22 = new DeliveryModel();
                        deliverymodel22.setDescription1(this.deliverymodel.getDescription()[j1]);
                        deliverymodel22.setWeight1(this.deliverymodel.getWeight()[j1]);
                        deliverymodel22.setAmount1(this.deliverymodel.getAmount()[j1]);
                        deliverymodel22.setRate1(this.deliverymodel.getRate()[j1]);
                        deliverymodel22.setPenalty_amount(this.deliverymodel.getPenalty_amt()[j1]);
                        deliverymodel22.setHsn1(this.deliverymodel.getHsn()[j1]);
                        deliverymodel22.setGstrate1(this.deliverymodel.getGst_rate1()[j1]);
                        deliverymodel22.setGstrate2(this.deliverymodel.getGst_rate2()[j1]);
                        deliverymodel22.setGstamt1(this.deliverymodel.getGst_rate1amt()[j1]);
                        deliverymodel22.setGstamt2(this.deliverymodel.getGst_rate2amt()[j1]);
                        deliverymodel22.setNet_amt1(this.deliverymodel.getNet_amt()[j1]);
                        System.out.println("descrip1 : " + deliverymodel22.getDescription1());
                        this.deliveryDetails1.add(deliverymodel22);
                        answer = this.response;
                    }
                    ++j1;
                }
                answer = this.response;
                answer = this.response;
            }
            catch (Exception e) {
                answer = "fail";
            }
        }
        System.out.println("mb: " + this.deliverymodel.getMobile());
        System.out.println("size : " + this.deliveryDetails1.size());
        return "success";
    }

    public String Add_New_invoice_Igst() throws IOException, SQLException, ParseException {
        System.out.println("1");
        boolean flag = false;
        HttpServletRequest request = ServletActionContext.getRequest();
        String lr_number = request.getParameter("lr_number");
        String answer = "";
        this.response = new DeliveryDoneDao().Add_New_invoice_Igst(this.deliverymodel, lr_number);
        this.sparesize = String.valueOf(this.deliverymodel.getDescription().length);
        System.out.println("sparesize >>" + this.sparesize);
        if (this.response.equals("Notsuffqty")) {
            answer = "Notsuffqty";
            flag = true;
        } else {
            flag = false;
        }
        if (!flag) {
            boolean labourc = false;
            boolean partsc = false;
            try {
                DBConnection connection = new DBConnection();
                Connection con = connection.getConnection();
                PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master_details where customer_name='" + this.deliverymodel.getCustomer_name() + "'");
                ResultSet resultSetx = preparedStatementx.executeQuery();
                if (resultSetx.next()) {
                    this.deliverymodel.setCustomer_no(resultSetx.getString("customer_no"));
                    this.deliverymodel.setAddress(resultSetx.getString("customer_address"));
                    this.deliverymodel.setState(resultSetx.getString("state"));
                    String mob = "mobile_no";
                    try {
                        if (!resultSetx.getString("mobile_no").equals("") && !resultSetx.getString("mobile_no").equals(null)) {
                            mob = resultSetx.getString("mobile_no");
                        }
                    }
                    catch (Exception e) {
                        mob = "";
                    }
                    this.deliverymodel.setMobile(String.valueOf(resultSetx.getString("mobile_no")) + " " + mob);
                }
                boolean rr = false;
                boolean rr1 = false;
                double cgst = 0.0;
                double sgst = 0.0;
                int j1 = 0;
                while (j1 < this.deliverymodel.getDescription().length) {
                    if (!this.deliverymodel.getDescription()[j1].trim().equals("") && !this.deliverymodel.getDescription()[j1].trim().equals(null)) {
                        System.out.println("101");
                        DeliveryModel deliverymodel22 = new DeliveryModel();
                        deliverymodel22.setDescription1(this.deliverymodel.getDescription()[j1]);
                        deliverymodel22.setWeight1(this.deliverymodel.getWeight()[j1]);
                        deliverymodel22.setAmount1(this.deliverymodel.getAmount()[j1]);
                        deliverymodel22.setRate1(this.deliverymodel.getRate()[j1]);
                        deliverymodel22.setPenalty_amount(this.deliverymodel.getPenalty_amt()[j1]);
                        deliverymodel22.setHsn1(this.deliverymodel.getHsn()[j1]);
                        deliverymodel22.setGstrate1(this.deliverymodel.getGst_rate1()[j1]);
                        deliverymodel22.setGstrate2(this.deliverymodel.getGst_rate2()[j1]);
                        deliverymodel22.setGstamt1(this.deliverymodel.getGst_rate1amt()[j1]);
                        deliverymodel22.setGstamt2(this.deliverymodel.getGst_rate2amt()[j1]);
                        deliverymodel22.setNet_amt1(this.deliverymodel.getNet_amt()[j1]);
                        System.out.println("descrip1 : " + deliverymodel22.getDescription1());
                        this.deliveryDetails1.add(deliverymodel22);
                        answer = this.response;
                    }
                    ++j1;
                }
                answer = this.response;
            }
            catch (Exception e) {
                answer = "fail";
            }
        }
        System.out.println("mb: " + this.deliverymodel.getMobile());
        System.out.println("size : " + this.deliveryDetails1.size());
        return "success";
    }

    public String Add_New_invoice2() {
        System.out.println("1");
        boolean flag = false;
        HttpServletRequest request = ServletActionContext.getRequest();
        String answer = "";
        this.response = new DeliveryDoneDao().insertInvoiceInfo2(this.deliverymodel);
        System.out.println("response >>" + this.response);
        if (this.response.equals("Notsuffqty")) {
            answer = "Notsuffqty";
            flag = true;
        } else {
            flag = false;
        }
        if (!flag) {
            boolean labourc = false;
            boolean partsc = false;
            try {
                DBConnection connection = new DBConnection();
                Connection con = connection.getConnection();
                PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master_details where customer_name='" + this.deliverymodel.getCustomer_name() + "'");
                ResultSet resultSetx = preparedStatementx.executeQuery();
                if (resultSetx.next()) {
                    this.deliverymodel.setCustomer_no(resultSetx.getString("customer_no"));
                    this.deliverymodel.setAddress(resultSetx.getString("customer_address"));
                    this.deliverymodel.setState(resultSetx.getString("state"));
                    String mob = "mobile_no";
                    try {
                        if (!resultSetx.getString("mobile_no").equals("") && !resultSetx.getString("mobile_no").equals(null)) {
                            mob = resultSetx.getString("mobile_no");
                        }
                    }
                    catch (Exception e) {
                        mob = "";
                    }
                    this.deliverymodel.setMobile(String.valueOf(resultSetx.getString("mobile_no")) + " " + mob);
                }
                boolean rr = false;
                boolean rr1 = false;
                double cgst = 0.0;
                double sgst = 0.0;
                int j1 = 0;
                while (j1 < this.deliverymodel.getDescription().length) {
                    if (!this.deliverymodel.getDescription()[j1].trim().equals("") && !this.deliverymodel.getDescription()[j1].trim().equals(null)) {
                        System.out.println("101");
                        DeliveryModel deliverymodel22 = new DeliveryModel();
                        deliverymodel22.setDescription1(this.deliverymodel.getDescription()[j1]);
                        deliverymodel22.setWeight1(this.deliverymodel.getWeight()[j1]);
                        deliverymodel22.setAmount1(this.deliverymodel.getAmount()[j1]);
                        deliverymodel22.setRate1(this.deliverymodel.getRate()[j1]);
                        deliverymodel22.setPenalty_amount(this.deliverymodel.getPenalty_amt()[j1]);
                        deliverymodel22.setHsn1(this.deliverymodel.getHsn()[j1]);
                        deliverymodel22.setGstrate1(this.deliverymodel.getGst_rate1()[j1]);
                        deliverymodel22.setGstrate2(this.deliverymodel.getGst_rate2()[j1]);
                        deliverymodel22.setGstamt1(this.deliverymodel.getGst_rate1amt()[j1]);
                        deliverymodel22.setGstamt2(this.deliverymodel.getGst_rate2amt()[j1]);
                        deliverymodel22.setNet_amt1(this.deliverymodel.getNet_amt()[j1]);
                        System.out.println("descrip1 : " + deliverymodel22.getDescription1());
                        this.deliveryDetails1.add(deliverymodel22);
                        answer = this.response;
                    }
                    ++j1;
                }
                answer = this.response;
                answer = "success";
            }
            catch (Exception e) {
                answer = "fail";
            }
        }
        System.out.println(this.deliverymodel.getMobile());
        return answer;
    }

    public String invForm1() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String str = request.getParameter("str");
        System.out.println("str  :" + str);
        String c_name = request.getParameter("customer_name");
        System.out.println("c_name : " + c_name);
        this.deliveryDetails = new DeliveryDoneDao().fetchForMultiInv(str, c_name);
        this.deliverymodel = new DeliveryDoneDao().fetchCustDetails1(str);
        System.out.println("Size -- -- - " + this.deliveryDetails.size());
        String response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String invoice_reports() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.deliveryDetails = new DeliveryDoneDao().fetchInvoiveDetails();
        System.out.println("Size -- -- - " + this.deliveryDetails.size());
        String response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateInvoice() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String invoiceno = request.getParameter("invoiceno");
        String type = request.getParameter("type");
        if (type.equals("sgst")) {
            this.deliveryDetails = new DeliveryDoneDao().fetchForEditInv(invoiceno);
            this.deliverymodel = new DeliveryDoneDao().fetchCustDetails2(invoiceno);
            return "success";
        }
        this.deliveryDetails = new DeliveryDoneDao().fetchForEditInvIgst(invoiceno);
        this.deliverymodel = new DeliveryDoneDao().fetchCustDetails2Igst(invoiceno);
        return "success1";
    }

    public String edit_invoice() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String invoiceno = request.getParameter("invoiceno");
        String response = new DeliveryDoneDao().editInvoice(this.deliverymodel);
        try {
            DBConnection connection = new DBConnection();
            Connection con = connection.getConnection();
            PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master_details where customer_name='" + this.deliverymodel.getCustomer_name() + "'");
            ResultSet resultSetx = preparedStatementx.executeQuery();
            if (resultSetx.next()) {
                this.deliverymodel.setCustomer_no(resultSetx.getString("customer_no"));
                this.deliverymodel.setAddress(resultSetx.getString("customer_address"));
                this.deliverymodel.setState(resultSetx.getString("state"));
                String mob = "mobile_no";
                try {
                    if (!resultSetx.getString("mobile_no").equals("") && !resultSetx.getString("mobile_no").equals(null)) {
                        mob = resultSetx.getString("mobile_no");
                    }
                }
                catch (Exception e) {
                    mob = "";
                }
                this.deliverymodel.setMobile(String.valueOf(resultSetx.getString("mobile_no")) + " " + mob);
            }
            boolean rr = false;
            boolean rr1 = false;
            double cgst = 0.0;
            double sgst = 0.0;
            int j1 = 0;
            while (j1 < this.deliverymodel.getDescription().length) {
                if (!this.deliverymodel.getDescription()[j1].trim().equals("") && !this.deliverymodel.getDescription()[j1].trim().equals(null)) {
                    System.out.println("101");
                    DeliveryModel deliverymodel22 = new DeliveryModel();
                    deliverymodel22.setDescription1(this.deliverymodel.getDescription()[j1]);
                    deliverymodel22.setWeight1(this.deliverymodel.getWeight()[j1]);
                    deliverymodel22.setAmount1(this.deliverymodel.getAmount()[j1]);
                    deliverymodel22.setRate1(this.deliverymodel.getRate()[j1]);
                    deliverymodel22.setPenalty_amount(this.deliverymodel.getPenalty_amt()[j1]);
                    deliverymodel22.setHsn1(this.deliverymodel.getHsn()[j1]);
                    deliverymodel22.setGstrate1(this.deliverymodel.getGst_rate1()[j1]);
                    deliverymodel22.setGstrate2(this.deliverymodel.getGst_rate2()[j1]);
                    deliverymodel22.setGstamt1(this.deliverymodel.getGst_rate1amt()[j1]);
                    deliverymodel22.setGstamt2(this.deliverymodel.getGst_rate2amt()[j1]);
                    deliverymodel22.setNet_amt1(this.deliverymodel.getNet_amt()[j1]);
                    System.out.println("descrip1 : " + deliverymodel22.getDescription1());
                    this.deliveryDetails1.add(deliverymodel22);
                }
                ++j1;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return response;
    }

    public String transporter_comm_reports() {
        return "success";
    }

    public String profit_Reports() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String drv_code = "";
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        String trip_id = request.getParameter("trip_id");
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");
        String driver_name = request.getParameter("driver_name");
        if (!driver_name.equals("")) {
            String[] drv = driver_name.split("-");
            drv_code = drv[1];
        }
        this.deliveryDetails = new DeliveryDoneDao().fetchProfitDetails(from_date, to_date, trip_id, source, destination, drv_code);
        this.response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return this.response;
    }

    public String profit_Reports1() {
        return "success";
    }

    public String updown_profit_Reports1() {
        return "success";
    }

    public String updown_profit_Reports() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String drv_code = "";
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        String trip_id = request.getParameter("trip_id");
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");
        String driver_name = request.getParameter("driver_name");
        String updown_id = request.getParameter("updown_id");
        if (!driver_name.equals("")) {
            String[] drv = driver_name.split("-");
            drv_code = drv[1];
        }
        this.deliveryDetails = new DeliveryDoneDao().fetchUpDownProfitDetails(from_date, to_date, trip_id, updown_id, source, destination, drv_code);
        this.response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return this.response;
    }

    public String lr_profit_Reports1() {
        return "success";
    }

    public String lr_profit_Reports() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String drv_code = "";
        String cust_code = "";
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        String trip_id = request.getParameter("trip_id");
        String source = request.getParameter("source");
        String destination = request.getParameter("destination");
        String driver_name = request.getParameter("driver_name");
        String updown_id = request.getParameter("updown_id");
        String lr_number = request.getParameter("lr_number");
        String customer_name = request.getParameter("customer_name");
        if (!driver_name.equals("")) {
            String[] drv = driver_name.split("-");
            drv_code = drv[1];
        }
        if (!customer_name.equals("")) {
            String[] cust = customer_name.split("-");
            cust_code = cust[1];
        }
        this.deliveryDetails = new DeliveryDoneDao().fetchLRProfitDetails(from_date, to_date, trip_id, updown_id, source, destination, drv_code, cust_code, lr_number);
        this.response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return this.response;
    }

    public String transporter_comm_reports1() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String transporter_name = request.getParameter("transporter_name");
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        String trip_id = request.getParameter("trip_id");
        this.deliveryDetails = new DeliveryDoneDao().fetchCommDetails(transporter_name, from_date, to_date, trip_id);
        this.response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return this.response;
    }

    public String transporterBussReduce() {
        this.deliveryDetails = new DeliveryDoneDao().getTransportBussReduce();
        if (this.deliveryDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public String vehicleProfit() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String vehicle_no = request.getParameter("vehicle_no");
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        this.deliveryDetails = new DeliveryDoneDao().fetchVehicleProfitDetails(vehicle_no, from_date, to_date);
        this.response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return this.response;
    }

    public String vehicleProfit1() {
        return "success";
    }

    public String saleReport() {
        return "success";
    }

    public String saleReport1() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        this.deliveryDetails = new DeliveryDoneDao().fetchSaleDetails(from_date, to_date);
        if (this.deliveryDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public String vehicleCompareGraph() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph = new DeliveryDoneDao().getvehicleGraph();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String monthlyBusinessGraph() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph1 = new DeliveryDoneDao().getBusinessGraph();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String resourceEnquiryGraph() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph3 = new DeliveryDoneDao().getResourceEnquiryGraph();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String resourceEnquiryGraph1() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph4 = new DeliveryDoneDao().getResourceEnquiryGraph1();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String businessGraph() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph5 = new DeliveryDoneDao().businessGraph();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String eximyGraph() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph6 = new DeliveryDoneDao().eximyGraph();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String eximyGraph1() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph7 = new DeliveryDoneDao().eximyGraph1();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String eximyGraph12() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph7 = new DeliveryDoneDao().eximyGraph12();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String eximyGraph123() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph8 = new DeliveryDoneDao().eximyGraph123();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String orderlostGraph() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph2 = new DeliveryDoneDao().getOrderLostGraph();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String monthlyShortWeightGraph() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph2 = new DeliveryDoneDao().getShortWeightGraph();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String monthlyTripsGraph() {
        Map session = ActionContext.getContext().getSession();
        try {
            this.graph3 = new DeliveryDoneDao().getTripsGraph();
        }
        catch (Exception e1) {
            e1.printStackTrace();
        }
        return "success";
    }

    public String printInvoice() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String invoice_no = request.getParameter("invoiceno");
        String type = request.getParameter("type");
        if (type.equals("sgst")) {
            this.deliveryDetails1 = new DeliveryDoneDao().getInvoiceDetails(invoice_no);
            this.deliverymodel = new DeliveryDoneDao().getInvoiceDetails1(invoice_no);
            return "success";
        }
        this.deliveryDetails1 = new DeliveryDoneDao().getInvoiceDetailsIgst(invoice_no);
        this.deliverymodel = new DeliveryDoneDao().getInvoiceDetails1Igst(invoice_no);
        return "success1";
    }

    public String fetchTransporterlrDoneDetails() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String vnamea = request.getParameter("transporter_name");
        try {
            String[] ssklp = vnamea.split("-");
            this.vname = ssklp[0];
            this.vid = ssklp[1];
            System.out.println("dfgdfgdfggggggg----------" + vnamea);
            request.setAttribute("vname", (Object)this.vname);
            request.setAttribute("vid", (Object)this.vid);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        this.deliveryDetails = new DeliveryDoneDao().fetchTransporterDoneDetails(vnamea);
        System.out.println("Size -- -- - " + this.deliveryDetails.size());
        String response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String submitvendormbill() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String responce = new DeliveryDoneDao().insertvendorBill(this.deliverymodel, bean);
        String response = responce.equals("success") ? "success" : "fail";
        return response;
    }

    public String vendor_bill_reports() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.deliveryDetails = new DeliveryDoneDao().vendorbillreport();
        System.out.println("Size -- -- - " + this.deliveryDetails.size());
        String response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String vendor_bill_form() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String sskl = request.getParameter("delivery_done_id");
        this.deliveryDetails = new DeliveryDoneDao().vendorbilldetails(sskl);
        System.out.println("Size -- -- - " + this.deliveryDetails.size());
        String response = this.deliveryDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String submitvendormpayment() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String responce = new DeliveryDoneDao().insertvendorpayment(this.deliverymodel, bean);
        String response = responce.equals("success") ? "success" : "fail";
        return response;
    }

    public String getSparesize() {
        return this.sparesize;
    }

    public void setSparesize(String sparesize) {
        this.sparesize = sparesize;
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

    public String getGraph() {
        return this.graph;
    }

    public void setGraph(String graph) {
        this.graph = graph;
    }

    public String getResponse() {
        return this.response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public List<DeliveryModel> getDeliveryDetails1() {
        return this.deliveryDetails1;
    }

    public void setDeliveryDetails1(List<DeliveryModel> deliveryDetails1) {
        this.deliveryDetails1 = deliveryDetails1;
    }

    public HttpServletRequest getRequest() {
        return this.request;
    }

    public void setRequest(HttpServletRequest request) {
        this.request = request;
    }

    public void setSession(Map<String, Object> arg0) {
    }

    public void setServletRequest(HttpServletRequest arg0) {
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
}

