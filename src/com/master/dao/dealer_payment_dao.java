/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.Dealer_Payment_Bean;
import com.master.model.LoginBean;
import com.master.model.expenses_Bean;
import com.master.util.CoreData;
import com.master.util.SystemDateTime;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class dealer_payment_dao {
    public String insertexpenses(Dealer_Payment_Bean dpb, LoginBean bean) {
        String response = "";
        try {
            PreparedStatement pst44;
            String a44;
            String s = "";
            DBConnection connection = new DBConnection();
            Connection conn = connection.getConnection();
            String stringValue = "";
            int len = 0;
            PreparedStatement preparedStatement1 = conn.prepareStatement("SELECT * FROM  expenses");
            ResultSet resultSet1 = preparedStatement1.executeQuery();
            while (resultSet1.next()) {
                ++len;
            }
            int size = len + 1;
            stringValue = String.valueOf(size);
            stringValue = stringValue.length() == 1 ? "ARS/VCHNO/000" + stringValue : (stringValue.length() == 2 ? "ARS/VCHNO/00" + stringValue : (stringValue.length() == 3 ? "ARS/VCHNO/0" + stringValue : "ARS/VCHNO/" + stringValue));
            dpb.setVoucher_no(stringValue);
            try {
                s = dpb.getDealer_code();
                s = s.substring(s.indexOf("(") + 1);
                s = s.substring(0, s.indexOf(")"));
            }
            catch (Exception e) {
                s = "";
            }
            int q = 0;
            String a4 = "insert into expenses(voucher_no,amount,date1,reason,stcode,remark,exppart,bankname,paymode,chequeno,chequedate,chequebank,tocounter) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement pst4 = conn.prepareStatement(a4);
            pst4.setString(1, stringValue);
            pst4.setString(2, dpb.getDealer_payment_amt());
            try {
                pst4.setString(3, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            }
            catch (Exception e) {
                pst4.setString(3, null);
            }
            pst4.setString(4, dpb.getTranscation_id());
            pst4.setString(5, s);
            pst4.setString(6, dpb.getRemark());
            pst4.setString(7, dpb.getExppart());
            pst4.setString(8, dpb.getBankname1());
            pst4.setString(9, dpb.getPaymod());
            pst4.setString(10, dpb.getCheque_no());
            pst4.setString(11, CoreData.getDateFormatAsDb(dpb.getCheque_date()));
            pst4.setString(12, dpb.getBankname());
            pst4.setString(13, dpb.getTocounter());
            q = pst4.executeUpdate();
            String a412 = "insert into creditdebitreport2(dealerCode,dateS,paymentMode,paidamt,bankName,dateCheq,cheqNo,amtCheq,cheqStatus,o_s_Status,uid,voucher_no,from_form_status,remark,empcode,icr_no,amtpert,receivedstatus,chequecredit,chequedebit,cashcredit,cashdebit,transcation_id,tocounter) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement pst412 = conn.prepareStatement(a412);
            pst412.setString(1, "");
            pst412.setString(3, dpb.getPaymod());
            pst412.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            pst412.setString(4, dpb.getDealer_payment_amt());
            pst412.setString(5, dpb.getBankname());
            pst412.setString(6, dpb.getCheque_date());
            pst412.setString(7, dpb.getCheque_no());
            pst412.setString(8, dpb.getCheque_amt());
            pst412.setString(9, "1");
            pst412.setString(10, "1");
            pst412.setInt(11, 5);
            pst412.setString(12, stringValue);
            pst412.setString(13, "dealerpaymentform");
            pst412.setString(14, dpb.getRemark());
            pst412.setString(15, s);
            pst412.setString(16, "");
            pst412.setString(17, dpb.getExppart());
            pst412.setString(18, "1");
            String chequecredit1 = "";
            String chequedebit1 = "";
            String cashcredit1 = "";
            String cashdebit1 = "";
            if (dpb.getPaymod().equals("1")) {
                cashdebit1 = dpb.getDealer_payment_amt();
            } else {
                chequedebit1 = dpb.getDealer_payment_amt();
            }
            pst412.setString(19, chequecredit1);
            pst412.setString(20, chequedebit1);
            pst412.setString(21, cashcredit1);
            pst412.setString(22, cashdebit1);
            pst412.setString(23, dpb.getTranscation_id());
            pst412.setString(24, dpb.getTocounter());
            System.out.println(pst412);
            q = pst412.executeUpdate();
            if (dpb.getPaymod().equals("3") || dpb.getPaymod().equals("4")) {
                System.out.println("1");
                a44 = "insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark,customer_id) values(?,?,?,?,?,?,?)";
                pst44 = conn.prepareStatement(a44);
                pst44.setString(1, stringValue);
                try {
                    pst44.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                }
                catch (Exception e) {
                    pst44.setString(2, null);
                }
                pst44.setString(3, dpb.getBankname());
                pst44.setString(4, "Debit");
                pst44.setString(5, dpb.getDealer_payment_amt());
                pst44.setString(6, dpb.getExppart());
                pst44.setString(7, s);
                System.out.println("Sql:" + pst44);
                q = pst44.executeUpdate();
            }
            if (dpb.getPaymod().equals("1")) {
                System.out.println("1");
                a44 = "insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark,customer_id) values(?,?,?,?,?,?,?)";
                pst44 = conn.prepareStatement(a44);
                pst44.setString(1, stringValue);
                try {
                    pst44.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                }
                catch (Exception e) {
                    pst44.setString(2, null);
                }
                pst44.setString(3, "");
                pst44.setString(4, "Debit");
                pst44.setString(5, dpb.getDealer_payment_amt());
                pst44.setString(6, "Cash");
                pst44.setString(7, s);
                System.out.println("Sql:" + pst44);
                q = pst44.executeUpdate();
            }
            String name = "";
            if (dpb.getPaymod().equals("3")) {
                try {
                    String aa = "select * from emp_master where emp_id='" + s + "' ";
                    PreparedStatement pst11 = conn.prepareStatement(aa);
                    System.out.println(pst11);
                    ResultSet rsa = pst11.executeQuery();
                    if (rsa.next()) {
                        name = rsa.getString("emp_name");
                    }
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
                PreparedStatement pst = conn.prepareStatement("insert into chequeprint(date,name,amount,chequeno,bankname) values(?,?,?,?,?) ");
                pst.setString(1, dpb.getCheque_date());
                pst.setString(2, name);
                pst.setString(3, dpb.getCheque_amt());
                pst.setString(4, dpb.getCheque_no());
                pst.setString(5, dpb.getBankname());
                int pst11 = pst.executeUpdate();
            }
            String recno = "";
            try {
                String aa = "select * from chequeprint where chequeno='" + dpb.getCheque_no() + "' ";
                PreparedStatement pst11 = conn.prepareStatement(aa);
                System.out.println(pst11);
                ResultSet rsa = pst11.executeQuery();
                if (rsa.next()) {
                    recno = rsa.getString("recno");
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
            dpb.setRecno(recno);
            dpb.setEmp_name(name);
            response = "success";
        }
        catch (Exception e) {
            response = "fail";
        }
        return response;
    }

    public String insertexpensesv(Dealer_Payment_Bean dpb, LoginBean bean) {
        String response = "";
        try {
            DBConnection connection = new DBConnection();
            Connection conn = connection.getConnection();
            String stringValue = "";
            int len = 0;
            PreparedStatement preparedStatement1 = conn.prepareStatement("SELECT * FROM  expensesv");
            ResultSet resultSet1 = preparedStatement1.executeQuery();
            while (resultSet1.next()) {
                ++len;
            }
            int size = len + 1;
            stringValue = String.valueOf(size);
            stringValue = stringValue.length() == 1 ? "ARS/VCHNO/000" + stringValue : (stringValue.length() == 2 ? "ARS/VCHNO/00" + stringValue : (stringValue.length() == 3 ? "ARS/VCHNO/0" + stringValue : "ARS/VCHNO/" + stringValue));
            dpb.setVoucher_no(stringValue);
            int q = 0;
            String a4 = "insert into expensesv(voucher_no,amount,date1,reason,stcode,remark,exppart,bankname,paymode,chequeno,chequedate,chequebank,tocounter) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement pst4 = conn.prepareStatement(a4);
            pst4.setString(1, stringValue);
            pst4.setString(2, dpb.getDealer_payment_amt());
            try {
                pst4.setString(3, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            }
            catch (Exception e) {
                pst4.setString(3, null);
            }
            pst4.setString(4, dpb.getTranscation_id());
            pst4.setString(5, dpb.getDealer_code());
            pst4.setString(6, dpb.getRemark());
            pst4.setString(7, dpb.getExppart());
            pst4.setString(8, dpb.getBankname1());
            pst4.setString(9, dpb.getPaymod());
            pst4.setString(10, dpb.getCheque_no());
            pst4.setString(11, CoreData.getDateFormatAsDb(dpb.getCheque_date()));
            pst4.setString(12, dpb.getBankname());
            pst4.setString(13, dpb.getTocounter());
            q = pst4.executeUpdate();
            String a412 = "insert into creditdebitreport2v(dealerCode,dateS,paymentMode,paidamt,bankName,dateCheq,cheqNo,amtCheq,cheqStatus,o_s_Status,uid,voucher_no,from_form_status,remark,empcode,icr_no,amtpert,receivedstatus,chequecredit,chequedebit,cashcredit,cashdebit,transcation_id,tocounter) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement pst412 = conn.prepareStatement(a412);
            pst412.setString(1, "");
            pst412.setString(3, dpb.getPaymod());
            pst412.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            pst412.setString(4, dpb.getDealer_payment_amt());
            pst412.setString(5, dpb.getBankname());
            pst412.setString(6, dpb.getCheque_date());
            pst412.setString(7, dpb.getCheque_no());
            pst412.setString(8, dpb.getCheque_amt());
            pst412.setString(9, "1");
            pst412.setString(10, "1");
            pst412.setInt(11, 5);
            pst412.setString(12, stringValue);
            pst412.setString(13, "dealerpaymentform");
            pst412.setString(14, dpb.getRemark());
            pst412.setString(15, dpb.getDealer_code());
            pst412.setString(16, "");
            pst412.setString(17, dpb.getExppart());
            pst412.setString(18, "1");
            String chequecredit1 = "";
            String chequedebit1 = "";
            String cashcredit1 = "";
            String cashdebit1 = "";
            if (dpb.getPaymod().equals("1")) {
                cashdebit1 = dpb.getDealer_payment_amt();
            } else {
                chequedebit1 = dpb.getDealer_payment_amt();
            }
            pst412.setString(19, chequecredit1);
            pst412.setString(20, chequedebit1);
            pst412.setString(21, cashcredit1);
            pst412.setString(22, cashdebit1);
            pst412.setString(23, dpb.getTranscation_id());
            pst412.setString(24, dpb.getTocounter());
            System.out.println(pst412);
            q = pst412.executeUpdate();
            String q31 = "update expenses set vstatus='1' where voucher_no=?";
            PreparedStatement p41 = conn.prepareStatement(q31);
            p41.setString(1, dpb.getVoucher_no());
            System.out.println(p41);
            response = "success";
        }
        catch (Exception e) {
            response = "fail";
        }
        return response;
    }

    public String insertdealerpaymentv(Dealer_Payment_Bean dpb, LoginBean bean) {
        String response = "";
        Object connection = null;
        String amtpert = "";
        String stringValue = "";
        try {
            DBConnection connection1 = new DBConnection();
            Connection conn = connection1.getConnection();
            String po = "PO";
            String date2 = "08/12/2014";
            date2 = date2.substring(3, 10);
            String str = "";
            String po_done_status = "0";
            int len = 0;
            PreparedStatement preparedStatement1x = conn.prepareStatement("SELECT * FROM  lrform_paymentv");
            ResultSet resultSet1x = preparedStatement1x.executeQuery();
            while (resultSet1x.next()) {
                ++len;
            }
            int size = len + 1;
            stringValue = String.valueOf(size);
            amtpert = dpb.getAmtpert();
            String ap = "SP";
            stringValue = stringValue.length() == 1 ? "VNO/" + ap + "/000" + stringValue : (stringValue.length() == 2 ? "VNO/" + ap + "/00" + stringValue : (stringValue.length() == 3 ? "VNO/" + ap + "/0" + stringValue : "VNO/" + ap + "/" + stringValue));
            dpb.setVoucher_no(stringValue);
            String s = "";
            Timestamp date = new Timestamp(new Date().getTime());
            boolean q = false;
            try {
                s = dpb.getDealer_code();
                s = s.substring(s.indexOf("(") + 1);
                s = s.substring(0, s.indexOf(")"));
            }
            catch (Exception e) {
                s = "";
            }
            String name = "";
            PreparedStatement pt = conn.prepareStatement("SELECT * FROM  company_master where company_id='" + s + "'");
            ResultSet rs = pt.executeQuery();
            if (rs.next()) {
                name = rs.getString("company_name");
            }
            try {
                if (dpb.getPaymod().equals("1")) {
                    dpb.setPaid_amt(dpb.getNet_amount());
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            PreparedStatement pstcx9 = conn.prepareStatement("insert into lrform_paymentv(Invoiceno,suppliername,customeraddress,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,lr_no,supplierid,date,particular,verifyby) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            pstcx9.setString(1, stringValue);
            pstcx9.setString(2, name);
            pstcx9.setString(3, "");
            String paybycash = dpb.getDealer_payment_amt();
            System.out.println(dpb.getDealer_payment_amt());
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
            pstcx9.setString(13, stringValue);
            pstcx9.setString(14, s);
            pstcx9.setString(15, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            pstcx9.setString(16, dpb.getAmtpert());
            pstcx9.setString(17, dpb.getVerifyby());
            System.out.println("q4" + pstcx9);
            int j9s = pstcx9.executeUpdate();
            PreparedStatement pst31 = conn.prepareStatement("Insert into creditdebitreportv(Dealercode,Date,Documentsno,Remark,Typecode,type,Amount,Name,USERNAME,DATETIME) VALUES ('" + s + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Supplier Payment','201','Debit','" + dpb.getDealer_payment_amt() + "','" + name + "','5','" + date + "')");
            System.out.println(pst31);
            int i = pst31.executeUpdate();
            response = "success";
        }
        catch (Exception e) {
            response = "fail";
        }
        return response;
    }

    public String insertsupplierpaymentv(Dealer_Payment_Bean dpb, LoginBean bean) {
        String response = "";
        Object connection = null;
        String amtpert = "";
        String stringValue = "";
        try {
            PreparedStatement pst2;
            PreparedStatement pstcx99;
            DBConnection connection1 = new DBConnection();
            Connection conn = connection1.getConnection();
            String po = "PO";
            String date2 = "08/12/2014";
            date2 = date2.substring(3, 10);
            String str = "";
            String po_done_status = "0";
            int len = 0;
            PreparedStatement preparedStatement1x = conn.prepareStatement("SELECT * FROM  lrform_paymentv");
            ResultSet resultSet1x = preparedStatement1x.executeQuery();
            while (resultSet1x.next()) {
                ++len;
            }
            int size = len + 1;
            stringValue = String.valueOf(size);
            amtpert = dpb.getAmtpert();
            String ap = "SP";
            stringValue = stringValue.length() == 1 ? "VNO/" + ap + "/000" + stringValue : (stringValue.length() == 2 ? "VNO/" + ap + "/00" + stringValue : (stringValue.length() == 3 ? "VNO/" + ap + "/0" + stringValue : "VNO/" + ap + "/" + stringValue));
            dpb.setVoucher_no(stringValue);
            String dealercode = "";
            Timestamp date = new Timestamp(new Date().getTime());
            boolean q = false;
            String s = "";
            String name = "";
            try {
                s = dpb.getDealer_code();
                String[] parts = s.split("~");
                dealercode = parts[1];
                name = parts[0];
            }
            catch (Exception e) {
                s = "";
            }
            try {
                if (dpb.getPaymod().equals("1")) {
                    dpb.setPaid_amt(dpb.getNet_amount());
                }
            }
            catch (Exception e) {
                // empty catch block
            }
            PreparedStatement pstcx9 = conn.prepareStatement("insert into lrform_paymentv(Invoiceno,suppliername,customeraddress,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,lr_no,supplierid,date,particular,verifyby,bankname) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            pstcx9.setString(1, stringValue);
            pstcx9.setString(2, name);
            pstcx9.setString(3, "");
            String paybycash = dpb.getDealer_payment_amt();
            System.out.println(dpb.getDealer_payment_amt());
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
            pstcx9.setString(13, stringValue);
            pstcx9.setString(14, dealercode);
            pstcx9.setString(15, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            pstcx9.setString(16, dpb.getRemark());
            pstcx9.setString(17, dpb.getVerifyby());
            try {
                pstcx9.setString(18, dpb.getBankname());
            }
            catch (Exception e) {
                pstcx9.setString(18, "");
            }
            System.out.println("q4" + pstcx9);
            int j9s = pstcx9.executeUpdate();
            PreparedStatement pst31 = conn.prepareStatement("Insert into creditdebitreportv(Dealercode,Date,Documentsno,Remark,Typecode,type,Amount,Name,USERNAME,DATETIME) VALUES ('" + dealercode + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Supplier Payment','201','Debit','" + dpb.getDealer_payment_amt() + "','" + name + "','5','" + date + "')");
            System.out.println(pst31);
            int i = pst31.executeUpdate();
            i = 0;
            while (i < dpb.getInv1().length) {
                System.out.println(dpb.getInv1()[i]);
                try {
                    System.out.println(">>>>>" + dpb.getInvcheck()[i]);
                    if (!dpb.getInvcheck()[i].equals("") && !dpb.getInvcheck()[i].equals(null)) {
                        pstcx99 = conn.prepareStatement("insert into supplier_payment_details(suppliername,date,invoiceno,balanceamount,paidamount,voucherno,suppcode) values(?,?,?,?,?,?,?)");
                        System.out.println("For");
                        pstcx99.setString(1, name);
                        pstcx99.setString(2, dpb.getD11()[i]);
                        pstcx99.setString(3, dpb.getInv1()[i]);
                        pstcx99.setString(4, dpb.getTotamt1()[i]);
                        pstcx99.setString(5, dpb.getReamt1()[i]);
                        pstcx99.setString(6, stringValue);
                        pstcx99.setString(7, dealercode);
                        pstcx99.executeUpdate();
                        System.out.println("SQL:" + pstcx99);
                    }
                }
                catch (Exception pstcx992) {
                    // empty catch block
                }
                ++i;
            }
            i = 0;
            while (i < dpb.getInv1().length) {
                String amt = "";
                try {
                    ResultSet rst;
                    System.out.println(">>>>>" + dpb.getInvcheck()[i]);
                    if (!dpb.getInvcheck()[i].equals("") && !dpb.getInvcheck()[i].equals(null) && (rst = (pst2 = conn.prepareStatement("SELECT * FROM  lrformv where lr_no='" + dpb.getInv1()[i] + "'")).executeQuery()).next()) {
                        amt = rst.getString("remaining_amount");
                        String amt1 = dpb.getReamt1()[i];
                        double amtnew = Double.parseDouble(amt) - Double.parseDouble(amt1);
                        String query1 = "update lrformv set remaining_amount='" + amtnew + "' where lr_no='" + dpb.getInv1()[i] + "'";
                        PreparedStatement pst11 = conn.prepareStatement(query1);
                        System.out.println("2" + pst11);
                        pst11.executeUpdate();
                    }
                }
                catch (Exception pst2) {
                    // empty catch block
                }
                ++i;
            }
            if (dpb.getPaymod().equals("3") || dpb.getPaymod().equals("4")) {
                pstcx99 = conn.prepareStatement("insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark) values(?,?,?,?,?,?)");
                pstcx99.setString(1, stringValue);
                pstcx99.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                pstcx99.setString(3, dpb.getBankname());
                pstcx99.setString(4, "Debit");
                pstcx99.setString(5, dpb.getDealer_payment_amt());
                pstcx99.setString(6, "Bank");
                System.out.println(pstcx99);
                pstcx99.executeUpdate();
                pst2 = conn.prepareStatement("insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark,customer_id) values(?,?,?,?,?,?,?)");
                pst2.setString(1, stringValue);
                pst2.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                pst2.setString(3, dpb.getBankname());
                pst2.setString(4, "Credit");
                pst2.setString(5, dpb.getDealer_payment_amt());
                pst2.setString(6, "Supplier");
                pst2.setString(7, dealercode);
                System.out.println(pst2);
                pst2.executeUpdate();
            }
            if (dpb.getPaymod().equals("1")) {
                PreparedStatement pst3 = conn.prepareStatement("insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark,customer_id) values(?,?,?,?,?,?,?)");
                pst3.setString(1, stringValue);
                pst3.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                pst3.setString(3, "");
                pst3.setString(4, "Debit");
                pst3.setString(5, dpb.getDealer_payment_amt());
                pst3.setString(6, "Cash");
                pst3.setString(7, dealercode);
                System.out.println(pst3);
                pst3.executeUpdate();
            }
            if (dpb.getPaymod().equals("3")) {
                PreparedStatement prepareStatement = conn.prepareStatement("select * from chequeprint where chequeno=? and chequeno<>'' and bankname=?");
                prepareStatement.setString(1, dpb.getCheque_no());
                prepareStatement.setString(2, dpb.getBankname());
                ResultSet resultSet = prepareStatement.executeQuery();
                if (resultSet.next()) {
                    response = "AlreadyCheque";
                } else {
                    PreparedStatement pst4 = conn.prepareStatement("insert into chequeprint(date,name,amount,chequeno,bankname) values(?,?,?,?,?) ");
                    pst4.setString(1, dpb.getCheque_date());
                    pst4.setString(2, name);
                    pst4.setString(3, dpb.getCheque_amt());
                    pst4.setString(4, dpb.getCheque_no());
                    pst4.setString(5, dpb.getBankname());
                    int amt1 = pst4.executeUpdate();
                }
                String recno = "";
                try {
                    String aa = "select * from chequeprint where chequeno='" + dpb.getCheque_no() + "' ";
                    PreparedStatement pst11 = conn.prepareStatement(aa);
                    System.out.println(pst11);
                    ResultSet rsa = pst11.executeQuery();
                    if (rsa.next()) {
                        recno = rsa.getString("recno");
                    }
                }
                catch (Exception e) {
                    e.printStackTrace();
                }
                dpb.setRecno(recno);
                dpb.setEmp_name(name);
            }
            response = "success";
        }
        catch (Exception e) {
            response = "fail";
        }
        return response;
    }

    public String insertcustomerpaymentv(Dealer_Payment_Bean dpb, LoginBean bean, String customer_name, String checkvalue, String lead_no, String invoice_no) {
        block54: {
            System.out.println("in dao");
            Object connection = null;
            try {
                int i;
                PreparedStatement pst2;
                int j9s;
                String paybycash;
                PreparedStatement pstcx9;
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
                while (resultSet1x.next()) {
                    ++len1;
                }
                int size = len1 + 1;
                String stringValue = String.valueOf(size);
                String ap = "CP";
                stringValue = stringValue.length() == 1 ? "CP/" + ap + "/000" + stringValue : (stringValue.length() == 2 ? "CP/" + ap + "/00" + stringValue : (stringValue.length() == 3 ? "CP/" + ap + "/0" + stringValue : "CP/" + ap + "/" + stringValue));
                dpb.setVoucher_no(stringValue);
                String dealercode = "";
                Timestamp date = new Timestamp(new Date().getTime());
                boolean q = false;
                String s = "";
                String name = "";
                try {
                    s = dpb.getDealer_code();
                    String[] parts = s.split("~");
                    dealercode = parts[1];
                    name = parts[0];
                }
                catch (Exception e) {
                    s = "";
                }
                PreparedStatement pt = conn.prepareStatement("SELECT * FROM  customer_master_details where customer_name='" + dpb.getDealer_code() + "'");
                ResultSet rs = pt.executeQuery();
                if (rs.next()) {
                    dealercode = rs.getString("cust_id");
                }
                try {
                    if (dpb.getPaymod().equals("1")) {
                        dpb.setPaid_amt(dpb.getNet_amount());
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                if (checkvalue.equals("1")) {
                    System.out.println("in customerPayment");
                    pstcx9 = conn.prepareStatement("insert into customerpayment(Invoiceno,customername,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,particular,bankname,receiptno,verifyby,lead_no,status) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,1)");
                    pstcx9.setString(1, stringValue);
                    pstcx9.setString(2, customer_name);
                    paybycash = dpb.getDealer_payment_amt();
                    pstcx9.setString(3, paybycash);
                    pstcx9.setString(4, dpb.getPaymod());
                    try {
                        pstcx9.setString(5, CoreData.getDateFormatAsDb(dpb.getCheque_date()));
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
                    pstcx9.setString(17, lead_no);
                    j9s = pstcx9.executeUpdate();
                    System.out.println("j9s1:" + j9s);
                    pst2 = conn.prepareStatement("UPDATE `invoice` SET `status`=2 WHERE  invoice_no='" + invoice_no + "' AND lead_no='" + lead_no + "'");
                    i = pst2.executeUpdate();
                    System.out.println("i:" + i + "pst:" + pst2);
                } else if (checkvalue.equals("2")) {
                    pstcx9 = conn.prepareStatement("insert into customerpayment(Invoiceno,customername,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,particular,bankname,receiptno,verifyby,lead_no,status) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,1)");
                    pstcx9.setString(1, stringValue);
                    pstcx9.setString(2, customer_name);
                    paybycash = dpb.getDealer_payment_amt();
                    pstcx9.setString(3, paybycash);
                    pstcx9.setString(4, dpb.getPaymod());
                    try {
                        pstcx9.setString(5, CoreData.getDateFormatAsDb(dpb.getCheque_date()));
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
                    pstcx9.setString(17, lead_no);
                    j9s = pstcx9.executeUpdate();
                    pst2 = conn.prepareStatement("UPDATE `invoice` SET `status`=2 WHERE  invoice_no='" + invoice_no + "' AND lead_no='" + lead_no + "'");
                    i = pst2.executeUpdate();
                    System.out.println("i:" + i + "pst:" + pst2);
                    System.out.println("j9s2:" + j9s);
                }
                if (!checkvalue.equals("1")) break block54;
                System.out.println("in creditdebit");
                PreparedStatement pst31 = conn.prepareStatement("Insert into customercreditdebit(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name) VALUES ('" + dealercode + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Customer Payment','201','Credit','" + dpb.getDealer_payment_amt() + "','" + name + "')");
                System.out.println(pst31);
                int i2 = pst31.executeUpdate();
                i2 = 0;
                while (i2 < dpb.getInv1().length) {
                    try {
                        System.out.println(">>>>>" + dpb.getInvcheck()[i2]);
                        if (!dpb.getInvcheck()[i2].equals("") && !dpb.getInvcheck()[i2].equals(null)) {
                            PreparedStatement pstcx99 = conn.prepareStatement("insert into customer_payment_details(suppliername,date,invoiceno,balanceamount,paidamount,voucherno,suppcode) values(?,?,?,?,?,?,?)");
                            System.out.println("For");
                            pstcx99.setString(1, name);
                            pstcx99.setString(2, dpb.getD11()[i2]);
                            pstcx99.setString(3, dpb.getInv1()[i2]);
                            pstcx99.setString(4, dpb.getTotamt1()[i2]);
                            pstcx99.setString(5, dpb.getReamt1()[i2]);
                            pstcx99.setString(6, stringValue);
                            pstcx99.setString(7, dealercode);
                            pstcx99.executeUpdate();
                            System.out.println("SQL:" + pstcx99);
                        }
                    }
                    catch (Exception pstcx99) {
                        // empty catch block
                    }
                    ++i2;
                }
                i2 = 0;
                while (i2 < dpb.getInv1().length) {
                    String amt = "";
                    try {
                        ResultSet rst;
                        System.out.println(">>>>>" + dpb.getInvcheck()[i2]);
                        if (!dpb.getInvcheck()[i2].equals("") && !dpb.getInvcheck()[i2].equals(null) && (rst = (pst2 = conn.prepareStatement("SELECT * FROM  invoice where invoice_no='" + dpb.getInv1()[i2] + "'")).executeQuery()).next()) {
                            amt = rst.getString("remaining_amount");
                            String amt1 = dpb.getReamt1()[i2];
                            double amtnew = Double.parseDouble(amt) - Double.parseDouble(amt1);
                            String query1 = "update invoice set remaining_amount='" + amtnew + "' where invoice_no='" + dpb.getInv1()[i2] + "'";
                            PreparedStatement pst11 = conn.prepareStatement(query1);
                            pst11.executeUpdate();
                        }
                    }
                    catch (Exception pst2) {
                        // empty catch block
                    }
                    ++i2;
                }
                if (dpb.getPaymod().equals("3") || dpb.getPaymod().equals("4")) {
                    System.out.println("in bankLedger");
                    PreparedStatement pstcx99 = conn.prepareStatement("insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark) values(?,?,?,?,?,?)");
                    pstcx99.setString(1, stringValue);
                    pstcx99.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                    pstcx99.setString(3, dpb.getBankname());
                    pstcx99.setString(4, "Debit");
                    pstcx99.setString(5, dpb.getDealer_payment_amt());
                    pstcx99.setString(6, "Bank");
                    System.out.println(pstcx99);
                    pstcx99.executeUpdate();
                    pst2 = conn.prepareStatement("insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark,customer_id) values(?,?,?,?,?,?,?)");
                    pst2.setString(1, stringValue);
                    pst2.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                    pst2.setString(3, dpb.getBankname22());
                    pst2.setString(4, "Credit");
                    pst2.setString(5, dpb.getDealer_payment_amt());
                    pst2.setString(6, "Customer");
                    pst2.setString(7, dealercode);
                    System.out.println(pst2);
                    pst2.executeUpdate();
                }
                if (dpb.getPaymod().equals("1")) {
                    PreparedStatement pst3 = conn.prepareStatement("insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark,customer_id) values(?,?,?,?,?,?,?)");
                    pst3.setString(1, stringValue);
                    pst3.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                    pst3.setString(3, "");
                    pst3.setString(4, "Credit");
                    pst3.setString(5, dpb.getDealer_payment_amt());
                    pst3.setString(6, "Cash");
                    pst3.setString(7, dealercode);
                    System.out.println(pst3);
                    pst3.executeUpdate();
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "success";
    }

    public static List<Dealer_Payment_Bean> fetchBankLedger(Dealer_Payment_Bean bean) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<Dealer_Payment_Bean> list = new ArrayList<Dealer_Payment_Bean>();
        BigDecimal saldo = BigDecimal.ZERO;
        String dcode = "";
        String dcode1 = "";
        String cond = "";
        String s = "";
        try {
            s = bean.getBankname();
        }
        catch (Exception exception) {
            // empty catch block
        }
        System.out.println("<<<>>>>1" + s);
        try {
            if (!s.equals("") && !s.equals(null)) {
                System.out.println("1");
                cond = " and account_name='" + s + "' ";
                System.out.println("2");
            } else {
                cond = "";
            }
        }
        catch (Exception e) {
            System.out.println("3");
        }
        BigDecimal finalbalance = BigDecimal.ZERO;
        BigDecimal tempSaldocredit = BigDecimal.ZERO;
        BigDecimal tc = BigDecimal.ZERO;
        BigDecimal td = BigDecimal.ZERO;
        BigDecimal tempcredit = BigDecimal.ZERO;
        BigDecimal tempdebit = BigDecimal.ZERO;
        try {
            PreparedStatement preparedStatement2 = con.prepareStatement("SELECT SUM(IF(bank_ledger.cdtype='Debit',bank_ledger.Amount,0.00)) AS Debito, SUM(IF(bank_ledger.cdtype='Credit',bank_ledger.amount,0.00)) AS Credito FROM bank_ledger WHERE  date < ?  and remark='Bank' " + cond + " order by  bank_ledger.date ");
            preparedStatement2.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getFrom_date().replace("/", "-")) + " 00:00:00"));
            System.out.println("1" + preparedStatement2);
            ResultSet resultSet2 = preparedStatement2.executeQuery();
            if (resultSet2.next()) {
                BigDecimal temp1 = BigDecimal.ZERO;
                BigDecimal temp2 = BigDecimal.ZERO;
                if (resultSet2.getBigDecimal("Debito") != null) {
                    temp1 = resultSet2.getBigDecimal("Debito");
                }
                if (resultSet2.getBigDecimal("Credito") != null) {
                    temp2 = resultSet2.getBigDecimal("Credito");
                }
                BigDecimal temp3 = temp2.subtract(temp1);
                saldo = saldo.add(temp3);
            }
            System.out.println(">>>>>::" + saldo);
        }
        catch (Exception preparedStatement2) {
            // empty catch block
        }
        try {
            System.out.println(">>>>1");
            PreparedStatement preparedStatement3 = con.prepareStatement("SELECT DATE_FORMAT(bank_ledger.date, '%d/%m/%Y') as Date,remark,doc_no,bank_ledger.cdtype,IF(bank_ledger.cdtype='Debit',bank_ledger.amount,0.00) AS Debito,IF(bank_ledger.cdtype='Credit',bank_ledger.amount,0.00) AS Credito,account_name,amount  FROM bank_ledger WHERE    date BETWEEN ? AND ?  and remark='Bank'   " + cond + "  order by bank_ledger.date ");
            System.out.println(">>>>2");
            preparedStatement3.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getFrom_date().replace("/", "-")) + " 00:00:00"));
            preparedStatement3.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getTo_date().replace("/", "-")) + " 00:00:00"));
            System.out.println(preparedStatement3);
            ResultSet resultSet3 = preparedStatement3.executeQuery();
            BigDecimal tempSaldo = saldo;
            while (resultSet3.next()) {
                Dealer_Payment_Bean bean1 = new Dealer_Payment_Bean();
                BigDecimal debit = resultSet3.getBigDecimal("Debito");
                BigDecimal credit = resultSet3.getBigDecimal("Credito");
                BigDecimal temp = debit.subtract(credit);
                tempSaldo = tempSaldo.add(temp);
                System.out.println("<<<<<" + tempSaldo);
                bean1.setTotal_amt("" + tempSaldo);
                if (resultSet3.getString("cdtype").trim().equalsIgnoreCase("debit")) {
                    tempdebit = tempdebit.add(debit);
                }
                if (resultSet3.getString("cdtype").trim().equalsIgnoreCase("credit")) {
                    tempcredit = tempcredit.add(credit);
                }
                dcode1 = resultSet3.getString("account_name");
                bean1.setDc_date(dcode1);
                bean1.setBankname(s);
                bean1.setDealer_id(bean.getBankname());
                bean1.setFrom_date(bean.getFrom_date());
                bean1.setTo_date(bean.getTo_date());
                bean1.setType(resultSet3.getString("cdtype").trim());
                bean1.setInitialbalance(saldo.toString());
                bean1.setSale_date(resultSet3.getString("Date"));
                bean1.setRemark(resultSet3.getString("remark"));
                bean1.setDocumentsno(resultSet3.getString("doc_no"));
                bean1.setDebit(String.valueOf(debit.setScale(2, 0)));
                bean1.setCredit(String.valueOf(credit.setScale(2, 0)));
                bean1.setFinalbalancedebit(String.valueOf(tempdebit));
                bean1.setFinalbalancecredit(String.valueOf(tempcredit));
                System.out.println("<<<<<,111");
                bean1.setRemark1(resultSet3.getString("remark"));
                tc = tc.add(credit);
                td = td.add(debit);
                bean1.setFinalbalance(String.valueOf(saldo.add(tempcredit.subtract(tempdebit))));
                list.add(bean1);
            }
        }
        catch (Exception preparedStatement3) {
            // empty catch block
        }
        Dealer_Payment_Bean bean2 = new Dealer_Payment_Bean();
        bean2.setInitialbalance(saldo.toString());
        bean2.setFinalbalance(String.valueOf(saldo.add(tempcredit.subtract(tempdebit))));
        if (!cond.equals("")) {
            bean2.setDelader(bean.getDelader());
        }
        try {
            bean2.setFrom_date(bean.getFrom_date());
            bean2.setTo_date(bean.getTo_date());
            bean2.setBankname(bean.getBankname());
        }
        catch (Exception exception) {
            // empty catch block
        }
        list.add(bean2);
        return list;
    }

    public static List<Dealer_Payment_Bean> fetchCashLedger(Dealer_Payment_Bean bean) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<Dealer_Payment_Bean> list = new ArrayList<Dealer_Payment_Bean>();
        BigDecimal saldo = BigDecimal.ZERO;
        String dcode = "";
        String dcode1 = "";
        String cond = "";
        String s = "";
        BigDecimal finalbalance = BigDecimal.ZERO;
        BigDecimal tempSaldocredit = BigDecimal.ZERO;
        BigDecimal tc = BigDecimal.ZERO;
        BigDecimal td = BigDecimal.ZERO;
        BigDecimal tempcredit = BigDecimal.ZERO;
        BigDecimal tempdebit = BigDecimal.ZERO;
        try {
            PreparedStatement preparedStatement2 = con.prepareStatement("SELECT SUM(IF(bank_ledger.cdtype='Debit',bank_ledger.Amount,0.00)) AS Debito, SUM(IF(bank_ledger.cdtype='Credit',bank_ledger.amount,0.00)) AS Credito FROM bank_ledger WHERE  date < ?  and remark='Cash'  order by  bank_ledger.date ");
            preparedStatement2.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getFrom_date().replace("/", "-")) + " 00:00:00"));
            System.out.println("1" + preparedStatement2);
            ResultSet resultSet2 = preparedStatement2.executeQuery();
            if (resultSet2.next()) {
                BigDecimal temp1 = BigDecimal.ZERO;
                BigDecimal temp2 = BigDecimal.ZERO;
                if (resultSet2.getBigDecimal("Debito") != null) {
                    temp1 = resultSet2.getBigDecimal("Debito");
                }
                if (resultSet2.getBigDecimal("Credito") != null) {
                    temp2 = resultSet2.getBigDecimal("Credito");
                }
                BigDecimal temp3 = temp2.subtract(temp1);
                saldo = saldo.add(temp3);
            }
            System.out.println(">>>>>::" + saldo);
        }
        catch (Exception preparedStatement2) {
            // empty catch block
        }
        try {
            System.out.println(">>>>1");
            PreparedStatement preparedStatement3 = con.prepareStatement("SELECT DATE_FORMAT(bank_ledger.date, '%d/%m/%Y') as Date,remark,doc_no,bank_ledger.cdtype,IF(bank_ledger.cdtype='Debit',bank_ledger.amount,0.00) AS Debito,IF(bank_ledger.cdtype='Credit',bank_ledger.amount,0.00) AS Credito,account_name,amount  FROM bank_ledger WHERE    date BETWEEN ? AND ?  and remark='Cash' order by bank_ledger.date ");
            System.out.println(">>>>2");
            preparedStatement3.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getFrom_date().replace("/", "-")) + " 00:00:00"));
            preparedStatement3.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getTo_date().replace("/", "-")) + " 00:00:00"));
            System.out.println(preparedStatement3);
            ResultSet resultSet3 = preparedStatement3.executeQuery();
            BigDecimal tempSaldo = saldo;
            while (resultSet3.next()) {
                Dealer_Payment_Bean bean1 = new Dealer_Payment_Bean();
                BigDecimal debit = resultSet3.getBigDecimal("Debito");
                BigDecimal credit = resultSet3.getBigDecimal("Credito");
                BigDecimal temp = debit.subtract(credit);
                tempSaldo = tempSaldo.add(temp);
                System.out.println("<<<<<" + tempSaldo);
                bean1.setTotal_amt("" + tempSaldo);
                if (resultSet3.getString("cdtype").trim().equalsIgnoreCase("debit")) {
                    tempdebit = tempdebit.add(debit);
                }
                if (resultSet3.getString("cdtype").trim().equalsIgnoreCase("credit")) {
                    tempcredit = tempcredit.add(credit);
                }
                dcode1 = resultSet3.getString("account_name");
                bean1.setDc_date(dcode1);
                bean1.setDealer_id(dcode);
                bean1.setFrom_date(bean.getFrom_date());
                bean1.setTo_date(bean.getTo_date());
                bean1.setType(resultSet3.getString("cdtype").trim());
                bean1.setInitialbalance(saldo.toString());
                bean1.setSale_date(resultSet3.getString("Date"));
                bean1.setRemark(resultSet3.getString("remark"));
                bean1.setDocumentsno(resultSet3.getString("doc_no"));
                bean1.setDebit(String.valueOf(debit.setScale(2, 0)));
                bean1.setCredit(String.valueOf(credit.setScale(2, 0)));
                bean1.setFinalbalancedebit(String.valueOf(tempdebit));
                bean1.setFinalbalancecredit(String.valueOf(tempcredit));
                System.out.println("<<<<<,111");
                bean1.setRemark1(resultSet3.getString("remark"));
                tc = tc.add(credit);
                td = td.add(debit);
                bean1.setFinalbalance(String.valueOf(saldo.add(tempcredit.subtract(tempdebit))));
                list.add(bean1);
            }
        }
        catch (Exception preparedStatement3) {
            // empty catch block
        }
        Dealer_Payment_Bean bean2 = new Dealer_Payment_Bean();
        bean2.setInitialbalance(saldo.toString());
        bean2.setFinalbalance(String.valueOf(saldo.add(tempcredit.subtract(tempdebit))));
        if (!cond.equals("")) {
            bean2.setDelader(bean.getDelader());
        }
        try {
            bean2.setFrom_date(bean.getFrom_date());
            bean2.setTo_date(bean.getTo_date());
        }
        catch (Exception exception) {
            // empty catch block
        }
        list.add(bean2);
        return list;
    }

    public static List<Dealer_Payment_Bean> fetchCreditDebitNoteCust(Dealer_Payment_Bean bean) throws Exception {
        String cond;
        ArrayList<Dealer_Payment_Bean> list;
        Connection con;
        block7: {
            DBConnection connection = new DBConnection();
            con = connection.getConnection();
            list = new ArrayList<Dealer_Payment_Bean>();
            cond = "";
            try {
                if (bean.getBankname().equals("") || bean.getBankname().equals(null)) break block7;
                String s = "";
                try {
                    s = bean.getBankname();
                    s = s.substring(s.indexOf("(") + 1);
                    s = s.substring(0, s.indexOf(")"));
                }
                catch (Exception e) {
                    s = "";
                }
                cond = " and customer_id='" + s + "' ";
            }
            catch (Exception s) {
                // empty catch block
            }
        }
        try {
            System.out.println(">>>>1");
            PreparedStatement preparedStatement3 = con.prepareStatement("SELECT *  FROM custcreditdebitnote WHERE    date BETWEEN ? AND ? " + cond + " order by custcreditdebitnote.date ");
            System.out.println(">>>>2");
            preparedStatement3.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getFrom_date().replace("/", "-")) + " 00:00:00"));
            preparedStatement3.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getTo_date().replace("/", "-")) + " 00:00:00"));
            System.out.println(preparedStatement3);
            ResultSet resultSet3 = preparedStatement3.executeQuery();
            while (resultSet3.next()) {
                Dealer_Payment_Bean bean1 = new Dealer_Payment_Bean();
                bean1.setSale_date(CoreData.getDateFormatAsUser(resultSet3.getString("date")));
                bean1.setRemark(resultSet3.getString("nariation"));
                bean1.setDocumentsno(resultSet3.getString("doc_no"));
                bean1.setType(resultSet3.getString("cdtype"));
                bean1.setAmount(resultSet3.getString("amount"));
                bean1.setCust_id(resultSet3.getString("customer_id"));
                bean1.setCust_name(resultSet3.getString("customer_name"));
                bean1.setRefno(resultSet3.getString("refno"));
                list.add(bean1);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return list;
    }

    public static List<Dealer_Payment_Bean> fetchCreditDebitNoteSup(Dealer_Payment_Bean bean) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<Dealer_Payment_Bean> list = new ArrayList<Dealer_Payment_Bean>();
        try {
            String cond;
            block7: {
                cond = "";
                try {
                    if (bean.getBankname().equals("") || bean.getBankname().equals(null)) break block7;
                    String s = "";
                    try {
                        s = bean.getBankname();
                        s = s.substring(s.indexOf("(") + 1);
                        s = s.substring(0, s.indexOf(")"));
                    }
                    catch (Exception e) {
                        s = "";
                    }
                    cond = " and customer_id='" + s + "' ";
                }
                catch (Exception s) {
                    // empty catch block
                }
            }
            System.out.println(">>>>1");
            PreparedStatement preparedStatement3 = con.prepareStatement("SELECT *  FROM suppliercreditdebitnote WHERE    date BETWEEN ? AND ? " + cond + " order by suppliercreditdebitnote.date ");
            System.out.println(">>>>2");
            preparedStatement3.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getFrom_date().replace("/", "-")) + " 00:00:00"));
            preparedStatement3.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(bean.getTo_date().replace("/", "-")) + " 00:00:00"));
            System.out.println(preparedStatement3);
            ResultSet resultSet3 = preparedStatement3.executeQuery();
            while (resultSet3.next()) {
                Dealer_Payment_Bean bean1 = new Dealer_Payment_Bean();
                bean1.setSale_date(CoreData.getDateFormatAsUser(resultSet3.getString("date")));
                bean1.setRemark(resultSet3.getString("nariation"));
                bean1.setDocumentsno(resultSet3.getString("doc_no"));
                bean1.setType(resultSet3.getString("cdtype"));
                bean1.setAmount(resultSet3.getString("amount"));
                bean1.setCust_id(resultSet3.getString("customer_id"));
                bean1.setCust_name(resultSet3.getString("customer_name"));
                bean1.setRefno(resultSet3.getString("refno"));
                list.add(bean1);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return list;
    }

    public static List<Dealer_Payment_Bean> fetchChequeLinkSup(Dealer_Payment_Bean dpb) throws IOException, SQLException {
        ArrayList<Dealer_Payment_Bean> list2 = new ArrayList<Dealer_Payment_Bean>();
        try {
            String cond1;
            String cond;
            block9: {
                cond = "";
                cond1 = "";
                try {
                    if (dpb.getChequeno().equals("") || dpb.getChequeno().equals(null)) break block9;
                    String s = "";
                    try {
                        s = dpb.getChequeno();
                    }
                    catch (Exception e) {
                        s = "";
                    }
                    cond1 = " and check_no='" + s + "' ";
                }
                catch (Exception s) {
                    // empty catch block
                }
            }
            try {
                String[] parts = dpb.getDealer_id().split("~");
                String s = parts[1];
                cond1 = " and lrform_paymentv.supplierid='" + s + "' ";
            }
            catch (Exception parts) {
                // empty catch block
            }
            DBConnection connection = new DBConnection();
            Connection con = connection.getConnection();
            PreparedStatement pst2 = con.prepareStatement("select *,supplier_payment_details.invoiceno as inv from lrform_paymentv,supplier_payment_details where lrform_paymentv.Invoiceno=supplier_payment_details.voucherno and lrform_paymentv.date BETWEEN ? and ? and pay_mode='3' " + cond + cond1);
            pst2.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dpb.getFrom_date().replace("/", "-")) + " 00:00:00"));
            pst2.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dpb.getTo_date().replace("/", "-")) + " 00:00:00"));
            System.out.println("SQL:" + pst2);
            ResultSet rs = pst2.executeQuery();
            while (rs.next()) {
                Dealer_Payment_Bean dpb1 = new Dealer_Payment_Bean();
                dpb1.setVoucher_no(rs.getString("voucherno"));
                dpb1.setDate1(rs.getString("date"));
                dpb1.setBankname(rs.getString("suppliername"));
                dpb1.setIcr_no(rs.getString("check_no"));
                dpb1.setAmount(rs.getString("paidamount"));
                dpb1.setRemark(rs.getString("inv"));
                list2.add(dpb1);
            }
        }
        catch (Exception ex) {
            System.out.println("error" + ex.getMessage());
        }
        return list2;
    }

    public static List<Dealer_Payment_Bean> fetchChequeLinkCust(Dealer_Payment_Bean dpb) {
        ArrayList<Dealer_Payment_Bean> list2 = new ArrayList<Dealer_Payment_Bean>();
        try {
            String cond1;
            String cond;
            block9: {
                cond = "";
                cond1 = "";
                try {
                    if (dpb.getChequeno().equals("") || dpb.getChequeno().equals(null)) break block9;
                    String s = "";
                    try {
                        s = dpb.getChequeno();
                    }
                    catch (Exception e) {
                        s = "";
                    }
                    cond1 = " and check_no='" + s + "' ";
                }
                catch (Exception s) {
                    // empty catch block
                }
            }
            try {
                String[] parts = dpb.getDealer_id().split("~");
                String s = parts[1];
                cond1 = " and suppcode='" + s + "' ";
            }
            catch (Exception parts) {
                // empty catch block
            }
            DBConnection connection = new DBConnection();
            Connection con = connection.getConnection();
            PreparedStatement pst2 = con.prepareStatement("select *,customer_payment_details.invoiceno as inv from customerpayment,customer_payment_details where customerpayment.Invoiceno=customer_payment_details.voucherno and customerpayment.date BETWEEN ? and ? and pay_mode='3' " + cond + cond1 + " group by voucherno ");
            pst2.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dpb.getFrom_date().replace("/", "-")) + " 00:00:00"));
            pst2.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dpb.getTo_date().replace("/", "-")) + " 00:00:00"));
            System.out.println("SQL:" + pst2);
            ResultSet rs = pst2.executeQuery();
            while (rs.next()) {
                Dealer_Payment_Bean dpb1 = new Dealer_Payment_Bean();
                dpb1.setVoucher_no(rs.getString("voucherno"));
                dpb1.setDate1(rs.getString("date"));
                dpb1.setBankname(rs.getString("suppliername"));
                dpb1.setIcr_no(rs.getString("check_no"));
                dpb1.setAmount(rs.getString("paidamount"));
                dpb1.setRemark(rs.getString("invoiceno"));
                list2.add(dpb1);
            }
        }
        catch (Exception ex) {
            System.out.println("error" + ex.getMessage());
        }
        return list2;
    }

    public List<expenses_Bean> Print44(String voucher_no) throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<expenses_Bean> report = new ArrayList<expenses_Bean>();
        String stringValue1 = "";
        String a = "select * from expenses where voucher_no=? ";
        PreparedStatement pst1 = con.prepareStatement(a);
        pst1.setString(1, voucher_no);
        System.out.println(pst1);
        ResultSet rs = pst1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        int v = 0;
        while (rs.next()) {
            SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
            expenses_Bean bean1 = new expenses_Bean();
            bean1.setVoucher_no(rs.getString(2));
            bean1.setExppart(rs.getString("exppart"));
            bean1.setPaid_amt(rs.getString("amount"));
            bean1.setTotal_amt("" + totalamount);
            bean1.setDealer_code(rs.getString("stcode"));
            bean1.setRemark(rs.getString(6));
            try {
                String date1 = rs.getString(4);
                bean1.setPayment_date(CoreData.getDateFormatAsUser(date1));
            }
            catch (Exception e) {
                bean1.setPayment_date("");
            }
            String aa = "select * from emp_master where emp_id='" + rs.getString("stcode") + "' ";
            PreparedStatement pst11 = con.prepareStatement(aa);
            System.out.println(pst11);
            ResultSet rsa = pst11.executeQuery();
            if (rsa.next()) {
                bean1.setTocounter(rsa.getString("emp_name"));
                bean1.setChkno3(rsa.getString("mobile_no"));
            }
            bean1.setSno(++v);
            report.add(bean1);
        }
        return report;
    }

    public List<expenses_Bean> ChequePrint(String voucher_no) throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<expenses_Bean> report = new ArrayList<expenses_Bean>();
        String stringValue1 = "";
        String a = "select * from expenses where voucher_no=? ";
        PreparedStatement pst1 = con.prepareStatement(a);
        pst1.setString(1, voucher_no);
        System.out.println(pst1);
        ResultSet rs = pst1.executeQuery();
        while (rs.next()) {
            expenses_Bean bean1 = new expenses_Bean();
            bean1.setVoucher_no(rs.getString(2));
            bean1.setAmount(rs.getString("amount"));
            bean1.setDate(rs.getString("chequedate"));
            bean1.setBankname(rs.getString("chequebank"));
            bean1.setCheque_no(rs.getString("chequeno"));
            String aa = "select * from emp_master where emp_id='" + rs.getString("stcode") + "' ";
            PreparedStatement pst11 = con.prepareStatement(aa);
            System.out.println(pst11);
            ResultSet rsa = pst11.executeQuery();
            if (rsa.next()) {
                bean1.setName(rsa.getString("emp_name"));
            }
            report.add(bean1);
        }
        return report;
    }

    public String insertcustcreditdebitnote(Dealer_Payment_Bean dpb, LoginBean bean) {
        String response = "";
        try {
            String s = "";
            DBConnection connection = new DBConnection();
            Connection conn = connection.getConnection();
            String stringValue = "";
            int len = 0;
            PreparedStatement preparedStatement1 = conn.prepareStatement("SELECT * FROM  custcreditdebitnote");
            ResultSet resultSet1 = preparedStatement1.executeQuery();
            while (resultSet1.next()) {
                ++len;
            }
            int size = len + 1;
            stringValue = String.valueOf(size);
            stringValue = stringValue.length() == 1 ? "CUST/CREDEB/000" + stringValue : (stringValue.length() == 2 ? "CUST/CREDEB/00" + stringValue : (stringValue.length() == 3 ? "CUST/CREDEB/0" + stringValue : "CUST/CREDEB/" + stringValue));
            dpb.setVoucher_no(stringValue);
            try {
                s = dpb.getDealer_code();
                s = s.substring(s.indexOf("(") + 1);
                s = s.substring(0, s.indexOf(")"));
            }
            catch (Exception e) {
                s = "";
            }
            String name = null;
            try {
                String aa = "select * from customer_master where cust_id='" + s + "' ";
                PreparedStatement pst11 = conn.prepareStatement(aa);
                name = "";
                System.out.println(pst11);
                ResultSet rsa = pst11.executeQuery();
                if (rsa.next()) {
                    name = rsa.getString("cust_name");
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
            int q = 0;
            String a4 = "insert into custcreditdebitnote(doc_no,date,nariation,cdtype,amount,refno,customer_id,customer_name) values(?,?,?,?,?,?,?,?)";
            PreparedStatement pst4 = conn.prepareStatement(a4);
            pst4.setString(1, stringValue);
            pst4.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            pst4.setString(3, dpb.getRemark());
            pst4.setString(4, dpb.getType());
            pst4.setString(5, dpb.getDealer_payment_amt());
            pst4.setString(6, dpb.getRefno());
            pst4.setString(7, s);
            pst4.setString(8, name);
            q = pst4.executeUpdate();
            if (dpb.getType().equals("Debit")) {
                PreparedStatement pst31 = conn.prepareStatement("Insert into customercreditdebit(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name) VALUES ('" + s + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Debit Note','101','Debit','" + dpb.getDealer_payment_amt() + "','" + name + "')");
                System.out.println(pst31);
                int n = pst31.executeUpdate();
            } else {
                PreparedStatement pst31 = conn.prepareStatement("Insert into customercreditdebit(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name) VALUES ('" + s + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Credit Note','201','Credit','" + dpb.getDealer_payment_amt() + "','" + name + "')");
                System.out.println(pst31);
                int n = pst31.executeUpdate();
            }
            response = "success";
        }
        catch (Exception e) {
            response = "fail";
        }
        return response;
    }

    public String insertsupcreditdebitnote(Dealer_Payment_Bean dpb, LoginBean bean) {
        String response = "";
        try {
            String s = "";
            DBConnection connection = new DBConnection();
            Connection conn = connection.getConnection();
            String stringValue = "";
            int len = 0;
            PreparedStatement preparedStatement1 = conn.prepareStatement("SELECT * FROM  suppliercreditdebitnote");
            ResultSet resultSet1 = preparedStatement1.executeQuery();
            while (resultSet1.next()) {
                ++len;
            }
            int size = len + 1;
            stringValue = String.valueOf(size);
            stringValue = stringValue.length() == 1 ? "SUP/CREDEB/000" + stringValue : (stringValue.length() == 2 ? "SUP/CREDEB/00" + stringValue : (stringValue.length() == 3 ? "SUP/CREDEB/0" + stringValue : "SUP/CREDEB/" + stringValue));
            dpb.setVoucher_no(stringValue);
            try {
                s = dpb.getDealer_code();
                s = s.substring(s.indexOf("(") + 1);
                s = s.substring(0, s.indexOf(")"));
            }
            catch (Exception e) {
                s = "";
            }
            String name = null;
            try {
                String aa = "select * from company_master where company_id='" + s + "' ";
                PreparedStatement pst11 = conn.prepareStatement(aa);
                name = "";
                System.out.println(pst11);
                ResultSet rsa = pst11.executeQuery();
                if (rsa.next()) {
                    name = rsa.getString("company_name");
                }
            }
            catch (Exception e) {
                e.printStackTrace();
            }
            int q = 0;
            String a4 = "insert into suppliercreditdebitnote(doc_no,date,nariation,cdtype,amount,refno,customer_id,customer_name) values(?,?,?,?,?,?,?,?)";
            PreparedStatement pst4 = conn.prepareStatement(a4);
            pst4.setString(1, stringValue);
            pst4.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            pst4.setString(3, dpb.getRemark());
            pst4.setString(4, dpb.getType());
            pst4.setString(5, dpb.getDealer_payment_amt());
            pst4.setString(6, dpb.getRefno());
            pst4.setString(7, s);
            pst4.setString(8, name);
            q = pst4.executeUpdate();
            if (dpb.getType().equals("Debit")) {
                PreparedStatement pst31 = conn.prepareStatement("Insert into creditdebitreportv(Dealercode,Date,Documentsno,Remark,Typecode,type,Amount,Name) VALUES ('" + s + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Debit Note','101','Debit','" + dpb.getDealer_payment_amt() + "','" + name + "')");
                System.out.println(pst31);
                int n = pst31.executeUpdate();
            } else {
                PreparedStatement pst31 = conn.prepareStatement("Insert into creditdebitreportv(Dealercode,Date,Documentsno,Remark,Typecode,type,Amount,Name) VALUES ('" + s + "','" + CoreData.getDateFormatAsDb(dpb.getPayment_date()) + "','" + stringValue + "','Credit Note','201','Credit','" + dpb.getDealer_payment_amt() + "','" + name + "')");
                System.out.println(pst31);
                int n = pst31.executeUpdate();
            }
            response = "success";
        }
        catch (Exception e) {
            response = "fail";
        }
        return response;
    }

    public String InsertDepositWithraw(Dealer_Payment_Bean dpb, LoginBean bean) {
        String response = "";
        try {
            PreparedStatement pst44;
            String a44;
            String s = "";
            DBConnection connection = new DBConnection();
            Connection conn = connection.getConnection();
            String stringValue = "DEP/WIT/BT/0001";
            int len = 0;
            PreparedStatement preparedStatement1 = conn.prepareStatement("SELECT * FROM  DepositWithraw");
            ResultSet resultSet1 = preparedStatement1.executeQuery();
            while (resultSet1.next()) {
                ++len;
            }
            int size = len + 1;
            stringValue = String.valueOf(size);
            stringValue = stringValue.length() == 1 ? "DEP/WIT/BT/000" + stringValue : (stringValue.length() == 2 ? "DEP/WIT/BT/00" + stringValue : (stringValue.length() == 3 ? "DEP/WIT/BT/0" + stringValue : "DEP/WIT/BT/" + stringValue));
            dpb.setVoucher_no(stringValue);
            String s4 = "insert into DepositWithraw(doc_no,date,type,amount,remark,paymode,bankname,chequeno,chequedate,chequeamount,transactionid,netamount,destbankname,chequebank) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement pst = conn.prepareStatement(s4);
            pst.setString(1, stringValue);
            try {
                pst.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
            }
            catch (Exception e) {
                pst.setString(2, null);
            }
            if (dpb.getType().equals("1")) {
                pst.setString(3, "Deposit");
            }
            if (dpb.getType().equals("2")) {
                pst.setString(3, "Withdraw");
            }
            if (dpb.getType().equals("3")) {
                pst.setString(3, "Bank Transfer");
            }
            pst.setString(4, dpb.getDealer_payment_amt());
            pst.setString(5, dpb.getRemark());
            pst.setString(6, dpb.getPaymod());
            pst.setString(7, dpb.getBankname1());
            pst.setString(8, dpb.getCheque_no());
            pst.setString(9, CoreData.getDateFormatAsDb(dpb.getCheque_date()));
            pst.setString(10, dpb.getCheque_amt());
            pst.setString(11, dpb.getTranscation_id());
            pst.setString(12, dpb.getNet_amount());
            pst.setString(13, dpb.getBankname22());
            pst.setString(14, dpb.getBankname());
            int q12 = pst.executeUpdate();
            if (dpb.getType().equals("1")) {
                a44 = "insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark) values(?,?,?,?,?,?)";
                pst44 = conn.prepareStatement(a44);
                pst44.setString(1, stringValue);
                try {
                    pst44.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                }
                catch (Exception e) {
                    pst44.setString(2, null);
                }
                pst44.setString(3, dpb.getBankname1());
                pst44.setString(4, "Credit");
                pst44.setString(5, dpb.getDealer_payment_amt());
                pst44.setString(6, dpb.getRemark());
                System.out.println("Sql:" + pst44);
                int e = pst44.executeUpdate();
            }
            if (dpb.getType().equals("2")) {
                System.out.println("1");
                a44 = "insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark) values(?,?,?,?,?,?)";
                pst44 = conn.prepareStatement(a44);
                pst44.setString(1, stringValue);
                try {
                    pst44.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                }
                catch (Exception e) {
                    pst44.setString(2, null);
                }
                pst44.setString(3, dpb.getBankname1());
                pst44.setString(4, "Debit");
                pst44.setString(5, dpb.getDealer_payment_amt());
                pst44.setString(6, dpb.getRemark());
                System.out.println("Sql:" + pst44);
                int e = pst44.executeUpdate();
            }
            if (dpb.getType().equals("3")) {
                a44 = "insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark) values(?,?,?,?,?,?)";
                pst44 = conn.prepareStatement(a44);
                pst44.setString(1, stringValue);
                try {
                    pst44.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                }
                catch (Exception e) {
                    pst44.setString(2, null);
                }
                pst44.setString(3, dpb.getBankname1());
                pst44.setString(4, "Debit");
                pst44.setString(5, dpb.getDealer_payment_amt());
                pst44.setString(6, dpb.getRemark());
                System.out.println("Sql:" + pst44);
                int q = pst44.executeUpdate();
                String a4 = "insert into bank_ledger(doc_no,date,account_name,cdtype,amount,remark) values(?,?,?,?,?,?)";
                PreparedStatement pst4 = conn.prepareStatement(a4);
                pst4.setString(1, stringValue);
                try {
                    pst4.setString(2, CoreData.getDateFormatAsDb(dpb.getPayment_date()));
                }
                catch (Exception e) {
                    pst4.setString(2, null);
                }
                pst4.setString(3, dpb.getBankname22());
                pst4.setString(4, "Credit");
                pst4.setString(5, dpb.getDealer_payment_amt());
                pst4.setString(6, dpb.getRemark());
                System.out.println("Sql:" + pst4);
                int n = pst4.executeUpdate();
            }
            response = "success";
        }
        catch (Exception e) {
            response = "fail";
        }
        return response;
    }
}

