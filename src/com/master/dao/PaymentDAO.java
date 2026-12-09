/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.PaymentModel;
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

public class PaymentDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insert_payment_details(PaymentModel payment) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("INSERT INTO payment(payment_status,customer_name) VALUES (?,?)");
            pst.setString(1, payment.getPayment_status());
            pst.setString(2, payment.getCustomer_name());
            i = pst.executeUpdate();
            if (i > 0) {
                int lead_id;
                PreparedStatement pst2;
                System.out.println("inserted Succesfully");
                PreparedStatement pst1 = this.conn.prepareStatement("SELECT MAX(lead_id) FROM lead_deatils WHERE lead_deatils.customer_name='" + payment.getCustomer_name() + "'");
                ResultSet rs = pst1.executeQuery();
                if (rs.next() && (i = (pst2 = this.conn.prepareStatement("UPDATE `status_master` SET `payment`='YES' WHERE status_master.lead_id=" + (lead_id = Integer.parseInt(rs.getString(1))))).executeUpdate()) > 0) {
                    System.out.println("Updated SuccessFully...!!!");
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public String getnvnumbereway(PaymentModel payment) throws SQLException {
        HttpServletRequest request = ServletActionContext.getRequest();
        DBConnection connection = new DBConnection();
        Connection conn = connection.getConnection();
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
        String pref = "US";
        Object pst9 = null;
        Object pst99 = null;
        PreparedStatement preparedStatement11 = conn.prepareStatement("select  max(SUBSTRING(invoice_no,-4)) as myval1 from purchase  where LENGTH(invoice_no)>5 and invoice_no  like  ?");
        preparedStatement11.setString(1, "%" + Fyear + "%");
        String mystr1 = "";
        int myval1 = 0;
        boolean w = false;
        String stringValue1 = "1";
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
        stringValue1 = mystr1.equals("") ? "US/" + Fyear + "/0000" + stringValue1 : (String.valueOf(myval1).length() == 1 ? "US/" + Fyear + "/0000" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 2 ? "US/" + Fyear + "/000" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 3 ? "US/" + Fyear + "/00" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 4 ? "US/" + Fyear + "/0" + String.valueOf(myval1) : "US/" + Fyear + "/" + String.valueOf(myval1)))));
        System.out.println("us:" + stringValue1);
        return stringValue1;
    }

    public List<PaymentModel> fetchPIPaymentReports(PaymentModel payment) {
        ArrayList<PaymentModel> list = new ArrayList<PaymentModel>();
        DBConnection connection = new DBConnection();
        Connection conn = connection.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement("SELECT customerpayment.Invoiceno,customerpayment.customername,customerpayment.paidamount,customerpayment.date,customerpayment.lead_no FROM customerpayment WHERE status=1");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                PaymentModel paymentmodel = new PaymentModel();
                paymentmodel.setInvoice_no(rs.getString(1));
                paymentmodel.setCustomer_name(rs.getString(2));
                paymentmodel.setPaidAmount(rs.getString(3));
                paymentmodel.setReqDate(rs.getString(4));
                paymentmodel.setLead_no(rs.getString(5));
                list.add(paymentmodel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

