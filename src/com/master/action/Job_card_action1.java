/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.interceptor.ServletRequestAware
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.master.action;

import com.master.dao.job_card_dao1;
import com.master.model.Job_card_bean;
import com.master.model.LoginBean;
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

public class Job_card_action1
extends ActionSupport
implements ServletRequestAware,
SessionAware,
ModelDriven<Job_card_bean> {
    private static final long serialVersionUID = 2725869288211208449L;
    private List<Job_card_bean> Job_card_bean = new ArrayList<Job_card_bean>();
    HttpServletRequest request;
    private Job_card_bean jb = new Job_card_bean();
    private LoginBean bean = new LoginBean();
    private String response = "";
    private String Job_Card_no = "";
    private String Vehicle_no = "";
    private String Date = "";
    private String Customer_name = "";

    public void setServletRequest(HttpServletRequest request) {
        this.request = request;
    }

    public String canceljobcard() throws IOException, SQLException {
        this.Job_Card_no = this.request.getParameter("Job_Card_no");
        this.response = new job_card_dao1().canceljobcard(this.Job_Card_no);
        return "success";
    }

    public String Add_New_Customer() throws IOException, SQLException {
        System.out.println(">>>" + this.jb.getCustomer_name1());
        String vehicleno1 = this.request.getParameter("vehicleno1");
        String modelno1 = this.request.getParameter("modelno1");
        String Customer_name1 = this.request.getParameter("Customer_name1");
        String chasisno = this.request.getParameter("chasisno");
        String engineno = this.request.getParameter("engineno");
        String mobile = this.request.getParameter("mobile");
        String address = this.request.getParameter("address");
        String Phone = this.request.getParameter("Phone");
        String vatno = this.request.getParameter("vatno");
        String cust_subname = this.request.getParameter("cust_subname");
        this.response = new job_card_dao1().insertCustomerInfo(vehicleno1, modelno1, Customer_name1, chasisno, engineno, mobile, address, Phone, vatno, cust_subname);
        System.out.println("<<<<" + this.response);
        if (this.response.equalsIgnoreCase("already")) {
            return "already";
        }
        if (this.response.equalsIgnoreCase("success")) {
            return "success";
        }
        return "fail";
    }

    public String openbill() throws IOException, SQLException {
        System.out.println(">>>" + this.jb.getCustomer_name1());
        return "success";
    }

    public String Recordlist() throws IOException, SQLException {
        this.Job_card_bean = new job_card_dao1().fetchjobcardInfo();
        return "success";
    }

    public String execute() throws IOException, SQLException {
        System.out.println("huthgrhtori");
        String Vehicle_no1 = this.request.getParameter("Vehicle_no1");
        String modelno1 = this.request.getParameter("modelnonn");
        String drunning = this.request.getParameter("drunning");
        String Customer_name1 = this.request.getParameter("Customer_name1");
        String KM1 = this.request.getParameter("KM1");
        String Fuel = this.request.getParameter("Fuel");
        String Date1 = this.request.getParameter("Date1");
        String Body_damg = this.request.getParameter("Body_damg");
        String Supervisor = this.request.getParameter("Supervisor");
        String Mechanic = this.request.getParameter("Mechanic");
        String multipleValues = this.request.getParameter("multipleValues");
        String Batteryno = this.request.getParameter("Batteryno");
        this.jb.setVehicle_no(Vehicle_no1);
        this.jb.setModel_jobcard(modelno1);
        this.jb.setCustomer_name(Customer_name1);
        this.jb.setKM(KM1);
        this.jb.setFuel(Fuel);
        this.jb.setDate(Date1);
        this.jb.setBody_damg(Body_damg);
        this.jb.setSupervisor(Supervisor);
        this.jb.setMechanic(Mechanic);
        this.jb.setBatteryno(Batteryno);
        this.jb.setDrunning(drunning);
        this.jb = new job_card_dao1().insertjob_card(this.jb, this.bean, multipleValues);
        this.request.setAttribute("jobcardno", (Object)this.jb.getJob_Card_no());
        this.request.setAttribute("mobile", (Object)this.jb.getMobile());
        if (this.jb.getResponse().equalsIgnoreCase("")) {
            return "fail";
        }
        return "success";
    }

    public void setSession(Map<String, Object> arg0) {
    }

    public List<Job_card_bean> getJob_card_bean() {
        return this.Job_card_bean;
    }

    public void setJob_card_bean(List<Job_card_bean> job_card_bean) {
        this.Job_card_bean = job_card_bean;
    }

    public Job_card_bean getJb() {
        return this.jb;
    }

    public void setJb(Job_card_bean jb) {
        this.jb = jb;
    }

    public LoginBean getBean() {
        return this.bean;
    }

    public void setBean(LoginBean bean) {
        this.bean = bean;
    }

    public String getResponse() {
        return this.response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public Job_card_bean getModel() {
        return this.jb;
    }

    public String getJob_Card_no() {
        return this.Job_Card_no;
    }

    public void setJob_Card_no(String job_Card_no) {
        this.Job_Card_no = job_Card_no;
    }

    public String getVehicle_no() {
        return this.Vehicle_no;
    }

    public void setVehicle_no(String vehicle_no) {
        this.Vehicle_no = vehicle_no;
    }

    public String getDate() {
        return this.Date;
    }

    public void setDate(String date) {
        this.Date = date;
    }

    public String getCustomer_name() {
        return this.Customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.Customer_name = customer_name;
    }
}

