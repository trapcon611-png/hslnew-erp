/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.Payment1Model;
import com.master.util.CoreData;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Payment1_Dao {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public Payment1Model FetchspareMaterial12(String transporter_code) {
        Payment1Model bean1 = new Payment1Model();
        int sparesize = 0;
        ArrayList<String> trip_id2 = new ArrayList<String>();
        ArrayList<String> updown_id2 = new ArrayList<String>();
        ArrayList<String> lr_number2 = new ArrayList<String>();
        ArrayList<String> commision2 = new ArrayList<String>();
        ArrayList<String> remaining_amount2 = new ArrayList<String>();
        ArrayList<String> date2 = new ArrayList<String>();
        try {
            boolean sno = true;
            PreparedStatement psttn = this.conn.prepareStatement("select transporter_name from transporter_master where transporter_no = '" + transporter_code + "'");
            ResultSet rs = psttn.executeQuery();
            System.out.println("pstn: " + psttn);
            String transporter_name = "";
            while (rs.next()) {
                transporter_name = rs.getString(1);
            }
            PreparedStatement pst1 = this.conn.prepareStatement("select * from commission  where transporter_code='" + transporter_code + "' and remaining_amount > 0 ");
            System.out.println("SQL:" + pst1);
            ResultSet rs1 = pst1.executeQuery();
            while (rs1.next()) {
                trip_id2.add(rs1.getString("trip_id"));
                updown_id2.add(rs1.getString("updown_id"));
                lr_number2.add(rs1.getString("LR_no"));
                date2.add(rs1.getString("date"));
                commision2.add(rs1.getString("commission_amount"));
                remaining_amount2.add(rs1.getString("remaining_amount"));
                ++sparesize;
            }
            bean1.setSpare_size(sparesize);
            bean1.setTrip_id2(trip_id2);
            bean1.setUpdown_id2(updown_id2);
            bean1.setLr_number2(lr_number2);
            bean1.setCommision2(commision2);
            bean1.setRemaining_amount2(remaining_amount2);
            bean1.setDate2(date2);
            return bean1;
        }
        catch (Exception e) {
            e.printStackTrace();
            return bean1;
        }
    }

    public String inserttransporterpaymentv(Payment1Model dpb) {
        String response = "";
        String stringValue = "";
        try {
            PreparedStatement preparedStatement3 = this.conn.prepareStatement("select  max(SUBSTRING(Documentsno,-4)) as myval1 from transportercreditdebit");
            String mystr2 = "";
            int myval2 = 0;
            ResultSet resultSet2 = preparedStatement3.executeQuery();
            if (resultSet2.next()) {
                try {
                    mystr2 = resultSet2.getString("myval1");
                    myval2 = Integer.parseInt(mystr2);
                    ++myval2;
                }
                catch (Exception e) {
                    myval2 = 1;
                    mystr2 = "";
                }
            }
            stringValue = String.valueOf(myval2);
            String ap = "TP";
            stringValue = stringValue.length() == 1 ? "HSL/RTP/" + ap + "/000" + stringValue : (stringValue.length() == 2 ? "HSL/RTP/" + ap + "/00" + stringValue : (stringValue.length() == 3 ? "HSL/RTP/" + ap + "/0" + stringValue : "HSL/RTP/" + ap + "/" + stringValue));
            dpb.setVoucher_no(stringValue);
            String dealercode = "";
            Timestamp date = new Timestamp(new Date().getTime());
            boolean q = false;
            String s = "";
            String name = "";
            String name_id = "";
            try {
                s = dpb.getTransporter_name();
                String[] parts = s.split("-");
                dealercode = parts[1];
                name = parts[0];
                name_id = parts[1];
            }
            catch (Exception e) {
                s = "";
            }
            try {
                if (dpb.getPaymod().equals("1")) {
                    dpb.setTotal_amount(dpb.getNet_amount());
                }
            }
            catch (Exception e) {
                // empty catch block
            }
            PreparedStatement pstcx9 = this.conn.prepareStatement("insert into transporterpayment(Invoiceno,transporter_name,transporter_address,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,particular,bankname,receiptno,verifyby,transporter_id) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            pstcx9.setString(1, stringValue);
            pstcx9.setString(2, name);
            pstcx9.setString(3, "");
            String paybycash = dpb.getTotal_amount();
            System.out.println(dpb.getTotal_amount());
            pstcx9.setString(4, paybycash);
            pstcx9.setString(5, dpb.getPaymod());
            try {
                pstcx9.setString(6, CoreData.getDateFormatAsDb(dpb.getCheque_date()));
            }
            catch (Exception e) {
                pstcx9.setString(6, null);
            }
            try {
                pstcx9.setString(7, dpb.getCheque_no());
            }
            catch (Exception e) {
                pstcx9.setString(7, null);
            }
            try {
                pstcx9.setString(8, dpb.getTranscation_id());
            }
            catch (Exception e) {
                pstcx9.setString(8, "");
            }
            pstcx9.setString(9, "");
            if (dpb.getPaymod().equals("1")) {
                pstcx9.setString(10, paybycash);
            } else {
                pstcx9.setString(10, "");
            }
            if (dpb.getPaymod().equals("3")) {
                pstcx9.setString(11, paybycash);
            } else {
                pstcx9.setString(11, "");
            }
            if (dpb.getPaymod().equals("4")) {
                pstcx9.setString(12, paybycash);
            } else {
                pstcx9.setString(12, "");
            }
            pstcx9.setString(13, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            pstcx9.setString(14, dpb.getRemark());
            try {
                pstcx9.setString(15, dpb.getBankname());
            }
            catch (Exception e) {
                pstcx9.setString(15, "");
            }
            pstcx9.setString(16, stringValue);
            try {
                pstcx9.setString(17, dpb.getVerifyby());
            }
            catch (Exception e) {
                pstcx9.setString(17, "");
            }
            try {
                pstcx9.setString(18, dealercode);
            }
            catch (Exception e) {
                pstcx9.setString(18, "");
            }
            System.out.println("q4" + pstcx9);
            int j9s = pstcx9.executeUpdate();
            PreparedStatement pst31 = this.conn.prepareStatement("Insert into transportercreditdebit(Transporter_code, Date, Documentsno,Remark,Typecode,type,Amount,Name) VALUES ('" + dealercode + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Payment to Transporter','201','Debit','" + dpb.getTotal_amount() + "','" + name + "')");
            System.out.println("pst31--" + pst31);
            int i = pst31.executeUpdate();
            String paymod = "";
            switch (dpb.getPaymod()) {
                case "1": {
                    paymod = "cash";
                    break;
                }
                case "3": {
                    paymod = "Cheque ";
                    break;
                }
                case "4": {
                    paymod = "NEFT";
                    break;
                }
                default: {
                    paymod = "";
                }
            }
            PreparedStatement pst331 = this.conn.prepareStatement("Insert into diley_cashreport(Customercode, Date, Documentsno,Remark,Typecode,type,Amount,Name,emp_id,cash_source,form_source) VALUES ('" + dealercode + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','" + dpb.getRemark() + "','201','Credit','" + dpb.getTotal_amount() + "','" + name + "','" + name_id + "','" + paymod + "','Transporter Payment Form')");
            System.out.println("pst331--" + pst31);
            int j = pst331.executeUpdate();
            System.out.println("pst331--------------" + pst31);
            System.out.println();
            i = 0;
            while (i < dpb.getLr_number2().size()) {
                try {
                    System.out.println(">>>>>" + dpb.getCommcheck()[i]);
                    if (!dpb.getCommcheck()[i].equals("") && !dpb.getCommcheck()[i].equals(null)) {
                        PreparedStatement pstcx99 = this.conn.prepareStatement("insert into transporter_payment_details(suppliername,date,invoiceno,balanceamount,paidamount,voucherno,suppcode) values(?,?,?,?,?,?,?)");
                        System.out.println("For");
                        pstcx99.setString(1, name);
                        pstcx99.setString(2, dpb.getDate2().get(i));
                        pstcx99.setString(3, dpb.getLr_number2().get(i));
                        pstcx99.setString(4, dpb.getCommision2().get(i));
                        pstcx99.setString(5, dpb.getRemaining_amount2().get(i));
                        pstcx99.setString(6, stringValue);
                        pstcx99.setString(7, dealercode);
                        pstcx99.executeUpdate();
                        System.out.println("SQL:" + pstcx99);
                    }
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
                ++i;
            }
            i = 0;
            while (i < dpb.getLr_number2().size()) {
                String amt = "";
                try {
                    System.out.println(">>>>>" + dpb.getCommcheck()[i]);
                    if (!dpb.getCommcheck()[i].equals("") && !dpb.getCommcheck()[i].equals(null)) {
                        PreparedStatement pst = this.conn.prepareStatement("SELECT * FROM  commission where LR_no='" + dpb.getLr_number2().get(i) + "'");
                        ResultSet rst = pst.executeQuery();
                        System.out.println("pst: " + pst);
                        if (rst.next()) {
                            amt = rst.getString("remaining_amount");
                            String amt1 = dpb.getRemaining_amount2().get(i);
                            double amtnew = Double.parseDouble(amt) - Double.parseDouble(amt1);
                            System.out.println("New Amount:" + amtnew + "=" + amt + "-" + amt1);
                            String query1 = "update commission set remaining_amount='" + amtnew + "' where LR_no='" + dpb.getLr_number2().get(i) + "'";
                            PreparedStatement pst11 = this.conn.prepareStatement(query1);
                            System.out.println("2" + pst11);
                            pst11.executeUpdate();
                        }
                    }
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
                ++i;
            }
            response = "success";
        }
        catch (Exception e) {
            e.printStackTrace();
            response = "fail";
        }
        return response;
    }

    public String insertcustomerpaymentv(Payment1Model dpb) {
        System.out.println("in dao");
        Object connection = null;
        try {
            DBConnection connection1 = new DBConnection();
            Connection conn = connection1.getConnection();
            String po = "PO";
            String date2 = "08/12/2014";
            date2 = date2.substring(3, 10);
            String str = "";
            String po_done_status = "0";
            boolean len = false;
            int len1 = 0;
            PreparedStatement preparedStatement1x = conn.prepareStatement("SELECT * FROM  customercreditdebit");
            ResultSet resultSet1x = preparedStatement1x.executeQuery();
            System.out.println("preparedStatement1x : " + preparedStatement1x);
            while (resultSet1x.next()) {
                ++len1;
            }
            int size = len1 + 1;
            String stringValue = String.valueOf(size);
            String ap = "CP";
            stringValue = stringValue.length() == 1 ? "HSL/CP/" + ap + "/000" + stringValue : (stringValue.length() == 2 ? "HSL/CP/" + ap + "/00" + stringValue : (stringValue.length() == 3 ? "HSL/CP/" + ap + "/0" + stringValue : "HSL/CP/" + ap + "/" + stringValue));
            dpb.setVoucher_no(stringValue);
            String dealercode = "";
            Timestamp date = new Timestamp(new Date().getTime());
            boolean q = false;
            String s = "";
            String name = "";
            String name_id = "";
            try {
                s = dpb.getCustomer_name();
                String[] parts = s.split("-");
                dealercode = parts[1];
                name = parts[0];
                name_id = parts[1];
            }
            catch (Exception e) {
                s = "";
            }
            try {
                if (dpb.getPaymod().equals("1")) {
                    dpb.setTotal_amount(dpb.getNet_amount());
                }
            }
            catch (Exception e) {
                // empty catch block
            }
            try {
                PreparedStatement pstcx9 = conn.prepareStatement("insert into customerpayment(Invoiceno,customername,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,particular,bankname,receiptno,verifyby,lead_no,status, customerid) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
                pstcx9.setString(1, stringValue);
                pstcx9.setString(2, name);
                String paybycash = dpb.getTotal_amount();
                pstcx9.setString(3, paybycash);
                pstcx9.setString(4, dpb.getPaymod());
                try {
                    if (!dpb.getCheque_date().equals("")) {
                        pstcx9.setString(5, CoreData.getDateFormatAsDb(dpb.getCheque_date()));
                    } else {
                        pstcx9.setString(5, null);
                    }
                }
                catch (Exception e) {
                    pstcx9.setString(5, null);
                }
                try {
                    pstcx9.setString(6, dpb.getCheque_no());
                }
                catch (Exception e) {
                    pstcx9.setString(6, null);
                }
                try {
                    pstcx9.setString(7, dpb.getTranscation_id());
                }
                catch (Exception e) {
                    pstcx9.setString(7, "");
                }
                pstcx9.setString(8, "");
                if (dpb.getPaymod().equals("1")) {
                    pstcx9.setString(9, paybycash);
                } else {
                    pstcx9.setString(9, "");
                }
                if (dpb.getPaymod().equals("3")) {
                    pstcx9.setString(10, paybycash);
                } else {
                    pstcx9.setString(10, "");
                }
                if (dpb.getPaymod().equals("4")) {
                    pstcx9.setString(11, paybycash);
                } else {
                    pstcx9.setString(11, "");
                }
                pstcx9.setString(12, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                pstcx9.setString(13, dpb.getRemark());
                try {
                    pstcx9.setString(14, dpb.getBankname());
                }
                catch (Exception e) {
                    pstcx9.setString(1, "");
                }
                pstcx9.setString(15, stringValue);
                try {
                    pstcx9.setString(16, dpb.getVerifyby());
                }
                catch (Exception e) {
                    pstcx9.setString(16, "");
                }
                pstcx9.setString(17, "");
                pstcx9.setString(18, "1");
                pstcx9.setString(19, dealercode);
                System.out.println("q4" + pstcx9);
                int e = pstcx9.executeUpdate();
            }
            catch (Exception e1) {
                e1.printStackTrace();
            }
            try {
                PreparedStatement pst31 = conn.prepareStatement("Insert into customercreditdebit(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name) VALUES ('" + dealercode + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Customer Payment','201','Credit','" + dpb.getTotal_amount() + "','" + name + "')");
                System.out.println("pst31 : " + pst31);
                int n = pst31.executeUpdate();
            }
            catch (Exception e1) {
                e1.printStackTrace();
            }
            String paymod = "";
            switch (dpb.getPaymod()) {
                case "1": {
                    paymod = "cash";
                    break;
                }
                case "3": {
                    paymod = "Cheque ";
                    break;
                }
                case "4": {
                    paymod = "NEFT";
                    break;
                }
                default: {
                    paymod = "";
                }
            }
            try {
                PreparedStatement pst31 = conn.prepareStatement("Insert into diley_cashreport(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name,emp_id,cash_source,form_source) VALUES ('" + dealercode + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Customer Payment','201','Credit','" + dpb.getTotal_amount() + "','" + name + "','" + name_id + "','" + paymod + "','Customer Payment Form')");
                System.out.println("pst31 : " + pst31);
                int i = pst31.executeUpdate();
                System.out.println("pst31 : " + pst31);
            }
            catch (Exception e1) {
                e1.printStackTrace();
            }
            try {
                int i = 0;
                while (i < dpb.getInv1().length) {
                    try {
                        System.out.println(">>>>>" + dpb.getInvcheck()[i]);
                        if (!dpb.getInvcheck()[i].equals("") && !dpb.getInvcheck()[i].equals(null)) {
                            PreparedStatement pstcx99 = conn.prepareStatement("insert into customer_payment_details(suppliername,date,invoiceno,balanceamount,paidamount,voucherno,suppcode) values(?,?,?,?,?,?,?)");
                            System.out.println("For");
                            pstcx99.setString(1, name);
                            pstcx99.setString(2, CoreData.getDateFormatAsDb(dpb.getD11()[i]));
                            pstcx99.setString(3, dpb.getInv1()[i]);
                            pstcx99.setString(4, dpb.getTotamt1()[i]);
                            pstcx99.setString(5, dpb.getReamt1()[i]);
                            pstcx99.setString(6, stringValue);
                            pstcx99.setString(7, dealercode);
                            System.out.println("SQL:" + pstcx99);
                            pstcx99.executeUpdate();
                        }
                    }
                    catch (Exception pstcx99) {
                        // empty catch block
                    }
                    ++i;
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
            int i = 0;
            while (i < dpb.getInv1().length) {
                String amt = "";
                try {
                    System.out.println(">>>>>" + dpb.getInvcheck()[i]);
                    if (!dpb.getInvcheck()[i].equals("") && !dpb.getInvcheck()[i].equals(null)) {
                        PreparedStatement pst = conn.prepareStatement("SELECT * FROM  invoice where invoice_no='" + dpb.getInv1()[i] + "'");
                        ResultSet rst = pst.executeQuery();
                        System.out.println("pst : " + pst);
                        if (rst.next()) {
                            amt = rst.getString("remaining_amount");
                            String amt1 = dpb.getReamt1()[i];
                            double amtnew = Double.parseDouble(amt) - Double.parseDouble(amt1);
                            String query1 = "update invoice set  remaining_amount='" + amtnew + "' where invoice_no='" + dpb.getInv1()[i] + "'";
                            PreparedStatement pst11 = conn.prepareStatement(query1);
                            System.out.println("pst11 : " + pst11);
                            pst11.executeUpdate();
                        }
                    }
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
                ++i;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return "success";
    }

    public List<Payment1Model> getTransporterOutstandingDetails() {
        ArrayList<Payment1Model> list = new ArrayList<Payment1Model>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("select distinct transporter_code from transportercreditdebit");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                PreparedStatement pst2;
                ResultSet rs2;
                Payment1Model model = new Payment1Model();
                BigDecimal sum_debit = new BigDecimal(0);
                BigDecimal sum_credit = new BigDecimal(0);
                BigDecimal debit_credit = new BigDecimal(0);
                PreparedStatement pst1 = this.conn.prepareStatement("SELECT sum(Amount) from `transportercreditdebit` WHERE transporter_code='" + rs.getString(1) + "' and Typecode='101'");
                ResultSet rs1 = pst1.executeQuery();
                if (rs1.next() && rs1.getBigDecimal(1) != null) {
                    sum_debit = rs1.getBigDecimal(1);
                }
                if ((rs2 = (pst2 = this.conn.prepareStatement("SELECT sum(Amount) from `transportercreditdebit` WHERE transporter_code='" + rs.getString(1) + "' and Typecode='201'")).executeQuery()).next() && rs2.getBigDecimal(1) != null) {
                    sum_credit = rs2.getBigDecimal(1);
                }
                debit_credit = sum_debit.subtract(sum_credit);
                System.out.println("sum_debit: " + sum_debit);
                System.out.println("sum_debit: " + sum_credit);
                System.out.println("debit_credit: " + debit_credit);
                int res = sum_debit.compareTo(sum_credit);
                if (res != 1) continue;
                model.setTransporter_code(rs.getString(1));
                PreparedStatement pst3 = this.conn.prepareStatement("select * from transporter_master where transporter_no = '" + model.getTransporter_code() + "'");
                ResultSet rs3 = pst3.executeQuery();
                if (rs3.next()) {
                    model.setTransporter_name(rs3.getString("transporter_name"));
                    model.setTransporter_address(rs3.getString("transporter_address"));
                    model.setTransporter_mobile(rs3.getString("mobile"));
                    model.setCity(rs3.getString("city"));
                    model.setCompany(rs3.getString("company_name"));
                }
                model.setAmt2(String.valueOf(debit_credit));
                list.add(model);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Payment1Model> getCustomerOutstandingDetails() {
        ArrayList<Payment1Model> list = new ArrayList<Payment1Model>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("select distinct Customercode from customercreditdebit");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                PreparedStatement pst2;
                ResultSet rs2;
                Payment1Model model = new Payment1Model();
                BigDecimal sum_debit = new BigDecimal(0);
                BigDecimal sum_credit = new BigDecimal(0);
                BigDecimal debit_credit = new BigDecimal(0);
                PreparedStatement pst1 = this.conn.prepareStatement("SELECT sum(Amount) from `customercreditdebit` WHERE Customercode='" + rs.getString(1) + "' and Typecode='101'");
                ResultSet rs1 = pst1.executeQuery();
                if (rs1.next() && rs1.getBigDecimal(1) != null) {
                    sum_debit = rs1.getBigDecimal(1);
                }
                if ((rs2 = (pst2 = this.conn.prepareStatement("SELECT sum(Amount) from `customercreditdebit` WHERE Customercode='" + rs.getString(1) + "' and Typecode='201'")).executeQuery()).next() && rs2.getBigDecimal(1) != null) {
                    sum_credit = rs2.getBigDecimal(1);
                }
                debit_credit = sum_debit.subtract(sum_credit);
                System.out.println("sum_debit: " + sum_debit);
                System.out.println("sum_debit: " + sum_credit);
                System.out.println("debit_credit: " + debit_credit);
                int res = sum_debit.compareTo(sum_credit);
                if (res != 1) continue;
                model.setTransporter_code(rs.getString(1));
                PreparedStatement pst3 = this.conn.prepareStatement("select * from customer_master_details where customer_no = '" + model.getTransporter_code() + "'");
                ResultSet rs3 = pst3.executeQuery();
                if (rs3.next()) {
                    model.setTransporter_name(rs3.getString("customer_name"));
                    model.setTransporter_address(rs3.getString("customer_address"));
                    model.setTransporter_mobile(rs3.getString("mobile_no"));
                    model.setCity(rs3.getString("city"));
                    model.setCompany(rs3.getString("company_name"));
                }
                model.setAmt2(String.valueOf(debit_credit));
                list.add(model);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Payment1Model> getTransporterPayDetails(String transporter_name, String from_date, String to_date) {
        String[] trans = transporter_name.split("-");
        ArrayList<Payment1Model> list = new ArrayList<Payment1Model>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("select * from transporterpayment where transporter_id = '" + trans[1] + "'" + " and date between '" + from_date + "' and '" + to_date + "'");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Payment1Model model = new Payment1Model();
                model.setTransporter_name(rs.getString("transporter_name"));
                model.setReceipt_no(rs.getString("receiptno"));
                model.setDate(rs.getString("date"));
                model.setPaid_amount(rs.getString("paidamount"));
                list.add(model);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Payment1Model> getCustomerPayDetails(String customer_name, String from_date, String to_date) {
        String[] cust = customer_name.split("-");
        ArrayList<Payment1Model> list = new ArrayList<Payment1Model>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("select * from customerpayment where customerid = '" + cust[1] + "'" + " and date between '" + from_date + "' and '" + to_date + "'");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                Payment1Model model = new Payment1Model();
                model.setTransporter_name(rs.getString("customername"));
                model.setReceipt_no(rs.getString("receiptno"));
                model.setDate(rs.getString("date"));
                model.setPaid_amount(rs.getString("paidamount"));
                list.add(model);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

