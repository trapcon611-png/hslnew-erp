/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.ContractModel;
import com.master.model.LeadFormModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class ContractDAO {
    public int insert_customer_details(ContractModel customer, String lead_no) {
        System.out.println("Address:" + customer.getAddress());
        int status = 0;
        try {
            DBConnection conn = new DBConnection();
            Connection connection = conn.getConnection();
            int quotation_id = 0;
            PreparedStatement pst1 = connection.prepareStatement("SELECT MAX(quotation_id) FROM customer_master");
            ResultSet rs1 = pst1.executeQuery();
            if (rs1.next()) {
                int id = rs1.getInt(1);
                quotation_id = id + 1;
                System.out.println("quottaion_id:" + quotation_id);
            }
            PreparedStatement pst = connection.prepareStatement("INSERT INTO `customer_master`(`lead_no`,`quotation_id`,`quotation_name`, `ref_no`, `date`, `to`, `name1`, `name2`, `state`, `city`, `address`, `contact`, `email`, `subject`, `pincode`, `pro_co_ordi_name`, `pro_co_ordi_contact_no`,`status`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,1)");
            pst.setString(1, lead_no);
            pst.setInt(2, quotation_id);
            pst.setString(3, customer.getName_of_quotation());
            pst.setString(4, customer.getRef_no());
            pst.setString(5, customer.getRequiredDate());
            pst.setString(6, customer.getTo());
            pst.setString(7, customer.getName1());
            pst.setString(8, customer.getName2());
            pst.setString(9, customer.getState());
            pst.setString(10, customer.getCity());
            pst.setString(11, customer.getAddress());
            pst.setString(12, customer.getContact());
            pst.setString(13, customer.getEmail());
            pst.setString(14, customer.getSubject());
            pst.setString(15, customer.getPincode());
            pst.setString(16, customer.getProCoOrdiName());
            pst.setString(17, customer.getProCoOrdiContactNo());
            status = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return status;
    }

    public List<ContractModel> fetchContractDetails(ContractModel customer) {
        ArrayList<ContractModel> list = new ArrayList<ContractModel>();
        try {
            DBConnection conn = new DBConnection();
            Connection connection = conn.getConnection();
            PreparedStatement pst = connection.prepareStatement("SELECT customer_master.ref_no,customer_master.contact,customer_master.email,customer_master.subject,customer_master.cust_id FROM customer_master ");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                ContractModel contractor = new ContractModel();
                contractor.setRef_no(rs.getString(1));
                contractor.setContact(rs.getString(2));
                contractor.setEmail(rs.getString(3));
                contractor.setSubject(rs.getString(4));
                contractor.setCust_id(rs.getString(5));
                list.add(contractor);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int deleteContractor(ContractModel contractor, String contractor1) {
        int delete_status = 0;
        try {
            DBConnection conn = new DBConnection();
            Connection connection = conn.getConnection();
            PreparedStatement pst = connection.prepareStatement("DELETE FROM `customer_master` WHERE customer_master.cust_id=?");
            pst.setString(1, contractor1);
            delete_status = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return delete_status;
    }

    public List<ContractModel> update_contractor_Details(ContractModel contractor, String lead_no) {
        ArrayList<ContractModel> list = new ArrayList<ContractModel>();
        try {
            DBConnection conn = new DBConnection();
            Connection connection = conn.getConnection();
            PreparedStatement pst = connection.prepareStatement("SELECT `lead_no`, `ref_no`, `date`, `to`, `name1`, `name2`, `state`, `city`, `address`, `contact`, `email`, `subject`, `pincode`, `pro_co_ordi_name`, `pro_co_ordi_contact_no` FROM `customer_master` WHERE lead_no=?");
            pst.setString(1, lead_no);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                ContractModel contractor1 = new ContractModel();
                contractor1.setLead_no(rs.getString(1));
                contractor1.setRef_no(rs.getString(2));
                contractor1.setRequiredDate(rs.getString(3));
                contractor1.setTo(rs.getString(4));
                contractor1.setName1(rs.getString(5));
                contractor1.setName2(rs.getString(6));
                contractor1.setState(rs.getString(7));
                contractor1.setCity(rs.getString(8));
                contractor1.setAddress(rs.getString(9));
                contractor1.setContact(rs.getString(10));
                contractor1.setEmail(rs.getString(11));
                contractor1.setSubject(rs.getString(12));
                contractor1.setPincode(rs.getString(13));
                contractor1.setProCoOrdiName(rs.getString(14));
                contractor1.setProCoOrdiContactNo(rs.getString(15));
                list.add(contractor1);
                HttpServletRequest request = ServletActionContext.getRequest();
                request.setAttribute("lead_no", (Object)rs.getString(1));
                request.setAttribute("ref_no", (Object)rs.getString(2));
                request.setAttribute("requiredDate", (Object)rs.getString(3));
                request.setAttribute("to", (Object)rs.getString(4));
                request.setAttribute("name1", (Object)rs.getString(5));
                request.setAttribute("name2", (Object)rs.getString(6));
                request.setAttribute("state", (Object)rs.getString(7));
                request.setAttribute("city", (Object)rs.getString(8));
                request.setAttribute("address", (Object)rs.getString(9));
                request.setAttribute("contact", (Object)rs.getString(10));
                request.setAttribute("email", (Object)rs.getString(11));
                request.setAttribute("subject", (Object)rs.getString(12));
                request.setAttribute("pincode", (Object)rs.getString(13));
                request.setAttribute("proCoOrdiName", (Object)rs.getString(14));
                request.setAttribute("proCoOrdiContactNo", (Object)rs.getString(15));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int update_contractor(ContractModel contractor, String update_id, String ref_no, String req_date, String to, String name1, String name2, String address, String state, String city, String contact, String email, String subject, String pincode, String proConame, String prococontact) {
        int status = 0;
        try {
            DBConnection conn = new DBConnection();
            Connection connection = conn.getConnection();
            PreparedStatement pst = connection.prepareStatement("UPDATE `customer_master` SET `ref_no`=?,`date`=?,`to`=?,`name1`=?,`name2`=?,`state`=?,`city`=?,`address`=?,`contact`=?,`email`=?,`subject`=?,`pincode`=?,`pro_co_ordi_name`=?,`pro_co_ordi_contact_no`=? WHERE quotation_id=?");
            pst.setString(1, ref_no);
            pst.setString(2, req_date);
            pst.setString(3, to);
            pst.setString(4, name1);
            pst.setString(5, name2);
            pst.setString(6, state);
            pst.setString(7, city);
            pst.setString(8, address);
            pst.setString(9, contact);
            pst.setString(10, email);
            pst.setString(11, subject);
            pst.setString(12, pincode);
            pst.setString(13, proConame);
            pst.setString(14, prococontact);
            pst.setString(15, update_id);
            status = pst.executeUpdate();
            System.out.println("update_customer_id:" + pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return status;
    }

    public List<ContractModel> getContractor_details(ContractModel contractor, String contractor_id) {
        ArrayList<ContractModel> list = new ArrayList<ContractModel>();
        try {
            DBConnection conn = new DBConnection();
            Connection connection = conn.getConnection();
            PreparedStatement pst = connection.prepareStatement("SELECT `ref_no`, `date`, `to`, `name1`, `name2`, `state`, `city`, `address`, `contact`, `email`, `subject`, `pincode`, `pro_co_ordi_name`, `pro_co_ordi_contact_no` FROM `customer_master` WHERE cust_id=?");
            pst.setString(1, contractor_id);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                ContractModel contractor1 = new ContractModel();
                contractor1.setRef_no(rs.getString(1));
                contractor1.setRequiredDate(rs.getString(2));
                contractor1.setTo(rs.getString(3));
                contractor1.setName1(rs.getString(4));
                contractor1.setName2(rs.getString(5));
                contractor1.setState(rs.getString(6));
                contractor1.setCity(rs.getString(7));
                contractor1.setAddress(rs.getString(8));
                contractor1.setContact(rs.getString(9));
                contractor1.setEmail(rs.getString(10));
                contractor1.setSubject(rs.getString(11));
                contractor1.setPincode(rs.getString(12));
                contractor1.setProCoOrdiName(rs.getString(13));
                contractor1.setProCoOrdiContactNo(rs.getString(14));
                list.add(contractor1);
                HttpServletRequest request = ServletActionContext.getRequest();
                request.setAttribute("ref_no", (Object)rs.getString(1));
                request.setAttribute("requiredDate", (Object)rs.getString(2));
                request.setAttribute("to", (Object)rs.getString(3));
                request.setAttribute("name1", (Object)rs.getString(4));
                request.setAttribute("name2", (Object)rs.getString(5));
                request.setAttribute("state", (Object)rs.getString(6));
                request.setAttribute("city", (Object)rs.getString(7));
                request.setAttribute("address", (Object)rs.getString(8));
                request.setAttribute("contact", (Object)rs.getString(9));
                request.setAttribute("email", (Object)rs.getString(10));
                request.setAttribute("subject", (Object)rs.getString(11));
                request.setAttribute("pincode", (Object)rs.getString(12));
                request.setAttribute("proCoOrdiName", (Object)rs.getString(13));
                request.setAttribute("proCoOrdiContactNo", (Object)rs.getString(14));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<LeadFormModel> fetchCustomerDetailsToContractor(LeadFormModel leadForm, String lead_no, String ref_no) {
        DBConnection conn = new DBConnection();
        Connection connection = conn.getConnection();
        ArrayList<LeadFormModel> list = new ArrayList<LeadFormModel>();
        try {
            PreparedStatement pst = connection.prepareStatement("SELECT `customer_name`, `contact_no`,`lead_no` FROM `meeting_details` WHERE `lead_no`='" + lead_no + "'");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                LeadFormModel lead = new LeadFormModel();
                lead.setCustomer_name(rs.getString(1));
                lead.setContact_no(rs.getString(2));
                lead.setLead_serial_no(rs.getString(3));
                lead.setRef_no(ref_no);
                list.add(lead);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public String fetchRefNo(String quotation_name) {
        DBConnection conn = new DBConnection();
        Connection connection = conn.getConnection();
        String stringValue1 = null;
        int result = -1;
        Date date = new Date();
        if (date != null) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            result = cal.get(2) + 1;
        }
        int result1 = -1;
        if (date != null) {
            Calendar cal = Calendar.getInstance();
            cal.setTime(date);
            result1 = cal.get(1);
        }
        String year = "";
        String yy = "";
        String yy1 = "";
        yy = "" + result1;
        yy1 = yy.substring(2, 4);
        int pp = 0;
        pp = Integer.parseInt(yy1);
        year = result <= 3 ? "" + (result1 - 1) : "" + result1;
        String Fyear = "";
        Fyear = result <= 3 ? String.valueOf(result1 - 1) + "-" + pp : String.valueOf(result1) + "-" + (pp + 1);
        String FMONTH = "" + result;
        String pref = "US/QTN";
        Object pst9 = null;
        Object pst99 = null;
        try {
            PreparedStatement preparedStatement11 = connection.prepareStatement("select  max(SUBSTRING(ref_no,-4)) as myval1 from  customer_master  where LENGTH(ref_no)>5 and ref_no  like  ?");
            preparedStatement11.setString(1, "%" + Fyear + "%");
            String mystr1 = "";
            int myval1 = 0;
            boolean w = false;
            stringValue1 = "1";
            ResultSet resultSet11 = preparedStatement11.executeQuery();
            if (resultSet11.next()) {
                try {
                    mystr1 = resultSet11.getString("myval1");
                    myval1 = Integer.parseInt(mystr1);
                    ++myval1;
                }
                catch (Exception e) {
                    myval1 = 1;
                    mystr1 = "";
                }
            }
            stringValue1 = mystr1.equals("") ? "US/QTN/" + Fyear + "/0000" + stringValue1 : (String.valueOf(myval1).length() == 1 ? "US/QTN/" + Fyear + "/0000" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 2 ? "US/QTN/" + Fyear + "/000" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 3 ? "US/QTN/" + Fyear + "/00" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 4 ? "US/QTN/" + Fyear + "/0" + String.valueOf(myval1) : "US/QTN/" + Fyear + "/" + String.valueOf(myval1)))));
        }
        catch (SQLException e1) {
            e1.printStackTrace();
        }
        String[] response = stringValue1.split("/");
        String refernce_no = String.valueOf(response[0]) + "/" + response[1] + "/" + quotation_name + "/" + response[3];
        System.out.println("refernce_no:" + refernce_no);
        return refernce_no;
    }
}

