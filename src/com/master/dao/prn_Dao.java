/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.purchase_bean;
import com.master.util.AmtInWord;
import com.master.util.CoreData;
import com.master.util.EnglishNumberToWords;
import com.master.util.SystemDateTime;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

public class prn_Dao {
    int pay_cash = 0;
    int pay_cheque = 0;
    int pay_credit = 0;
    static DBConnection connection = new DBConnection();

    public List<purchase_bean> prodd(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection conn = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement3 = conn.prepareStatement("select dist_name,mobile_no,date,DC_no,total from stock_form where date between ? and ?");
        purchase_bean bean = new purchase_bean();
        System.out.println("preparedStatement3 " + preparedStatement3);
        preparedStatement3.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement3.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement3 " + preparedStatement3);
        ResultSet rs11 = preparedStatement3.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        while (rs11.next()) {
            bean = new purchase_bean();
            bean.setDist_name(rs11.getString("dist_name"));
            bean.setMobile_no(rs11.getString("mobile_no"));
            bean.setDate(rs11.getString("date"));
            bean.setDC_no(rs11.getString("DC_no"));
            bean.setTotal(rs11.getString("total"));
            try {
                totalamount = totalamount.add(rs11.getBigDecimal(5));
            }
            catch (Exception exception) {
                // empty catch block
            }
            bean.setTotalamount1("" + totalamount);
            report.add(bean);
        }
        System.out.println("report size " + report.size());
        return report;
    }

    public List<purchase_bean> prodd1(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv ,date, invtype from invoice where  date between ? and ?");
        purchase_bean bean = new purchase_bean();
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        ResultSet rs11 = preparedStatement1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        Double tparts = 0.0;
        Double tlabour = 0.0;
        Double tlabourwct = 0.0;
        Double tot = 0.0;
        while (rs11.next()) {
            purchase_bean bean1 = new purchase_bean();
            if (rs11.getString("invtype").equals("sgst")) {
                PreparedStatement preparedStatement2 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  group by  invoice_no");
                preparedStatement2.setString(1, rs11.getString("inv"));
                ResultSet rs22 = preparedStatement2.executeQuery();
                if (rs22.next()) {
                    try {
                        bean1.setTotalamtparts("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    try {
                        tparts = tparts + Double.parseDouble(rs22.getString("nmt"));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                PreparedStatement preparedStatement5 = con.prepareStatement("select SUM(sgstamount) as nmt ,net_amt FROM invoice_tax_details WHERE invoice_no=? group by  invoice_no");
                preparedStatement5.setString(1, rs11.getString("inv"));
                ResultSet rs55 = preparedStatement5.executeQuery();
                if (rs55.next()) {
                    try {
                        bean1.setTotalamtlabour("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    try {
                        tlabour = tlabour + Double.parseDouble(rs55.getString("nmt"));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
            }
            if (rs11.getString("invtype").equals("igst")) {
                PreparedStatement preparedStatement3 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  group by  invoice_no");
                preparedStatement3.setString(1, rs11.getString("inv"));
                System.out.println("preparedStatement3 " + preparedStatement3);
                ResultSet rs33 = preparedStatement3.executeQuery();
                if (rs33.next()) {
                    try {
                        System.out.println("total labour wct" + rs33.getString("nmt"));
                        bean1.setTotalamtlabourwct("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    try {
                        tlabourwct = tlabourwct + Double.parseDouble(rs33.getString("nmt"));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
            }
            PreparedStatement preparedStatement4 = con.prepareStatement("select SUM(net_amt) as nmt FROM invoice_tax_details WHERE invoice_no=? group by  invoice_no");
            preparedStatement4.setString(1, rs11.getString("inv"));
            ResultSet rs44 = preparedStatement4.executeQuery();
            if (rs44.next()) {
                try {
                    bean1.setTotalnetamt("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    tot = tot + Double.parseDouble(rs44.getString("nmt"));
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
            bean1.setInvoice_no(rs11.getString("inv"));
            bean1.setTparts("" + Math.round(tparts));
            bean1.setTlabour("" + Math.round(tlabour));
            bean1.setTlabourwct("" + Math.round(tlabourwct));
            bean1.setTot("" + Math.round(tot));
            report.add(bean1);
        }
        return report;
    }

    public List<purchase_bean> prodd2(String from_date, String to_date1, String mode) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = null;
        if (mode.equals("Cash")) {
            preparedStatement1 = con.prepareStatement("select date,job_card_no,invoice_no,vehicle_no,total,pay_mode,paybycash as tot from invoice where date between ? and ? and pay_mode IN('CASH','CARDANDCASH','partpaymentcash~CASH','PARTPAYMENT','INSURANCE','')");
        } else if (mode.equals("Cheque")) {
            preparedStatement1 = con.prepareStatement("select date,job_card_no,invoice_no,vehicle_no,total,pay_mode,paybycheque as tot  from invoice where date between ? and ? and pay_mode IN('CHEQUE','partpaymentcheque~CHEQUE','partpaymentcash~CASH')");
        } else if (mode.equals("Card")) {
            preparedStatement1 = con.prepareStatement("select date,job_card_no,invoice_no,vehicle_no,total,pay_mode,paybycredit  as tot  from invoice where date between ? and ? and pay_mode IN('CARD','partpaymentcard~CARD','partpaymentcash~CASH','CREDIT','CREDITCARD','CARDANDCASH')");
        }
        purchase_bean bean = new purchase_bean();
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        ResultSet rs11 = preparedStatement1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        double ttamount = 0.0;
        while (rs11.next()) {
            bean = new purchase_bean();
            bean.setDate(rs11.getString("date"));
            bean.setJob_card_no(rs11.getString("job_card_no"));
            bean.setInvoice_no(rs11.getString("invoice_no"));
            bean.setVechicle_no(rs11.getString("vehicle_no"));
            try {
                bean.setTotal("" + Math.round(Double.parseDouble(rs11.getString("tot"))));
                bean.setPay_mode(rs11.getString("pay_mode"));
                totalamount = totalamount.add(rs11.getBigDecimal("tot"));
                ttamount = totalamount.doubleValue();
                bean.setTotalamount1("" + Math.round(ttamount));
            }
            catch (Exception exception) {
                // empty catch block
            }
            PreparedStatement preparedStatement3 = con.prepareStatement("select cust_name from customer_master where cust_id=?");
            preparedStatement3.setString(1, rs11.getString("vehicle_no"));
            ResultSet rs33 = preparedStatement3.executeQuery();
            if (rs33.next()) {
                bean.setCust_name(rs33.getString("cust_name"));
            }
            report.add(bean);
        }
        return report;
    }

    public List<purchase_bean> tax(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select invoice_no,date from invoice where date between ? and ?");
        System.out.println("preparedStatement1 " + preparedStatement1);
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        ResultSet rs11 = preparedStatement1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        while (rs11.next()) {
            PreparedStatement preparedStatement1x5;
            ResultSet rs11x5;
            PreparedStatement preparedStatement1x4;
            ResultSet rs11x4;
            PreparedStatement preparedStatement1x3;
            ResultSet rs11x3;
            PreparedStatement preparedStatement1x2;
            ResultSet rs11x2;
            PreparedStatement preparedStatement1x1;
            ResultSet rs11x1;
            purchase_bean bean = new purchase_bean();
            bean.setInvoice_no(rs11.getString(1));
            bean.setDate(CoreData.getDateFormatAsUser(rs11.getString(2)));
            PreparedStatement preparedStatement1x = con.prepareStatement("select tax_amt  from invoice_tax_collection where tax_type='VAT 5.5%:' and  invoice_no='" + rs11.getString(1) + "'");
            ResultSet rs11x = preparedStatement1x.executeQuery();
            if (rs11x.next()) {
                bean.setVat1(rs11x.getString(1));
            }
            if ((rs11x1 = (preparedStatement1x1 = con.prepareStatement("select tax_amt  from invoice_tax_collection where tax_type='VAT 12.5%:'  and invoice_no='" + rs11.getString(1) + "'")).executeQuery()).next()) {
                bean.setVat2(rs11x1.getString(1));
            }
            if ((rs11x2 = (preparedStatement1x2 = con.prepareStatement("select tax_amt  from invoice_tax_collection where tax_type='SERVICE TAX 14%:'  and invoice_no='" + rs11.getString(1) + "'")).executeQuery()).next()) {
                bean.setVat3(rs11x2.getString(1));
            }
            if ((rs11x3 = (preparedStatement1x3 = con.prepareStatement("select tax_amt  from invoice_tax_collection where tax_type='SERVICE TAX 14% on 25% of D/P:'  and invoice_no='" + rs11.getString(1) + "'")).executeQuery()).next()) {
                bean.setVat4(rs11x3.getString(1));
            }
            if ((rs11x4 = (preparedStatement1x4 = con.prepareStatement("select tax_amt  from invoice_tax_collection where tax_type='VAT @ 12.5% on 75% of D/P:'  and invoice_no='" + rs11.getString(1) + "'")).executeQuery()).next()) {
                bean.setVat5(rs11x4.getString(1));
            }
            if ((rs11x5 = (preparedStatement1x5 = con.prepareStatement("select tax_amt  from invoice_tax_collection where tax_type='SWATCH BHARAT CESS 0.5%:' and invoice_no='" + rs11.getString(1) + "'")).executeQuery()).next()) {
                bean.setVat6(rs11x5.getString(1));
            }
            try {
                totalamount = totalamount.add(rs11.getBigDecimal(2));
            }
            catch (Exception exception) {
                // empty catch block
            }
            bean.setTotalamount1("" + totalamount);
            report.add(bean);
        }
        System.out.println("report size " + report.size());
        return report;
    }

    public List<purchase_bean> tax_detail_report(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select date,job_card_no,invoice_no,vehicle_no from invoice where date between ? and ?");
        purchase_bean bean = new purchase_bean();
        System.out.println("preparedStatement1 " + preparedStatement1);
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement1 " + preparedStatement1);
        ResultSet rs11 = preparedStatement1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        while (rs11.next()) {
            bean = new purchase_bean();
            bean.setDate(rs11.getString(1));
            bean.setJob_card_no(rs11.getString(2));
            bean.setInvoice_no(rs11.getString(3));
            bean.setVechicle_no(rs11.getString(4));
            PreparedStatement preparedStatement2 = con.prepareStatement("select type,tax_amt_percent from invoice_tax_details where invoice_no=?");
            preparedStatement2.setString(1, rs11.getString("invoice_no"));
            ResultSet rs22 = preparedStatement2.executeQuery();
            if (rs22.next()) {
                bean.setType(rs22.getString(1));
                bean.setTax_amt(rs22.getString(2));
                try {
                    totalamount = totalamount.add(rs22.getBigDecimal(2));
                }
                catch (Exception exception) {
                    // empty catch block
                }
                bean.setTotalamount1("" + totalamount);
            }
            PreparedStatement preparedStatement3 = con.prepareStatement("select cust_name from customer_master where vehicle_no=?");
            preparedStatement3.setString(1, rs11.getString("vehicle_no"));
            ResultSet rs33 = preparedStatement3.executeQuery();
            if (rs33.next()) {
                bean.setCust_name(rs33.getString(1));
            }
            report.add(bean);
        }
        System.out.println("report size " + report.size());
        return report;
    }

    public List<purchase_bean> estimate_search(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select cust_name,cust_address,mobile_no,vechical_no,date,est_id from estimate where date between ? and ?");
        purchase_bean bean = new purchase_bean();
        System.out.println("preparedStatement1 " + preparedStatement1);
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement1 " + preparedStatement1);
        ResultSet rs11 = preparedStatement1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        while (rs11.next()) {
            bean = new purchase_bean();
            bean.setCust_name(rs11.getString(1));
            bean.setCust_address(rs11.getString(2));
            bean.setMobile_no(rs11.getString(3));
            bean.setVechicle_no(rs11.getString(4));
            bean.setDate(rs11.getString(5));
            PreparedStatement preparedStatement2 = con.prepareStatement("select net from estimate_details where estimate_id=?");
            preparedStatement2.setString(1, rs11.getString("est_id"));
            System.out.println("preparedStatement2 " + preparedStatement2);
            ResultSet rs22 = preparedStatement2.executeQuery();
            if (rs22.next()) {
                bean.setTotal(rs22.getString(1));
                try {
                    totalamount = totalamount.add(rs22.getBigDecimal(1));
                }
                catch (Exception exception) {
                    // empty catch block
                }
                bean.setTotalamount1("" + totalamount);
            }
            report.add(bean);
        }
        System.out.println("report size " + report.size());
        return report;
    }

    public List<purchase_bean> invoice_report(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement3 = con.prepareStatement("select paybycash from invoice where date between ? and ? and pay_mode='CASH'");
        purchase_bean bean = new purchase_bean();
        System.out.println("preparedStatement3 " + preparedStatement3);
        preparedStatement3.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement3.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement3 " + preparedStatement3);
        ResultSet rs11 = preparedStatement3.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        while (rs11.next()) {
            bean = new purchase_bean();
            this.pay_cash += rs11.getInt(1);
        }
        PreparedStatement preparedStatement4 = con.prepareStatement("select paybycheque from invoice where date between ? and ? and pay_mode='CHEQUE'");
        System.out.println("preparedStatement3 " + preparedStatement3);
        preparedStatement4.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement4.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement4 " + preparedStatement4);
        ResultSet rs22 = preparedStatement4.executeQuery();
        while (rs22.next()) {
            this.pay_cheque += rs22.getInt(1);
        }
        PreparedStatement preparedStatement5 = con.prepareStatement("select paybycredit from invoice where date between ? and ? and pay_mode='CREDIT'");
        System.out.println("preparedStatement5 " + preparedStatement5);
        preparedStatement5.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement5.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement5 " + preparedStatement5);
        ResultSet rs33 = preparedStatement5.executeQuery();
        while (rs33.next()) {
            this.pay_credit += rs33.getInt(1);
        }
        bean.setPaybycredit("" + this.pay_credit);
        bean.setPaybycheque("" + this.pay_cheque);
        bean.setPaybycash("" + this.pay_cash);
        report.add(bean);
        return report;
    }

    public purchase_bean prodd122(String datefrom, String dateto) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList report = new ArrayList();
        PreparedStatement preparedStatement1 = con.prepareStatement("select  sum(paybycash) as tot from  invoice where date  between ? and ? ");
        purchase_bean bean = new purchase_bean();
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println(preparedStatement1 + "preparedStatement1");
        ResultSet rs11 = preparedStatement1.executeQuery();
        String totalamount = "";
        if (rs11.next()) {
            bean.setPaybycashtotal("" + Math.round(Double.parseDouble(rs11.getString("tot"))));
        } else {
            bean.setPaybycashtotal("0.0");
        }
        PreparedStatement preparedStatement12 = con.prepareStatement("select  sum(paybycheque) as tot from  invoice  where  date  between ? and ? ");
        preparedStatement12.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement12.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println(preparedStatement12 + "preparedStatement12");
        ResultSet rs112 = preparedStatement12.executeQuery();
        if (rs112.next()) {
            bean.setPaybychequetotal("" + Math.round(Double.parseDouble(rs112.getString("tot"))));
        } else {
            bean.setPaybychequetotal("0.0");
        }
        PreparedStatement preparedStatement123 = con.prepareStatement("select  sum(paybycredit) as tot from  invoice  where  date between ? and ? ");
        preparedStatement123.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement123.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println(preparedStatement123 + "preparedStatement123");
        ResultSet rs1123 = preparedStatement123.executeQuery();
        if (rs1123.next()) {
            bean.setPaybycardtotal("" + Math.round(Double.parseDouble(rs1123.getString("tot"))));
        } else {
            bean.setPaybycardtotal("0.0");
        }
        return bean;
    }

    public purchase_bean tax22(String datefrom, String dateto) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList report = new ArrayList();
        purchase_bean bean = new purchase_bean();
        PreparedStatement preparedStatement1 = con.prepareStatement("select date,vat_percent,SUM(tax_amt_percent)as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and vat_percent='5' and date BETWEEN ? and ? GROUP BY vat_percent");
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement1 " + preparedStatement1);
        ResultSet rs11 = preparedStatement1.executeQuery();
        if (rs11.next()) {
            bean.setVat1(rs11.getString("tot1"));
            System.out.println(rs11.getString("tot1"));
        }
        PreparedStatement preparedStatement2 = con.prepareStatement("select date,vat_percent,SUM(tax_amt_percent)as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and vat_percent='12' and date BETWEEN ? and ? GROUP BY vat_percent");
        preparedStatement2.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement2.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement2 " + preparedStatement2);
        ResultSet rs22 = preparedStatement2.executeQuery();
        if (rs22.next()) {
            bean.setVat2(rs22.getString("tot1"));
        }
        PreparedStatement preparedStatement3 = con.prepareStatement("select date,vat_percent,SUM(tax_amt_percent)as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and vat_percent='18' and date BETWEEN ? and ? GROUP BY vat_percent");
        preparedStatement3.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement3.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement3 " + preparedStatement3);
        ResultSet rs33 = preparedStatement3.executeQuery();
        if (rs33.next()) {
            bean.setVat3(rs33.getString("tot1"));
        }
        PreparedStatement preparedStatement33 = con.prepareStatement("select date,vat_percent,SUM(tax_amt_percent)as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and vat_percent='28' and date BETWEEN ? and ? GROUP BY vat_percent");
        preparedStatement33.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement33.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement3 " + preparedStatement33);
        ResultSet rs44 = preparedStatement33.executeQuery();
        if (rs44.next()) {
            bean.setVat4(rs44.getString("tot1"));
        }
        PreparedStatement preparedStatement7 = con.prepareStatement("select date,SUM(tax_amt_percent) as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and date between ? and ? GROUP BY vat_percent");
        preparedStatement7.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement7.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement " + preparedStatement7);
        ResultSet rs77 = preparedStatement7.executeQuery();
        if (rs77.next()) {
            bean.setTotvat(rs77.getString("tot1"));
        }
        return bean;
    }

    public List<purchase_bean> out22() throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        purchase_bean bean = new purchase_bean();
        PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv  from invoice ");
        System.out.println("preparedStatement1 " + preparedStatement1);
        ResultSet rs11 = preparedStatement1.executeQuery();
        String jobcarno = "";
        Double totos = 0.0;
        while (rs11.next()) {
            purchase_bean bean1 = new purchase_bean();
            PreparedStatement preparedStatement2 = con.prepareStatement("select total, vehicle_no,insurance_comp,job_card_no,paid_amount FROM invoice WHERE invoice_no=? ");
            preparedStatement2.setString(1, rs11.getString("inv"));
            ResultSet rs22 = preparedStatement2.executeQuery();
            Double bal = 0.0;
            Double tot = 0.0;
            Double paid = 0.0;
            if (rs22.next()) {
                try {
                    if (!rs22.getString("total").equals("") && !rs22.getString("total").equals(null)) {
                        tot = Double.parseDouble(rs22.getString("total"));
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    if (!rs22.getString("paid_amount").equals("") && !rs22.getString("paid_amount").equals(null)) {
                        paid = Double.parseDouble(rs22.getString("paid_amount"));
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    bean1.setTotalamtparts("" + (tot - paid));
                }
                catch (Exception exception) {
                    // empty catch block
                }
                try {
                    bal = tot - paid;
                }
                catch (Exception exception) {
                    // empty catch block
                }
                jobcarno = rs22.getString("job_card_no");
                bean1.setVechicle_no(rs22.getString("vehicle_no"));
                bean1.setInsurancecompany(rs22.getString("insurance_comp"));
                PreparedStatement preparedStatement21 = con.prepareStatement("select customer_name,model FROM job_card WHERE job_card_no=?");
                preparedStatement21.setString(1, jobcarno);
                ResultSet rs112 = preparedStatement21.executeQuery();
                if (rs112.next()) {
                    bean1.setCust_name(rs112.getString("customer_name"));
                    bean1.setModel(rs112.getString("model"));
                    PreparedStatement preparedStatement212 = con.prepareStatement("select mobile_no FROM customer_master WHERE cust_name=?");
                    preparedStatement212.setString(1, bean1.getCust_name());
                    ResultSet rs1122 = preparedStatement212.executeQuery();
                    if (rs1122.next()) {
                        bean1.setMobile_no(rs1122.getString("mobile_no"));
                    }
                }
            }
            bean1.setInvoice_no(rs11.getString("inv"));
            try {
                if (!(bal > 0.0)) continue;
                totos = totos + bal;
                bean1.setTotalamtlabour("" + totos);
                report.add(bean1);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return report;
    }

    public List<purchase_bean> alert22() throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        purchase_bean bean = new purchase_bean();
        String date = "";
        String jobcarno = "";
        String date4 = "";
        String date2 = "";
        Date olderDate1 = new Date();
        Date olderDate = new Date();
        PreparedStatement preparedStatement3x = con.prepareStatement("select DISTINCT vehicle_no from invoice ");
        ResultSet rs3311x = preparedStatement3x.executeQuery();
        while (rs3311x.next()) {
            PreparedStatement preparedStatement3 = con.prepareStatement("select  invoice_no ,date,owsms from invoice where vehicle_no='" + rs3311x.getString("vehicle_no") + "'   ORDER BY date desc");
            ResultSet rs3311 = preparedStatement3.executeQuery();
            if (!rs3311.next()) continue;
            purchase_bean bean1 = new purchase_bean();
            date = CoreData.getDateFormatAsUser(rs3311.getString("date"));
            System.out.println("date" + date);
            bean1.setDate(CoreData.getDateFormatAsUser(rs3311.getString("date")));
            SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
            String dateInString = date;
            bean1.setBank(rs3311.getString("owsms"));
            try {
                olderDate = formatter.parse(dateInString);
                System.out.println(olderDate);
            }
            catch (ParseException e) {
                e.printStackTrace();
            }
            Date newerDate = new Date();
            System.out.println("sysdate" + newerDate);
            Calendar c1 = Calendar.getInstance();
            c1.setTime(newerDate);
            Calendar c2 = Calendar.getInstance();
            c2.setTime(olderDate);
            int diff = 0;
            diff = (c1.get(1) - c2.get(1)) * 12 + c1.get(2) - c2.get(2);
            System.out.println("diffrence" + diff);
            if (diff <= 4 && diff != 4) continue;
            PreparedStatement preparedStatement2 = con.prepareStatement("select balance_amount, vehicle_no,insurance_comp,job_card_no FROM invoice WHERE invoice_no=? ");
            preparedStatement2.setString(1, rs3311.getString("invoice_no"));
            ResultSet rs22 = preparedStatement2.executeQuery();
            if (rs22.next()) {
                bean1.setTotalamtparts(rs22.getString("balance_amount"));
                jobcarno = rs22.getString("job_card_no");
                bean1.setVechicle_no(rs22.getString("vehicle_no"));
                bean1.setInsurancecompany(rs22.getString("insurance_comp"));
                PreparedStatement preparedStatement21 = con.prepareStatement("select customer_name,model,KM FROM job_card WHERE job_card_no=?");
                preparedStatement21.setString(1, jobcarno);
                ResultSet rs112 = preparedStatement21.executeQuery();
                if (rs112.next()) {
                    bean1.setCust_name(rs112.getString("customer_name"));
                    bean1.setModel(rs112.getString("model"));
                    bean1.setTax_type(rs112.getString("KM"));
                    PreparedStatement preparedStatement212 = con.prepareStatement("select mobile_no FROM customer_master WHERE cust_name=?");
                    preparedStatement212.setString(1, bean1.getCust_name());
                    ResultSet rs1122 = preparedStatement212.executeQuery();
                    if (rs1122.next()) {
                        bean1.setMobile_no(rs1122.getString("mobile_no"));
                    }
                }
            }
            bean1.setInvoice_no(rs3311.getString("invoice_no"));
            report.add(bean1);
        }
        return report;
    }

    public List<purchase_bean> inv22() throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        purchase_bean bean = new purchase_bean();
        int size = 0;
        PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv  from invoice ");
        ResultSet rs11 = preparedStatement1.executeQuery();
        String jobcarno = "";
        Double totos = 0.0;
        while (rs11.next()) {
            purchase_bean bean1 = new purchase_bean();
            PreparedStatement preparedStatement2 = con.prepareStatement("select total,date, vehicle_no,job_card_no,paid_amount,invoice_done_status FROM invoice WHERE invoice_no=? ");
            preparedStatement2.setString(1, rs11.getString("inv"));
            ResultSet rs22 = preparedStatement2.executeQuery();
            Double bal = 0.0;
            Double tot = 0.0;
            Double paid = 0.0;
            if (rs22.next()) {
                try {
                    if (!rs22.getString("total").equals("") && !rs22.getString("total").equals(null)) {
                        tot = Double.parseDouble(rs22.getString("total"));
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                bean1.setTot("" + tot);
                try {
                    if (!rs22.getString("paid_amount").equals("") && !rs22.getString("paid_amount").equals(null)) {
                        paid = Double.parseDouble(rs22.getString("paid_amount"));
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                bean1.setPaid_amt("" + paid);
                bean1.setDate(CoreData.getDateFormatAsUser(rs22.getString("date")));
                bean1.setVechicle_no(rs22.getString("vehicle_no"));
                bean1.setJob_card_no(rs22.getString("job_card_no"));
                bean1.setInvstatus(rs22.getString("invoice_done_status"));
            }
            bean1.setInvoice_no(rs11.getString("inv"));
            ++size;
            report.add(bean1);
        }
        return report;
    }

    public purchase_bean Print22(String invoiceno, String jobcardno) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList report = new ArrayList();
        int j1 = 0;
        int j9 = 0;
        purchase_bean bean = new purchase_bean();
        String pref = "HSL/TRI/REC";
        PreparedStatement preparedStatement11 = con.prepareStatement("select  max(SUBSTRING(receiptno,-3)) as myval1 from receipt  where LENGTH(receiptno)>5 ");
        System.out.println("pre" + preparedStatement11);
        String mystr1 = "";
        int myval1 = 0;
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
        stringValue1 = mystr1.equals("") ? String.valueOf(pref) + "/000" + stringValue1 : (String.valueOf(myval1).length() == 1 ? String.valueOf(pref) + "/000" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 2 ? String.valueOf(pref) + "/00" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 3 ? String.valueOf(pref) + "/0" + String.valueOf(myval1) : String.valueOf(pref) + "/" + String.valueOf(myval1))));
        System.out.println(">>receiptno" + stringValue1);
        System.out.println(">>receiptno" + invoiceno);
        System.out.println(">>receiptno" + jobcardno);
        PreparedStatement preparedStatement1 = con.prepareStatement("insert into receipt (receiptno,invoiceno,date,jobcardno) values(?,?,?,?)");
        preparedStatement1.setString(1, stringValue1);
        preparedStatement1.setString(2, invoiceno);
        SimpleDateFormat ft = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");
        Date dNow = new Date();
        String date1 = ft.format(dNow);
        preparedStatement1.setString(3, date1);
        preparedStatement1.setString(4, jobcardno);
        System.out.println("preparedStatement1 " + preparedStatement1);
        System.out.println("receipt");
        j1 = preparedStatement1.executeUpdate();
        PreparedStatement preparedStatement12 = con.prepareStatement("select * FROM invoice WHERE invoice_no=?");
        preparedStatement12.setString(1, invoiceno);
        ResultSet rs1 = preparedStatement12.executeQuery();
        while (rs1.next()) {
            String temp;
            String total = "";
            try {
                total = rs1.getString("paid_amount");
                if (total.equalsIgnoreCase("") || total.equalsIgnoreCase(null)) {
                    total = "0";
                }
            }
            catch (Exception e) {
                total = "0";
            }
            String WholeNumber = "";
            String Decimal = "";
            String StringOfOne = total;
            boolean isDecimal = false;
            int decimalIndex = StringOfOne.lastIndexOf(".");
            if (decimalIndex >= 0) {
                WholeNumber = StringOfOne.substring(0, decimalIndex);
                Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                isDecimal = true;
            } else {
                WholeNumber = total;
            }
            if (isDecimal) {
                temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                bean.setAmtinwords(temp.toUpperCase());
            } else {
                temp = " " + EnglishNumberToWords.convert(Integer.parseInt(total)) + "  only";
                bean.setAmtinwords(temp.toUpperCase());
            }
            bean.setTot(total);
            bean.setDate(CoreData.getDateFormatAsUser(date1));
            bean.setPay_mode(rs1.getString("pay_mode"));
            bean.setJob_card_no(rs1.getString("job_card_no"));
            bean.setBank(rs1.getString("bankname"));
            bean.setBillno(invoiceno);
            bean.setRecidno(stringValue1);
            bean.setCHEQUENO(rs1.getString("check_no"));
            PreparedStatement preparedStatement123 = con.prepareStatement("select * FROM job_card WHERE job_card_no=?");
            preparedStatement123.setString(1, jobcardno);
            ResultSet rs12 = preparedStatement123.executeQuery();
            while (rs12.next()) {
                bean.setCustomername(rs12.getString("customer_name"));
            }
        }
        PreparedStatement preparedStatement144 = con.prepareStatement("update invoice set invoice_done_status='1' where invoice_no=?");
        preparedStatement144.setString(1, invoiceno);
        j9 = preparedStatement144.executeUpdate();
        return bean;
    }

    public purchase_bean Print44(String invoiceno, String jobcardno) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList report = new ArrayList();
        boolean j1 = false;
        boolean j9 = false;
        String stringValue1 = "";
        purchase_bean bean = new purchase_bean();
        String mystr1 = "";
        PreparedStatement preparedStatement11 = con.prepareStatement("select  * from receipt  where invoiceno=? ");
        preparedStatement11.setString(1, invoiceno);
        System.out.println("pre" + preparedStatement11);
        ResultSet resultSet11 = preparedStatement11.executeQuery();
        if (resultSet11.next()) {
            try {
                mystr1 = resultSet11.getString("receiptno");
            }
            catch (Exception e) {
                mystr1 = "";
            }
            bean.setRecidno(mystr1);
        }
        System.out.println(">>receiptno" + invoiceno);
        System.out.println(">>receiptno" + jobcardno);
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat ft = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");
        Date dNow = new Date();
        String date1 = ft.format(dNow);
        PreparedStatement preparedStatement12 = con.prepareStatement("select * FROM invoice WHERE invoice_no=?");
        preparedStatement12.setString(1, invoiceno);
        ResultSet rs1 = preparedStatement12.executeQuery();
        while (rs1.next()) {
            String temp;
            String total = "";
            try {
                total = rs1.getString("paid_amount");
                if (total.equalsIgnoreCase("") || total.equalsIgnoreCase(null)) {
                    total = "0";
                }
            }
            catch (Exception e) {
                total = "0";
            }
            String WholeNumber = "";
            String Decimal = "";
            String StringOfOne = total;
            boolean isDecimal = false;
            int decimalIndex = StringOfOne.lastIndexOf(".");
            if (decimalIndex >= 0) {
                WholeNumber = StringOfOne.substring(0, decimalIndex);
                Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                isDecimal = true;
            } else {
                WholeNumber = total;
            }
            if (isDecimal) {
                temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                bean.setAmtinwords(temp.toUpperCase());
            } else {
                temp = " " + EnglishNumberToWords.convert(Integer.parseInt(total)) + "  only";
                bean.setAmtinwords(temp.toUpperCase());
            }
            bean.setTot(total);
            bean.setDate(CoreData.getDateFormatAsUser(date1));
            bean.setPay_mode(rs1.getString("pay_mode"));
            bean.setJob_card_no(rs1.getString("job_card_no"));
            bean.setBank(rs1.getString("bankname"));
            bean.setBillno(invoiceno);
            bean.setCHEQUENO(rs1.getString("check_no"));
            PreparedStatement preparedStatement123 = con.prepareStatement("select * FROM job_card WHERE job_card_no=?");
            preparedStatement123.setString(1, jobcardno);
            ResultSet rs12 = preparedStatement123.executeQuery();
            while (rs12.next()) {
                bean.setCustomername(rs12.getString("customer_name"));
            }
        }
        return bean;
    }

    public List<purchase_bean> out221() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv  from invoice where  Cast( remaining_amount as DECIMAL(10,2)) > 0");
        System.out.println("preparedStatement1 " + preparedStatement1);
        ResultSet rs112 = preparedStatement1.executeQuery();
        String jobcarno = "";
        Double totos = 0.0;
        while (rs112.next()) {
            purchase_bean bean1 = new purchase_bean();
            PreparedStatement preparedStatement2 = con.prepareStatement("select invoice_no,vehicle_no,job_card_no,total,paid_amount,smsstatus, remaining_amount FROM invoice WHERE invoice_no=? ");
            preparedStatement2.setString(1, rs112.getString("inv"));
            System.out.println(preparedStatement2 + "preparedStatement3");
            ResultSet rs11 = preparedStatement2.executeQuery();
            String total_amount = "";
            String paid_amount = "";
            String total_amount2 = "";
            String paid_amount2 = "";
            String balance_amount2 = "";
            double total_amount1 = 0.0;
            double paid_amount1 = 0.0;
            double balance_amount1 = 0.0;
            while (rs11.next()) {
                purchase_bean bean = new purchase_bean();
                bean.setInvoice_no(rs11.getString(1));
                bean.setJob_card_no(rs11.getString(3));
                total_amount = rs11.getString(4);
                paid_amount = rs11.getString(5);
                try {
                    if (!rs11.getString("remaining_amount").equals("") && !rs11.getString("remaining_amount").equals(null)) {
                        paid_amount1 = Double.parseDouble(rs11.getString("remaining_amount"));
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                System.out.println("paidamt" + paid_amount1);
                try {
                    if (!rs11.getString("total").equals("") && !rs11.getString("total").equals(null)) {
                        total_amount1 = Double.parseDouble(rs11.getString("total"));
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
                balance_amount1 = paid_amount1;
                System.out.println("balance_amount1" + balance_amount1);
                total_amount2 = "" + total_amount1;
                paid_amount2 = "" + paid_amount1;
                balance_amount2 = "" + Math.round(balance_amount1);
                bean.setTot(total_amount2);
                bean.setPaid_amt(paid_amount2);
                bean.setBalance_amount(balance_amount2);
                bean.setBank(rs11.getString("smsstatus"));
                PreparedStatement preparedStatement4 = con.prepareStatement("select cust_name,cust_address,mobile_no from customer_master where cust_id=?");
                preparedStatement4.setString(1, rs11.getString(2));
                System.out.println("preparedStatement4" + preparedStatement4);
                ResultSet rs22 = preparedStatement4.executeQuery();
                if (rs22.next()) {
                    bean.setCust_name(rs22.getString(1));
                    bean.setCust_address(rs22.getString(2));
                    bean.setMobile_no(rs22.getString(3));
                }
                System.out.println("done os");
                bean.setVechicle_no(rs11.getString(2));
                report.add(bean);
            }
        }
        return report;
    }

    public purchase_bean insertcustpayment(purchase_bean psb) throws SQLException {
        String totpaybycash22;
        String paybycash;
        double ppamount = 0.0;
        double paybycash49 = 0.0;
        double paybycheque49 = 0.0;
        double paybycredit49 = 0.0;
        String ppamount1 = "";
        double payamount = 0.0;
        String payamount1 = "";
        double totalpayamount = 0.0;
        String totalpayamount1 = "";
        System.out.println("totalpayamount" + totalpayamount);
        boolean len = false;
        String stringValue = "";
        String amtpert = "";
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        int len1 = 0;
        PreparedStatement preparedStatement1x = con.prepareStatement("SELECT * FROM  customercreditdebit");
        ResultSet resultSet1x = preparedStatement1x.executeQuery();
        while (resultSet1x.next()) {
            ++len1;
        }
        int size = len1 + 1;
        stringValue = String.valueOf(size);
        String ap = "CP";
        stringValue = stringValue.length() == 1 ? "HSL/RCP/" + ap + "/000" + stringValue : (stringValue.length() == 2 ? "HSL/RCP/" + ap + "/00" + stringValue : (stringValue.length() == 3 ? "HSL/RCP/" + ap + "/0" + stringValue : "HSL/RCP/" + ap + "/" + stringValue));
        psb.setBillno(stringValue);
        PreparedStatement pstcx9 = con.prepareStatement("insert into customerpayment(Invoiceno,customername,customeraddress,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,receiptno) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
        try {
            pstcx9.setString(1, psb.getIccr_no());
        }
        catch (Exception e) {
            pstcx9.setString(1, "");
        }
        pstcx9.setString(2, psb.getCust_name());
        try {
            pstcx9.setString(3, psb.getAddress());
        }
        catch (Exception e) {
            pstcx9.setString(3, "");
        }
        pstcx9.setString(13, CoreData.getDateFormatAsDb(psb.getDate()));
        pstcx9.setString(14, psb.getBillno());
        if (psb.getPaymod().trim().equals("CASH")) {
            paybycash = psb.getNet_amount();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            double totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            pstcx9.setString(4, paybycash);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
            pstcx9.setString(10, paybycash);
            pstcx9.setString(11, "");
            pstcx9.setString(12, "");
        } else if (psb.getPaymod().equalsIgnoreCase("CHEQUE")) {
            paybycash = psb.getCheque_amt();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            double totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            pstcx9.setString(4, paybycash);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setString(6, CoreData.getDateFormatAsDb(psb.getCheque_date()));
            pstcx9.setString(7, psb.getCheque_no());
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
            pstcx9.setString(11, paybycash);
            pstcx9.setString(10, "");
            pstcx9.setString(12, "");
        } else if (psb.getPaymod().equalsIgnoreCase("CREDIT")) {
            paybycash = psb.getNet_amountcard();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            double totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            pstcx9.setString(4, paybycash);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, psb.getCardid());
            pstcx9.setString(9, "");
            pstcx9.setString(12, paybycash);
            pstcx9.setString(11, "");
            pstcx9.setString(10, "");
        } else if (psb.getPaymod().equalsIgnoreCase("INSURANCE")) {
            paybycash = psb.getPaid_amt22();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            double totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            pstcx9.setString(4, paybycash);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, psb.getInsurance());
            pstcx9.setString(10, "");
            pstcx9.setString(11, "");
            pstcx9.setString(12, "");
        } else if (psb.getPaymod().equalsIgnoreCase("PARTPAYMENT")) {
            paybycash = psb.getPaid_amt();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            double totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            String ppmode = "";
            if (psb.getR1().equalsIgnoreCase("partpaymentcash")) {
                ppmode = String.valueOf(psb.getR1()) + "~" + "CASH";
                pstcx9.setString(10, paybycash);
                pstcx9.setString(11, "0");
                pstcx9.setString(12, "0");
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcheque")) {
                ppmode = String.valueOf(psb.getR1()) + "~" + "CHEQUE";
                pstcx9.setString(11, paybycash);
                pstcx9.setString(10, "0");
                pstcx9.setString(12, "0");
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                ppmode = String.valueOf(psb.getR1()) + "~" + "CARD";
                pstcx9.setString(10, "0");
                pstcx9.setString(11, "0");
                pstcx9.setString(12, paybycash);
            } else {
                ppmode = psb.getPaymod();
                pstcx9.setString(10, "0");
                pstcx9.setString(11, "0");
                pstcx9.setString(12, "0");
            }
            pstcx9.setString(5, ppmode);
            pstcx9.setString(4, paybycash);
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
        } else if (psb.getPaymod().equalsIgnoreCase("CARDANDCASH")) {
            paybycash = psb.getCashhh();
            String credit = psb.getCarddd();
            String totpaybycash222 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            double totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash222 = "" + totpaybycash1;
            pstcx9.setString(4, paybycash);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
            pstcx9.setString(10, paybycash);
            pstcx9.setString(11, "");
            pstcx9.setString(12, credit);
        } else {
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setString(4, "");
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
            pstcx9.setString(10, "");
            pstcx9.setString(11, "");
            pstcx9.setString(12, "");
        }
        System.out.println("q4" + pstcx9);
        int j9 = pstcx9.executeUpdate();
        PreparedStatement pstcx99 = con.prepareStatement("INSERT INTO customercreditdebit(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name)VALUES(?,?,?,?,?,?,?,?)");
        pstcx99.setString(1, psb.getCust_id());
        pstcx99.setString(2, CoreData.getDateFormatAsDb(psb.getDate()));
        pstcx99.setString(3, psb.getBillno());
        pstcx99.setString(4, "Customer Payment");
        pstcx99.setString(5, "202");
        pstcx99.setString(6, "Credit");
        pstcx99.setString(8, psb.getCust_name());
        if (psb.getPaymod().trim().equals("CASH")) {
            String paybycash2 = psb.getNet_amount();
            pstcx99.setString(7, paybycash2);
        } else if (psb.getPaymod().equalsIgnoreCase("CHEQUE")) {
            String paybycash3 = psb.getCheque_amt();
            pstcx99.setString(7, paybycash3);
        } else if (psb.getPaymod().equalsIgnoreCase("CREDIT")) {
            String paybycash4 = psb.getNet_amountcard();
            pstcx99.setString(7, paybycash4);
        } else if (psb.getPaymod().equalsIgnoreCase("PARTPAYMENT")) {
            String paybycash5 = psb.getPaid_amt();
            String ppmode = "";
            if (psb.getR1().equalsIgnoreCase("partpaymentcash")) {
                pstcx99.setString(7, paybycash5);
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcheque")) {
                pstcx99.setString(7, paybycash5);
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                pstcx99.setString(7, paybycash5);
            } else {
                pstcx99.setString(7, "0");
            }
        }
        System.out.println("q4" + pstcx9);
        int j7 = pstcx99.executeUpdate();
        if (j7 > 0 || j9 > 0) {
            psb.setResponse("success");
        } else {
            psb.setResponse("fail");
        }
        return psb;
    }

    public List<purchase_bean> purchasereport() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select * from purchase_order");
        System.out.println("preparedStatement1 " + preparedStatement1);
        ResultSet rs112 = preparedStatement1.executeQuery();
        String jobcarno = "";
        Double totos = 0.0;
        while (rs112.next()) {
            purchase_bean bean = new purchase_bean();
            bean.setInvoice_no(rs112.getString("invoice_no"));
            bean.setCust_name(rs112.getString("vehicle_no"));
            bean.setPanno(rs112.getString("pono"));
            try {
                bean.setDate(CoreData.getDateFormatAsUser(rs112.getString("date")));
            }
            catch (Exception exception) {
                // empty catch block
            }
            bean.setTot(rs112.getString("total"));
            PreparedStatement preparedStatement12 = con.prepareStatement("select * from customer_master where cust_id=?    ");
            preparedStatement12.setString(1, rs112.getString("vehicle_no"));
            ResultSet resultSet1 = preparedStatement12.executeQuery();
            System.out.println(preparedStatement12);
            if (resultSet1.next()) {
                bean.setCustomername(resultSet1.getString("cust_name"));
            }
            report.add(bean);
        }
        return report;
    }

    public purchase_bean viewpo(String pono) throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList report = new ArrayList();
        boolean j1 = false;
        boolean j9 = false;
        String stringValue1 = "";
        purchase_bean bean = new purchase_bean();
        ArrayList<String> description = new ArrayList<String>();
        ArrayList<String> partno = new ArrayList<String>();
        ArrayList<String> qty = new ArrayList<String>();
        ArrayList<String> myrate = new ArrayList<String>();
        ArrayList<String> myamt = new ArrayList<String>();
        ArrayList<String> hsncode = new ArrayList<String>();
        ArrayList<String> disc = new ArrayList<String>();
        ArrayList<String> discamt = new ArrayList<String>();
        ArrayList<String> grate1 = new ArrayList<String>();
        ArrayList<String> gstamt1 = new ArrayList<String>();
        ArrayList<String> grate2 = new ArrayList<String>();
        ArrayList<String> gstamt2 = new ArrayList<String>();
        ArrayList<String> netamt = new ArrayList<String>();
        PreparedStatement pst1 = con.prepareStatement("select  * from purchase_order  where invoice_no=?");
        pst1.setString(1, pono);
        System.out.println("pst8888....." + pst1);
        ResultSet rs11 = pst1.executeQuery();
        if (rs11.next()) {
            bean.setCust_name(rs11.getString("vehicle_no"));
            bean.setPono(rs11.getString("pono"));
            System.out.println(">>>>>>>>>");
            PreparedStatement pst1x = con.prepareStatement("select  * from customer_master  where cust_id=?");
            pst1x.setString(1, rs11.getString("vehicle_no"));
            ResultSet rs11x = pst1x.executeQuery();
            if (rs11x.next()) {
                bean.setCustomer_Name(rs11x.getString("cust_name"));
                bean.setGstnno(rs11x.getString("company_vat"));
                bean.setPanno(rs11x.getString("vehicle_no"));
                bean.setState(rs11x.getString("eng_no"));
                bean.setCity(rs11x.getString("battery_no"));
                bean.setMobile(rs11x.getString("mobile_no"));
                bean.setPendamt("");
                bean.setCust_name(rs11.getString("vehicle_no"));
                bean.setBillno(rs11.getString("invoice_no"));
            }
            bean.setMydate(CoreData.getDateFormatAsUser(rs11.getString("date")));
            bean.setPayeterm(rs11.getString("termcond"));
            bean.setTotal(rs11.getString("total"));
            PreparedStatement pst122 = con.prepareStatement("select * from purchase_order_details  where invoice_no=?");
            pst122.setString(1, pono);
            System.out.println("pst122......." + pst122);
            String btype = "";
            ResultSet rs122 = pst122.executeQuery();
            int mysize = 0;
            while (rs122.next()) {
                description.add(rs122.getString("descrip"));
                qty.add(rs122.getString("qty"));
                partno.add(rs122.getString("partno"));
                myrate.add(rs122.getString("rate"));
                myamt.add(rs122.getString("amt"));
                hsncode.add(rs122.getString("type_name"));
                disc.add(rs122.getString("disc"));
                discamt.add(rs122.getString("discamt"));
                grate1.add(rs122.getString("cgstrate"));
                gstamt1.add(rs122.getString("cgstamount"));
                grate2.add(rs122.getString("sgstrate"));
                gstamt2.add(rs122.getString("sgstamount"));
                netamt.add(rs122.getString("net_amt"));
                ++mysize;
            }
            bean.setMysize(mysize);
            bean.setDescription(description);
            bean.setPartno(partno);
            bean.setQty(qty);
            bean.setMyrate(myrate);
            bean.setMyamt(myamt);
            bean.setHsncode(hsncode);
            bean.setDisc(discamt);
            bean.setDiscamt(discamt);
            bean.setGrate1(grate1);
            bean.setGstamt1(gstamt1);
            bean.setGrate2(grate2);
            bean.setGstamt2(gstamt2);
            bean.setNetamt(netamt);
        }
        return bean;
    }

    public List<purchase_bean> StockReport() throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select *  from ho_bulk_spare_stockv ");
        System.out.println("SQL:" + preparedStatement1);
        ResultSet rs11 = preparedStatement1.executeQuery();
        purchase_bean bean = null;
        while (rs11.next()) {
            bean = new purchase_bean();
            bean.setSpare(rs11.getString("spare_code"));
            bean.setQty1(rs11.getString("spare_qty"));
            bean.setUnit(rs11.getString("unit"));
            report.add(bean);
        }
        return report;
    }

    public purchase_bean insert(purchase_bean psb) throws SQLException {
        String totpaybycredit44;
        String totpaybycash44;
        double totpaybycash1;
        String totpaybycash22;
        String paybycash;
        boolean j3 = false;
        int j4 = 0;
        boolean j5 = false;
        int j9 = 0;
        double ppamount = 0.0;
        double paybycash49 = 0.0;
        double paybycheque49 = 0.0;
        double paybycredit49 = 0.0;
        String ppamount1 = "";
        double payamount = 0.0;
        String payamount1 = "";
        double totalpayamount = 0.0;
        String totalpayamount1 = "";
        System.out.println("totalpayamount" + totalpayamount);
        int len = 0;
        String stringValue = "";
        String amtpert = "";
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        System.out.println("...1");
        ppamount1 = psb.getPpamount();
        System.out.println("amount" + ppamount1);
        System.out.println("...2");
        try {
            ppamount = Double.parseDouble(ppamount1);
        }
        catch (Exception e) {
            ppamount = 0.0;
        }
        PreparedStatement pstcx49 = con.prepareStatement("select   paybycash,paybycheque,paybycredit from  invoice  where invoice_no='" + psb.getIccr_no() + "'");
        ResultSet resultSet49 = pstcx49.executeQuery();
        if (resultSet49.next()) {
            try {
                paybycash49 = Double.parseDouble(resultSet49.getString("paybycash"));
            }
            catch (Exception exception) {
                // empty catch block
            }
            try {
                paybycheque49 = Double.parseDouble(resultSet49.getString("paybycheque"));
            }
            catch (Exception e) {
                ppamount = 0.0;
            }
            try {
                paybycredit49 = Double.parseDouble(resultSet49.getString("paybycredit"));
            }
            catch (Exception e) {
                ppamount = 0.0;
            }
        }
        PreparedStatement pstcx4 = con.prepareStatement("update  invoice  set paid_amount=? ,paybycash=?,paybycheque=?,paybycredit=?  where invoice_no='" + psb.getIccr_no() + "'");
        if (psb.getPaymod().trim().equals("CASH")) {
            paybycash = psb.getNet_amount();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            pstcx4.setString(1, totpaybycash22);
            double totpaybycash2 = 0.0;
            totpaybycash2 = paybycash49 + paybycash1;
            totpaybycash44 = "";
            String totpaybycheque44 = "" + paybycheque49;
            totpaybycredit44 = "" + paybycredit49;
            totpaybycash44 = "" + totpaybycash2;
            pstcx4.setString(2, totpaybycash44);
            pstcx4.setString(3, totpaybycheque44);
            pstcx4.setString(4, totpaybycredit44);
        } else if (psb.getPaymod().equalsIgnoreCase("CHEQUE")) {
            paybycash = psb.getCheque_amt();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            pstcx4.setString(1, totpaybycash22);
            double totpaybycash2 = 0.0;
            totpaybycash2 = paybycheque49 + paybycash1;
            totpaybycash44 = "";
            totpaybycash44 = "" + totpaybycash2;
            String totpaybycheque44 = "" + paybycash49;
            totpaybycredit44 = "" + paybycredit49;
            pstcx4.setString(2, totpaybycheque44);
            pstcx4.setString(3, totpaybycash44);
            pstcx4.setString(4, totpaybycredit44);
        } else if (psb.getPaymod().equalsIgnoreCase("CREDIT")) {
            paybycash = psb.getNet_amountcard();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            pstcx4.setString(1, totpaybycash22);
            double totpaybycash2 = 0.0;
            totpaybycash2 = paybycredit49 + paybycash1;
            totpaybycash44 = "";
            totpaybycash44 = "" + totpaybycash2;
            String totpaybycheque44 = "" + paybycash49;
            totpaybycredit44 = "" + paybycheque49;
            pstcx4.setString(2, totpaybycheque44);
            pstcx4.setString(4, totpaybycash44);
            pstcx4.setString(3, totpaybycredit44);
        } else if (psb.getPaymod().equalsIgnoreCase("INSURANCE")) {
            paybycash = psb.getPaid_amt22();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            pstcx4.setString(1, totpaybycash22);
        } else if (psb.getPaymod().equalsIgnoreCase("PARTPAYMENT")) {
            String totpaybycredit442;
            String totpaybycheque44;
            double totpaybycash2;
            paybycash = psb.getPaid_amt();
            totpaybycash22 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            totpaybycash1 = 0.0;
            totpaybycash1 = ppamount + paybycash1;
            totpaybycash22 = "" + totpaybycash1;
            pstcx4.setString(1, totpaybycash22);
            String ppmode = "";
            if (psb.getR1().equalsIgnoreCase("partpaymentcash")) {
                totpaybycash2 = 0.0;
                totpaybycash2 = paybycash49 + paybycash1;
                String totpaybycash442 = "";
                totpaybycash442 = "" + totpaybycash2;
                pstcx4.setString(2, totpaybycash442);
                totpaybycheque44 = "" + paybycredit49;
                totpaybycredit442 = "" + paybycheque49;
                pstcx4.setString(3, totpaybycredit442);
                pstcx4.setString(4, totpaybycheque44);
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcheque")) {
                totpaybycash2 = 0.0;
                totpaybycash2 = paybycheque49 + paybycash1;
                String totpaybycash443 = "";
                totpaybycash443 = "" + totpaybycash2;
                totpaybycheque44 = "" + paybycash49;
                totpaybycredit442 = "" + paybycredit49;
                pstcx4.setString(2, totpaybycheque44);
                pstcx4.setString(3, totpaybycash443);
                pstcx4.setString(4, totpaybycredit442);
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                totpaybycash2 = 0.0;
                totpaybycash2 = paybycredit49 + paybycash1;
                String totpaybycash444 = "";
                totpaybycash444 = "" + totpaybycash2;
                totpaybycheque44 = "" + paybycash49;
                totpaybycredit442 = "" + paybycheque49;
                pstcx4.setString(2, totpaybycheque44);
                pstcx4.setString(4, totpaybycash444);
                pstcx4.setString(3, totpaybycredit442);
            } else {
                pstcx4.setString(2, "0");
                pstcx4.setString(4, "0");
                pstcx4.setString(3, "0");
            }
        } else if (psb.getPaymod().equalsIgnoreCase("CARDANDCASH")) {
            paybycash = psb.getCashhh();
            String caerd = psb.getCarddd();
            String totpaybycash222 = "";
            double paybycash1 = 0.0;
            double paybycash12 = 0.0;
            paybycash1 = Double.parseDouble(paybycash);
            paybycash12 = Double.parseDouble(caerd);
            double totpaybycash12 = 0.0;
            totpaybycash12 = ppamount + paybycash1 + paybycash12;
            totpaybycash222 = "" + totpaybycash12;
            pstcx4.setString(1, totpaybycash222);
            double totpaybycash2 = 0.0;
            totpaybycash2 = paybycash49 + paybycash1;
            String totpaybycash445 = "";
            totpaybycash445 = "" + totpaybycash2;
            pstcx4.setString(2, totpaybycash445);
            String totpaybycredit443 = "" + paybycheque49;
            pstcx4.setString(3, totpaybycredit443);
            double totpaybycash29 = 0.0;
            totpaybycash29 = paybycredit49 + paybycash12;
            String totpaybycash4499 = "";
            totpaybycash4499 = "" + totpaybycash29;
            pstcx4.setString(4, totpaybycash4499);
        }
        System.out.println("q2" + pstcx4);
        j4 = pstcx4.executeUpdate();
        int len1 = 0;
        PreparedStatement preparedStatement1x = con.prepareStatement("SELECT * FROM  customercreditdebit");
        ResultSet resultSet1x = preparedStatement1x.executeQuery();
        while (resultSet1x.next()) {
            ++len1;
        }
        int size = len + 1;
        stringValue = String.valueOf(size);
        String ap = "CP";
        stringValue = stringValue.length() == 1 ? "HSL/RCP/" + ap + "/000" + stringValue : (stringValue.length() == 2 ? "HSL/RCP/" + ap + "/00" + stringValue : (stringValue.length() == 3 ? "HSL/RCP/" + ap + "/0" + stringValue : "HSL/RCP/" + ap + "/" + stringValue));
        psb.setBillno(stringValue);
        PreparedStatement pstcx9 = con.prepareStatement("insert into customerpayment(Invoiceno,customername,customeraddress,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,receiptno) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
        pstcx9.setString(1, psb.getIccr_no());
        pstcx9.setString(2, psb.getCust_name());
        pstcx9.setString(3, psb.getAddress());
        pstcx9.setString(13, CoreData.getDateFormatAsDb(psb.getDate()));
        pstcx9.setString(14, psb.getBillno());
        if (psb.getPaymod().trim().equals("CASH")) {
            String paybycash2 = psb.getNet_amount();
            String totpaybycash223 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash2);
            double totpaybycash13 = 0.0;
            totpaybycash13 = ppamount + paybycash1;
            totpaybycash223 = "" + totpaybycash13;
            pstcx9.setString(4, paybycash2);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
            pstcx9.setString(10, paybycash2);
            pstcx9.setString(11, "");
            pstcx9.setString(12, "");
        } else if (psb.getPaymod().equalsIgnoreCase("CHEQUE")) {
            String paybycash3 = psb.getCheque_amt();
            String totpaybycash224 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash3);
            double totpaybycash14 = 0.0;
            totpaybycash14 = ppamount + paybycash1;
            totpaybycash224 = "" + totpaybycash14;
            pstcx9.setString(4, paybycash3);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setString(6, CoreData.getDateFormatAsDb(psb.getCheque_date()));
            pstcx9.setString(7, psb.getCheque_no());
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
            pstcx9.setString(11, paybycash3);
            pstcx9.setString(10, "");
            pstcx9.setString(12, "");
        } else if (psb.getPaymod().equalsIgnoreCase("CREDIT")) {
            String paybycash4 = psb.getNet_amountcard();
            String totpaybycash225 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash4);
            double totpaybycash15 = 0.0;
            totpaybycash15 = ppamount + paybycash1;
            totpaybycash225 = "" + totpaybycash15;
            pstcx9.setString(4, paybycash4);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, psb.getCardid());
            pstcx9.setString(9, "");
            pstcx9.setString(12, paybycash4);
            pstcx9.setString(11, "");
            pstcx9.setString(10, "");
        } else if (psb.getPaymod().equalsIgnoreCase("INSURANCE")) {
            String paybycash5 = psb.getPaid_amt22();
            String totpaybycash226 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash5);
            double totpaybycash16 = 0.0;
            totpaybycash16 = ppamount + paybycash1;
            totpaybycash226 = "" + totpaybycash16;
            pstcx9.setString(4, paybycash5);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, psb.getInsurance());
            pstcx9.setString(10, "");
            pstcx9.setString(11, "");
            pstcx9.setString(12, "");
        } else if (psb.getPaymod().equalsIgnoreCase("PARTPAYMENT")) {
            String paybycash6 = psb.getPaid_amt();
            String totpaybycash227 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash6);
            double totpaybycash17 = 0.0;
            totpaybycash17 = ppamount + paybycash1;
            totpaybycash227 = "" + totpaybycash17;
            String ppmode = "";
            if (psb.getR1().equalsIgnoreCase("partpaymentcash")) {
                ppmode = String.valueOf(psb.getR1()) + "~" + "CASH";
                pstcx9.setString(10, paybycash6);
                pstcx9.setString(11, "0");
                pstcx9.setString(12, "0");
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcheque")) {
                ppmode = String.valueOf(psb.getR1()) + "~" + "CHEQUE";
                pstcx9.setString(11, paybycash6);
                pstcx9.setString(10, "0");
                pstcx9.setString(12, "0");
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                ppmode = String.valueOf(psb.getR1()) + "~" + "CARD";
                pstcx9.setString(10, "0");
                pstcx9.setString(11, "0");
                pstcx9.setString(12, paybycash6);
            } else {
                ppmode = psb.getPaymod();
                pstcx9.setString(10, "0");
                pstcx9.setString(11, "0");
                pstcx9.setString(12, "0");
            }
            pstcx9.setString(5, ppmode);
            pstcx9.setString(4, paybycash6);
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
        } else if (psb.getPaymod().equalsIgnoreCase("CARDANDCASH")) {
            String paybycash7 = psb.getCashhh();
            String credit = psb.getCarddd();
            String totpaybycash228 = "";
            double paybycash1 = 0.0;
            paybycash1 = Double.parseDouble(paybycash7);
            double totpaybycash18 = 0.0;
            totpaybycash18 = ppamount + paybycash1;
            totpaybycash228 = "" + totpaybycash18;
            pstcx9.setString(4, paybycash7);
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
            pstcx9.setString(10, paybycash7);
            pstcx9.setString(11, "");
            pstcx9.setString(12, credit);
        } else {
            pstcx9.setString(5, psb.getPaymod());
            pstcx9.setString(4, "");
            pstcx9.setNull(6, 91);
            pstcx9.setString(7, "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, "");
            pstcx9.setString(10, "");
            pstcx9.setString(11, "");
            pstcx9.setString(12, "");
        }
        System.out.println("q4" + pstcx9);
        j9 = pstcx9.executeUpdate();
        PreparedStatement pstcx = con.prepareStatement("select  * from  customer_master  where cust_name='" + psb.getCust_name() + "'");
        System.out.println("SQL:" + pstcx);
        ResultSet resultSet = pstcx.executeQuery();
        String ccode = "";
        if (resultSet.next()) {
            ccode = resultSet.getString("cust_id");
        }
        PreparedStatement pstcx99 = con.prepareStatement("INSERT INTO customercreditdebit(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name)VALUES(?,?,?,?,?,?,?,?)");
        pstcx99.setString(1, ccode);
        pstcx99.setString(2, CoreData.getDateFormatAsDb(psb.getDate()));
        pstcx99.setString(3, psb.getBillno());
        pstcx99.setString(4, "Customer Payment");
        pstcx99.setString(5, "202");
        pstcx99.setString(6, "Credit");
        pstcx99.setString(8, psb.getCust_name());
        if (psb.getPaymod().trim().equals("CASH")) {
            String paybycash8 = psb.getNet_amount();
            pstcx99.setString(7, paybycash8);
        } else if (psb.getPaymod().equalsIgnoreCase("CHEQUE")) {
            String paybycash9 = psb.getCheque_amt();
            pstcx99.setString(7, paybycash9);
        } else if (psb.getPaymod().equalsIgnoreCase("CREDIT")) {
            String paybycash10 = psb.getNet_amountcard();
            pstcx99.setString(7, paybycash10);
        } else if (psb.getPaymod().equalsIgnoreCase("PARTPAYMENT")) {
            String paybycash11 = psb.getPaid_amt();
            String ppmode = "";
            if (psb.getR1().equalsIgnoreCase("partpaymentcash")) {
                pstcx99.setString(7, paybycash11);
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcheque")) {
                pstcx99.setString(7, paybycash11);
            } else if (psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                pstcx99.setString(7, paybycash11);
            } else {
                pstcx99.setString(7, "0");
            }
        }
        System.out.println("q4" + pstcx9);
        j9 = pstcx99.executeUpdate();
        if (j4 > 0 || j9 > 0) {
            psb.setResponse("success");
        } else {
            psb.setResponse("fail");
        }
        return psb;
    }

    public List<purchase_bean> collection_summary_tax(String from_date, String to_date1) throws SQLException, Exception {
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv ,date from invoice where date between ? and ?");
        purchase_bean bean = new purchase_bean();
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        ResultSet rs11 = preparedStatement1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        Double tcgst25 = 0.0;
        Double tcgst6 = 0.0;
        Double tcgst9 = 0.0;
        Double tcgst14 = 0.0;
        Double tsgst25 = 0.0;
        Double tsgst6 = 0.0;
        Double tsgst9 = 0.0;
        Double tsgst14 = 0.0;
        Double tigst5 = 0.0;
        Double tigst12 = 0.0;
        Double tigst18 = 0.0;
        Double tigst28 = 0.0;
        while (rs11.next()) {
            purchase_bean bean1;
            block84: {
                ResultSet rs44;
                PreparedStatement preparedStatement42;
                block83: {
                    block82: {
                        block81: {
                            block80: {
                                block79: {
                                    block78: {
                                        ResultSet rs55;
                                        PreparedStatement preparedStatement52;
                                        block77: {
                                            block76: {
                                                ResultSet rs33;
                                                PreparedStatement preparedStatement32;
                                                block75: {
                                                    block74: {
                                                        ResultSet rs22;
                                                        PreparedStatement preparedStatement22;
                                                        block73: {
                                                            bean1 = new purchase_bean();
                                                            try {
                                                                preparedStatement22 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=? and cgstrate='2.5' group by  invoice_no");
                                                                preparedStatement22.setString(1, rs11.getString("inv"));
                                                                rs22 = preparedStatement22.executeQuery();
                                                                if (!rs22.next()) break block73;
                                                                try {
                                                                    bean1.setCgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                                }
                                                                catch (Exception exception) {
                                                                    // empty catch block
                                                                }
                                                                try {
                                                                    tcgst25 = tcgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                                }
                                                                catch (Exception exception) {}
                                                            }
                                                            catch (Exception preparedStatement22) {
                                                                // empty catch block
                                                            }
                                                        }
                                                        try {
                                                            preparedStatement22 = con.prepareStatement("select SUM(sgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=? and sgstrate='2.5' group by  invoice_no");
                                                            preparedStatement22.setString(1, rs11.getString("inv"));
                                                            rs22 = preparedStatement22.executeQuery();
                                                            if (!rs22.next()) break block74;
                                                            try {
                                                                bean1.setSgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                            }
                                                            catch (Exception exception) {
                                                                // empty catch block
                                                            }
                                                            try {
                                                                tsgst25 = tsgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                            }
                                                            catch (Exception exception) {}
                                                        }
                                                        catch (Exception preparedStatement23) {
                                                            // empty catch block
                                                        }
                                                    }
                                                    try {
                                                        preparedStatement32 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=? and cgstrate='6'  group by  invoice_no");
                                                        preparedStatement32.setString(1, rs11.getString("inv"));
                                                        rs33 = preparedStatement32.executeQuery();
                                                        if (!rs33.next()) break block75;
                                                        try {
                                                            System.out.println("total labour wct" + rs33.getString("nmt"));
                                                            bean1.setCgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                        }
                                                        catch (Exception exception) {
                                                            // empty catch block
                                                        }
                                                        try {
                                                            tcgst6 = tcgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                        }
                                                        catch (Exception exception) {}
                                                    }
                                                    catch (Exception preparedStatement32) {
                                                        // empty catch block
                                                    }
                                                }
                                                try {
                                                    preparedStatement32 = con.prepareStatement("select SUM(sgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=? and sgstrate='6'  group by  invoice_no");
                                                    preparedStatement32.setString(1, rs11.getString("inv"));
                                                    rs33 = preparedStatement32.executeQuery();
                                                    if (!rs33.next()) break block76;
                                                    try {
                                                        bean1.setSgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                    }
                                                    catch (Exception exception) {
                                                        // empty catch block
                                                    }
                                                    try {
                                                        tsgst6 = tsgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                    }
                                                    catch (Exception exception) {}
                                                }
                                                catch (Exception preparedStatement33) {
                                                    // empty catch block
                                                }
                                            }
                                            try {
                                                preparedStatement52 = con.prepareStatement("select SUM(cgstamount) as nmt ,net_amt FROM invoice_tax_details WHERE invoice_no=? and cgstrate='9'    group by  invoice_no");
                                                preparedStatement52.setString(1, rs11.getString("inv"));
                                                rs55 = preparedStatement52.executeQuery();
                                                if (!rs55.next()) break block77;
                                                try {
                                                    bean1.setCgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                                }
                                                catch (Exception exception) {
                                                    // empty catch block
                                                }
                                                try {
                                                    tcgst9 = tcgst9 + Double.parseDouble(rs55.getString("nmt"));
                                                }
                                                catch (Exception exception) {}
                                            }
                                            catch (Exception preparedStatement52) {
                                                // empty catch block
                                            }
                                        }
                                        try {
                                            preparedStatement52 = con.prepareStatement("select SUM(sgstamount) as nmt ,net_amt FROM invoice_tax_details WHERE invoice_no=? and sgstrate='9'    group by  invoice_no");
                                            preparedStatement52.setString(1, rs11.getString("inv"));
                                            rs55 = preparedStatement52.executeQuery();
                                            if (!rs55.next()) break block78;
                                            try {
                                                bean1.setSgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                            }
                                            catch (Exception exception) {
                                                // empty catch block
                                            }
                                            try {
                                                tsgst9 = tsgst9 + Double.parseDouble(rs55.getString("nmt"));
                                            }
                                            catch (Exception exception) {}
                                        }
                                        catch (Exception preparedStatement53) {
                                            // empty catch block
                                        }
                                    }
                                    try {
                                        preparedStatement42 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and cgstrate='14'  group by  invoice_no");
                                        preparedStatement42.setString(1, rs11.getString("inv"));
                                        rs44 = preparedStatement42.executeQuery();
                                        if (!rs44.next()) break block79;
                                        try {
                                            bean1.setCgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                        }
                                        catch (Exception exception) {
                                            // empty catch block
                                        }
                                        try {
                                            tcgst14 = tcgst14 + Double.parseDouble(rs44.getString("nmt"));
                                        }
                                        catch (Exception exception) {}
                                    }
                                    catch (Exception preparedStatement42) {
                                        // empty catch block
                                    }
                                }
                                try {
                                    preparedStatement42 = con.prepareStatement("select SUM(sgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and sgstrate='14'  group by  invoice_no");
                                    preparedStatement42.setString(1, rs11.getString("inv"));
                                    rs44 = preparedStatement42.executeQuery();
                                    if (!rs44.next()) break block80;
                                    try {
                                        bean1.setSgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                    }
                                    catch (Exception exception) {
                                        // empty catch block
                                    }
                                    try {
                                        tsgst14 = tsgst14 + Double.parseDouble(rs44.getString("nmt"));
                                    }
                                    catch (Exception exception) {}
                                }
                                catch (Exception preparedStatement43) {
                                    // empty catch block
                                }
                            }
                            try {
                                preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and igstrate='5'  group by  invoice_no");
                                preparedStatement42.setString(1, rs11.getString("inv"));
                                rs44 = preparedStatement42.executeQuery();
                                if (!rs44.next()) break block81;
                                try {
                                    bean1.setIgst5("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                }
                                catch (Exception exception) {
                                    // empty catch block
                                }
                                try {
                                    tigst5 = tigst5 + Double.parseDouble(rs44.getString("nmt"));
                                }
                                catch (Exception exception) {}
                            }
                            catch (Exception preparedStatement44) {
                                // empty catch block
                            }
                        }
                        try {
                            preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and igstrate='12'  group by  invoice_no");
                            preparedStatement42.setString(1, rs11.getString("inv"));
                            rs44 = preparedStatement42.executeQuery();
                            if (!rs44.next()) break block82;
                            try {
                                bean1.setIgst12("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            try {
                                tigst12 = tigst12 + Double.parseDouble(rs44.getString("nmt"));
                            }
                            catch (Exception exception) {}
                        }
                        catch (Exception preparedStatement45) {
                            // empty catch block
                        }
                    }
                    try {
                        preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and igstrate='18'  group by  invoice_no");
                        preparedStatement42.setString(1, rs11.getString("inv"));
                        rs44 = preparedStatement42.executeQuery();
                        if (!rs44.next()) break block83;
                        try {
                            bean1.setIgst18("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        try {
                            tigst18 = tigst18 + Double.parseDouble(rs44.getString("nmt"));
                        }
                        catch (Exception exception) {}
                    }
                    catch (Exception preparedStatement46) {
                        // empty catch block
                    }
                }
                try {
                    preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and igstrate='28'  group by  invoice_no");
                    preparedStatement42.setString(1, rs11.getString("inv"));
                    rs44 = preparedStatement42.executeQuery();
                    if (!rs44.next()) break block84;
                    try {
                        bean1.setIgst28("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    try {
                        tigst28 = tigst28 + Double.parseDouble(rs44.getString("nmt"));
                    }
                    catch (Exception exception) {}
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
            bean1.setInvoice_no(rs11.getString("inv"));
            bean1.setTcgst25("" + Math.round(tcgst25));
            bean1.setTcgst6("" + Math.round(tcgst6));
            bean1.setTcgst9("" + Math.round(tcgst9));
            bean1.setTcgst14("" + Math.round(tcgst14));
            bean1.setTsgst25("" + Math.round(tsgst25));
            bean1.setTsgst6("" + Math.round(tsgst6));
            bean1.setTsgst9("" + Math.round(tsgst9));
            bean1.setTsgst14("" + Math.round(tsgst14));
            bean1.setTigst5("" + Math.round(tigst5));
            bean1.setTigst12("" + Math.round(tigst12));
            bean1.setTigst18("" + Math.round(tigst18));
            bean1.setTigst28("" + Math.round(tigst28));
            report.add(bean1);
        }
        return report;
    }

    public List<purchase_bean> collection_summary_tax(String from_date, String to_date1, String mode) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = null;
        if (mode.equals("Cash")) {
            preparedStatement1 = con.prepareStatement("select date,job_card_no,invoice_no,vehicle_no,total,pay_mode,paybycash as tot from invoice where date between ? and ? and pay_mode IN('CASH','CARDANDCASH','partpaymentcash~CASH','PARTPAYMENT','INSURANCE','')");
        } else if (mode.equals("Cheque")) {
            preparedStatement1 = con.prepareStatement("select date,job_card_no,invoice_no,vehicle_no,total,pay_mode,paybycheque as tot  from invoice where date between ? and ? and pay_mode IN('CHEQUE','partpaymentcheque~CHEQUE','partpaymentcash~CASH')");
        } else if (mode.equals("Card")) {
            preparedStatement1 = con.prepareStatement("select date,job_card_no,invoice_no,vehicle_no,total,pay_mode,paybycredit  as tot  from invoice where date between ? and ? and pay_mode IN('CARD','partpaymentcard~CARD','partpaymentcash~CASH','CREDIT','CREDITCARD','CARDANDCASH')");
        }
        purchase_bean bean = new purchase_bean();
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        ResultSet rs11 = preparedStatement1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        double ttamount = 0.0;
        while (rs11.next()) {
            bean = new purchase_bean();
            bean.setDate(rs11.getString("date"));
            bean.setJob_card_no(rs11.getString("job_card_no"));
            bean.setInvoice_no(rs11.getString("invoice_no"));
            bean.setVechicle_no(rs11.getString("vehicle_no"));
            try {
                bean.setTotal("" + Math.round(Double.parseDouble(rs11.getString("tot"))));
                bean.setPay_mode(rs11.getString("pay_mode"));
                totalamount = totalamount.add(rs11.getBigDecimal("tot"));
                ttamount = totalamount.doubleValue();
                bean.setTotalamount1("" + Math.round(ttamount));
            }
            catch (Exception exception) {
                // empty catch block
            }
            PreparedStatement preparedStatement3 = con.prepareStatement("select cust_name from customer_master where cust_id=?");
            preparedStatement3.setString(1, rs11.getString("vehicle_no"));
            ResultSet rs33 = preparedStatement3.executeQuery();
            if (rs33.next()) {
                bean.setCust_name(rs33.getString("cust_name"));
            }
            report.add(bean);
        }
        return report;
    }

    public List<purchase_bean> collection_summary_taxip(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT lr_no as inv ,lr_date as date,company_id from lrformv where lr_date between ? and ?");
        purchase_bean bean = new purchase_bean();
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement1 " + preparedStatement1);
        ResultSet rs11 = preparedStatement1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        Double tcgst25 = 0.0;
        Double tcgst6 = 0.0;
        Double tcgst9 = 0.0;
        Double tcgst14 = 0.0;
        Double tsgst25 = 0.0;
        Double tsgst6 = 0.0;
        Double tsgst9 = 0.0;
        Double tsgst14 = 0.0;
        Double tigst5 = 0.0;
        Double tigst12 = 0.0;
        Double tigst18 = 0.0;
        Double tigst28 = 0.0;
        while (rs11.next()) {
            purchase_bean bean1;
            block85: {
                ResultSet rs44;
                PreparedStatement preparedStatement42;
                block84: {
                    block83: {
                        block82: {
                            block81: {
                                block80: {
                                    block79: {
                                        ResultSet rs55;
                                        PreparedStatement preparedStatement52;
                                        block78: {
                                            block77: {
                                                ResultSet rs33;
                                                PreparedStatement preparedStatement32;
                                                block76: {
                                                    block75: {
                                                        ResultSet rs22;
                                                        PreparedStatement preparedStatement22;
                                                        block74: {
                                                            bean1 = new purchase_bean();
                                                            try {
                                                                preparedStatement22 = con.prepareStatement("select SUM(cgstamount) as nmt FROM lrform_detailsv WHERE lr_no=? and cgstrate='2.5' group by  lr_no");
                                                                preparedStatement22.setString(1, rs11.getString("inv"));
                                                                rs22 = preparedStatement22.executeQuery();
                                                                if (!rs22.next()) break block74;
                                                                try {
                                                                    bean1.setCgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                                }
                                                                catch (Exception exception) {
                                                                    // empty catch block
                                                                }
                                                                try {
                                                                    tcgst25 = tcgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                                }
                                                                catch (Exception exception) {}
                                                            }
                                                            catch (Exception preparedStatement22) {
                                                                // empty catch block
                                                            }
                                                        }
                                                        try {
                                                            preparedStatement22 = con.prepareStatement("select SUM(sgstamount) as nmt FROM lrform_detailsv WHERE lr_no=? and sgstrate='2.5' group by  lr_no");
                                                            preparedStatement22.setString(1, rs11.getString("inv"));
                                                            rs22 = preparedStatement22.executeQuery();
                                                            if (!rs22.next()) break block75;
                                                            try {
                                                                bean1.setSgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                            }
                                                            catch (Exception exception) {
                                                                // empty catch block
                                                            }
                                                            try {
                                                                tsgst25 = tsgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                            }
                                                            catch (Exception exception) {}
                                                        }
                                                        catch (Exception preparedStatement23) {
                                                            // empty catch block
                                                        }
                                                    }
                                                    try {
                                                        preparedStatement32 = con.prepareStatement("select SUM(cgstamount) as nmt FROM lrform_detailsv WHERE lr_no=? and cgstrate='6'  group by  lr_no");
                                                        preparedStatement32.setString(1, rs11.getString("inv"));
                                                        rs33 = preparedStatement32.executeQuery();
                                                        if (!rs33.next()) break block76;
                                                        try {
                                                            System.out.println("total labour wct" + rs33.getString("nmt"));
                                                            bean1.setCgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                        }
                                                        catch (Exception exception) {
                                                            // empty catch block
                                                        }
                                                        try {
                                                            tcgst6 = tcgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                        }
                                                        catch (Exception exception) {}
                                                    }
                                                    catch (Exception preparedStatement32) {
                                                        // empty catch block
                                                    }
                                                }
                                                try {
                                                    preparedStatement32 = con.prepareStatement("select SUM(sgstamount) as nmt FROM lrform_detailsv WHERE lr_no=? and sgstrate='6'  group by  lr_no");
                                                    preparedStatement32.setString(1, rs11.getString("inv"));
                                                    rs33 = preparedStatement32.executeQuery();
                                                    if (!rs33.next()) break block77;
                                                    try {
                                                        bean1.setSgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                    }
                                                    catch (Exception exception) {
                                                        // empty catch block
                                                    }
                                                    try {
                                                        tsgst6 = tsgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                    }
                                                    catch (Exception exception) {}
                                                }
                                                catch (Exception preparedStatement33) {
                                                    // empty catch block
                                                }
                                            }
                                            try {
                                                preparedStatement52 = con.prepareStatement("select SUM(cgstamount) as nmt  FROM lrform_detailsv WHERE lr_no=? and cgstrate='9'    group by  lr_no");
                                                preparedStatement52.setString(1, rs11.getString("inv"));
                                                System.out.println("preparedStatement3 " + preparedStatement52);
                                                rs55 = preparedStatement52.executeQuery();
                                                if (!rs55.next()) break block78;
                                                try {
                                                    bean1.setCgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                                }
                                                catch (Exception exception) {
                                                    // empty catch block
                                                }
                                                try {
                                                    tcgst9 = tcgst9 + Double.parseDouble(rs55.getString("nmt"));
                                                }
                                                catch (Exception exception) {}
                                            }
                                            catch (Exception preparedStatement52) {
                                                // empty catch block
                                            }
                                        }
                                        try {
                                            preparedStatement52 = con.prepareStatement("select SUM(sgstamount) as nmt  FROM lrform_detailsv WHERE lr_no=? and sgstrate='9'    group by  lr_no");
                                            preparedStatement52.setString(1, rs11.getString("inv"));
                                            rs55 = preparedStatement52.executeQuery();
                                            if (!rs55.next()) break block79;
                                            try {
                                                bean1.setSgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                            }
                                            catch (Exception exception) {
                                                // empty catch block
                                            }
                                            try {
                                                tsgst9 = tsgst9 + Double.parseDouble(rs55.getString("nmt"));
                                            }
                                            catch (Exception exception) {}
                                        }
                                        catch (Exception preparedStatement53) {
                                            // empty catch block
                                        }
                                    }
                                    try {
                                        preparedStatement42 = con.prepareStatement("select SUM(cgstamount) as nmt FROM lrform_detailsv WHERE lr_no=?  and cgstrate='14'  group by  lr_no");
                                        preparedStatement42.setString(1, rs11.getString("inv"));
                                        rs44 = preparedStatement42.executeQuery();
                                        if (!rs44.next()) break block80;
                                        try {
                                            bean1.setCgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                        }
                                        catch (Exception exception) {
                                            // empty catch block
                                        }
                                        try {
                                            tcgst14 = tcgst14 + Double.parseDouble(rs44.getString("nmt"));
                                        }
                                        catch (Exception exception) {}
                                    }
                                    catch (Exception preparedStatement42) {
                                        // empty catch block
                                    }
                                }
                                try {
                                    preparedStatement42 = con.prepareStatement("select SUM(sgstamount) as nmt FROM lrform_detailsv WHERE lr_no=?  and sgstrate='14'  group by  lr_no");
                                    preparedStatement42.setString(1, rs11.getString("inv"));
                                    rs44 = preparedStatement42.executeQuery();
                                    if (!rs44.next()) break block81;
                                    try {
                                        bean1.setSgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                    }
                                    catch (Exception exception) {
                                        // empty catch block
                                    }
                                    try {
                                        tsgst14 = tsgst14 + Double.parseDouble(rs44.getString("nmt"));
                                    }
                                    catch (Exception exception) {}
                                }
                                catch (Exception preparedStatement43) {
                                    // empty catch block
                                }
                            }
                            try {
                                preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM lrform_detailsv WHERE lr_no=?  and igstrate='5'  group by  lr_no");
                                preparedStatement42.setString(1, rs11.getString("inv"));
                                rs44 = preparedStatement42.executeQuery();
                                if (!rs44.next()) break block82;
                                try {
                                    bean1.setIgst5("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                }
                                catch (Exception exception) {
                                    // empty catch block
                                }
                                try {
                                    tigst5 = tigst5 + Double.parseDouble(rs44.getString("nmt"));
                                }
                                catch (Exception exception) {}
                            }
                            catch (Exception preparedStatement44) {
                                // empty catch block
                            }
                        }
                        try {
                            preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM lrform_detailsv WHERE lr_no=?  and igstrate='12'  group by  lr_no");
                            preparedStatement42.setString(1, rs11.getString("inv"));
                            rs44 = preparedStatement42.executeQuery();
                            if (!rs44.next()) break block83;
                            try {
                                bean1.setIgst12("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            try {
                                tigst12 = tigst12 + Double.parseDouble(rs44.getString("nmt"));
                            }
                            catch (Exception exception) {}
                        }
                        catch (Exception preparedStatement45) {
                            // empty catch block
                        }
                    }
                    try {
                        preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM lrform_detailsv WHERE lr_no=?  and igstrate='18'  group by  lr_no");
                        preparedStatement42.setString(1, rs11.getString("inv"));
                        rs44 = preparedStatement42.executeQuery();
                        if (!rs44.next()) break block84;
                        try {
                            bean1.setIgst18("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        try {
                            tigst18 = tigst18 + Double.parseDouble(rs44.getString("nmt"));
                        }
                        catch (Exception exception) {}
                    }
                    catch (Exception preparedStatement46) {
                        // empty catch block
                    }
                }
                try {
                    preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM lrform_detailsv WHERE lr_no=?  and igstrate='28'  group by  lr_no");
                    preparedStatement42.setString(1, rs11.getString("inv"));
                    rs44 = preparedStatement42.executeQuery();
                    if (!rs44.next()) break block85;
                    try {
                        bean1.setIgst28("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    try {
                        tigst28 = tigst28 + Double.parseDouble(rs44.getString("nmt"));
                    }
                    catch (Exception exception) {}
                }
                catch (Exception preparedStatement47) {
                    // empty catch block
                }
            }
            PreparedStatement preparedStatement = con.prepareStatement("select * from company_master where company_id=?");
            preparedStatement.setString(1, rs11.getString("company_id"));
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                bean1.setCust_name(resultSet.getString("company_name"));
                bean1.setGstnno(resultSet.getString("vatno"));
            }
            bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
            bean1.setInvoice_no(rs11.getString("inv"));
            bean1.setTcgst25("" + Math.round(tcgst25));
            bean1.setTcgst6("" + Math.round(tcgst6));
            bean1.setTcgst9("" + Math.round(tcgst9));
            bean1.setTcgst14("" + Math.round(tcgst14));
            bean1.setTsgst25("" + Math.round(tsgst25));
            bean1.setTsgst6("" + Math.round(tsgst6));
            bean1.setTsgst9("" + Math.round(tsgst9));
            bean1.setTsgst14("" + Math.round(tsgst14));
            bean1.setTigst5("" + Math.round(tigst5));
            bean1.setTigst12("" + Math.round(tigst12));
            bean1.setTigst18("" + Math.round(tigst18));
            bean1.setTigst28("" + Math.round(tigst28));
            report.add(bean1);
        }
        return report;
    }

    public List<purchase_bean> PurchaseReturnReport(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT lr_no as inv ,lr_date as date from lrformv_sales_return where lr_date between ? and ?");
        purchase_bean bean = new purchase_bean();
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
        ResultSet rs11 = preparedStatement1.executeQuery();
        BigDecimal totalamount = BigDecimal.ZERO;
        Double tcgst25 = 0.0;
        Double tcgst6 = 0.0;
        Double tcgst9 = 0.0;
        Double tcgst14 = 0.0;
        Double tsgst25 = 0.0;
        Double tsgst6 = 0.0;
        Double tsgst9 = 0.0;
        Double tsgst14 = 0.0;
        Double tigst5 = 0.0;
        Double tigst12 = 0.0;
        Double tigst18 = 0.0;
        Double tigst28 = 0.0;
        while (rs11.next()) {
            purchase_bean bean1;
            block84: {
                ResultSet rs44;
                PreparedStatement preparedStatement42;
                block83: {
                    block82: {
                        block81: {
                            block80: {
                                block79: {
                                    block78: {
                                        ResultSet rs55;
                                        PreparedStatement preparedStatement52;
                                        block77: {
                                            block76: {
                                                ResultSet rs33;
                                                PreparedStatement preparedStatement32;
                                                block75: {
                                                    block74: {
                                                        ResultSet rs22;
                                                        PreparedStatement preparedStatement22;
                                                        block73: {
                                                            bean1 = new purchase_bean();
                                                            try {
                                                                preparedStatement22 = con.prepareStatement("select SUM(cgstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=? and cgstrate='2.5' group by  lr_no");
                                                                preparedStatement22.setString(1, rs11.getString("inv"));
                                                                rs22 = preparedStatement22.executeQuery();
                                                                if (!rs22.next()) break block73;
                                                                try {
                                                                    bean1.setCgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                                }
                                                                catch (Exception exception) {
                                                                    // empty catch block
                                                                }
                                                                try {
                                                                    tcgst25 = tcgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                                }
                                                                catch (Exception exception) {}
                                                            }
                                                            catch (Exception preparedStatement22) {
                                                                // empty catch block
                                                            }
                                                        }
                                                        try {
                                                            preparedStatement22 = con.prepareStatement("select SUM(sgstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=? and sgstrate='2.5' group by  lr_no");
                                                            preparedStatement22.setString(1, rs11.getString("inv"));
                                                            rs22 = preparedStatement22.executeQuery();
                                                            if (!rs22.next()) break block74;
                                                            try {
                                                                bean1.setSgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                            }
                                                            catch (Exception exception) {
                                                                // empty catch block
                                                            }
                                                            try {
                                                                tsgst25 = tsgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                            }
                                                            catch (Exception exception) {}
                                                        }
                                                        catch (Exception preparedStatement23) {
                                                            // empty catch block
                                                        }
                                                    }
                                                    try {
                                                        preparedStatement32 = con.prepareStatement("select SUM(cgstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=? and cgstrate='6'  group by  lr_no");
                                                        preparedStatement32.setString(1, rs11.getString("inv"));
                                                        rs33 = preparedStatement32.executeQuery();
                                                        if (!rs33.next()) break block75;
                                                        try {
                                                            System.out.println("total labour wct" + rs33.getString("nmt"));
                                                            bean1.setCgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                        }
                                                        catch (Exception exception) {
                                                            // empty catch block
                                                        }
                                                        try {
                                                            tcgst6 = tcgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                        }
                                                        catch (Exception exception) {}
                                                    }
                                                    catch (Exception preparedStatement32) {
                                                        // empty catch block
                                                    }
                                                }
                                                try {
                                                    preparedStatement32 = con.prepareStatement("select SUM(sgstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=? and sgstrate='6'  group by  lr_no");
                                                    preparedStatement32.setString(1, rs11.getString("inv"));
                                                    rs33 = preparedStatement32.executeQuery();
                                                    if (!rs33.next()) break block76;
                                                    try {
                                                        bean1.setSgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                    }
                                                    catch (Exception exception) {
                                                        // empty catch block
                                                    }
                                                    try {
                                                        tsgst6 = tsgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                    }
                                                    catch (Exception exception) {}
                                                }
                                                catch (Exception preparedStatement33) {
                                                    // empty catch block
                                                }
                                            }
                                            try {
                                                preparedStatement52 = con.prepareStatement("select SUM(cgstamount) as nmt  FROM lrform_detailsv_sales_return WHERE lr_no=? and cgstrate='9'    group by  lr_no");
                                                preparedStatement52.setString(1, rs11.getString("inv"));
                                                System.out.println("preparedStatement3 " + preparedStatement52);
                                                rs55 = preparedStatement52.executeQuery();
                                                if (!rs55.next()) break block77;
                                                try {
                                                    bean1.setCgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                                }
                                                catch (Exception exception) {
                                                    // empty catch block
                                                }
                                                try {
                                                    tcgst9 = tcgst9 + Double.parseDouble(rs55.getString("nmt"));
                                                }
                                                catch (Exception exception) {}
                                            }
                                            catch (Exception preparedStatement52) {
                                                // empty catch block
                                            }
                                        }
                                        try {
                                            preparedStatement52 = con.prepareStatement("select SUM(sgstamount) as nmt  FROM lrform_detailsv_sales_return WHERE lr_no=? and sgstrate='9'    group by  lr_no");
                                            preparedStatement52.setString(1, rs11.getString("inv"));
                                            rs55 = preparedStatement52.executeQuery();
                                            if (!rs55.next()) break block78;
                                            try {
                                                bean1.setSgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                            }
                                            catch (Exception exception) {
                                                // empty catch block
                                            }
                                            try {
                                                tsgst9 = tsgst9 + Double.parseDouble(rs55.getString("nmt"));
                                            }
                                            catch (Exception exception) {}
                                        }
                                        catch (Exception preparedStatement53) {
                                            // empty catch block
                                        }
                                    }
                                    try {
                                        preparedStatement42 = con.prepareStatement("select SUM(cgstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=?  and cgstrate='14'  group by  lr_no");
                                        preparedStatement42.setString(1, rs11.getString("inv"));
                                        rs44 = preparedStatement42.executeQuery();
                                        if (!rs44.next()) break block79;
                                        try {
                                            bean1.setCgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                        }
                                        catch (Exception exception) {
                                            // empty catch block
                                        }
                                        try {
                                            tcgst14 = tcgst14 + Double.parseDouble(rs44.getString("nmt"));
                                        }
                                        catch (Exception exception) {}
                                    }
                                    catch (Exception preparedStatement42) {
                                        // empty catch block
                                    }
                                }
                                try {
                                    preparedStatement42 = con.prepareStatement("select SUM(sgstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=?  and sgstrate='14'  group by  lr_no");
                                    preparedStatement42.setString(1, rs11.getString("inv"));
                                    rs44 = preparedStatement42.executeQuery();
                                    if (!rs44.next()) break block80;
                                    try {
                                        bean1.setSgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                    }
                                    catch (Exception exception) {
                                        // empty catch block
                                    }
                                    try {
                                        tsgst14 = tsgst14 + Double.parseDouble(rs44.getString("nmt"));
                                    }
                                    catch (Exception exception) {}
                                }
                                catch (Exception preparedStatement43) {
                                    // empty catch block
                                }
                            }
                            try {
                                preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=?  and igstrate='5'  group by  lr_no");
                                preparedStatement42.setString(1, rs11.getString("inv"));
                                rs44 = preparedStatement42.executeQuery();
                                if (!rs44.next()) break block81;
                                try {
                                    bean1.setIgst5("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                }
                                catch (Exception exception) {
                                    // empty catch block
                                }
                                try {
                                    tigst5 = tigst5 + Double.parseDouble(rs44.getString("nmt"));
                                }
                                catch (Exception exception) {}
                            }
                            catch (Exception preparedStatement44) {
                                // empty catch block
                            }
                        }
                        try {
                            preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=?  and igstrate='12'  group by  lr_no");
                            preparedStatement42.setString(1, rs11.getString("inv"));
                            rs44 = preparedStatement42.executeQuery();
                            if (!rs44.next()) break block82;
                            try {
                                bean1.setIgst12("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            try {
                                tigst12 = tigst12 + Double.parseDouble(rs44.getString("nmt"));
                            }
                            catch (Exception exception) {}
                        }
                        catch (Exception preparedStatement45) {
                            // empty catch block
                        }
                    }
                    try {
                        preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=?  and igstrate='18'  group by  lr_no");
                        preparedStatement42.setString(1, rs11.getString("inv"));
                        rs44 = preparedStatement42.executeQuery();
                        if (!rs44.next()) break block83;
                        try {
                            bean1.setIgst18("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        try {
                            tigst18 = tigst18 + Double.parseDouble(rs44.getString("nmt"));
                        }
                        catch (Exception exception) {}
                    }
                    catch (Exception preparedStatement46) {
                        // empty catch block
                    }
                }
                try {
                    preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM lrform_detailsv_sales_return WHERE lr_no=?  and igstrate='28'  group by  lr_no");
                    preparedStatement42.setString(1, rs11.getString("inv"));
                    rs44 = preparedStatement42.executeQuery();
                    if (!rs44.next()) break block84;
                    try {
                        bean1.setIgst28("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    try {
                        tigst28 = tigst28 + Double.parseDouble(rs44.getString("nmt"));
                    }
                    catch (Exception exception) {}
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
            bean1.setInvoice_no(rs11.getString("inv"));
            bean1.setTcgst25("" + Math.round(tcgst25));
            bean1.setTcgst6("" + Math.round(tcgst6));
            bean1.setTcgst9("" + Math.round(tcgst9));
            bean1.setTcgst14("" + Math.round(tcgst14));
            bean1.setTsgst25("" + Math.round(tsgst25));
            bean1.setTsgst6("" + Math.round(tsgst6));
            bean1.setTsgst9("" + Math.round(tsgst9));
            bean1.setTsgst14("" + Math.round(tsgst14));
            bean1.setTigst5("" + Math.round(tigst5));
            bean1.setTigst12("" + Math.round(tigst12));
            bean1.setTigst18("" + Math.round(tigst18));
            bean1.setTigst28("" + Math.round(tigst28));
            report.add(bean1);
        }
        return report;
    }

    public List<purchase_bean> collection_summary_taxactual(String from_date, String to_date1) throws SQLException, Exception {
        ResultSet rs22;
        PreparedStatement preparedStatement25;
        ResultSet rs222;
        PreparedStatement preparedStatement222;
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        Double tcgsti = 0.0;
        Double tcgsto = 0.0;
        Double tsgsti = 0.0;
        Double tsgsto = 0.0;
        Double tigsti = 0.0;
        Double tigsto = 0.0;
        purchase_bean bean2 = new purchase_bean();
        bean2.setCgst6("OUTPUT");
        try {
            preparedStatement222 = con.prepareStatement("select SUM(invoice_tax_details.cgstamount) as nmt FROM invoice,invoice_tax_details where invoice.invoice_no=invoice_tax_details.invoice_no and  invoice.date between ? and ?");
            preparedStatement222.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement222.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            System.out.println("preparedStatement1 " + preparedStatement222);
            rs222 = preparedStatement222.executeQuery();
            if (rs222.next()) {
                try {
                    bean2.setCgst25("" + Math.round(Double.parseDouble(rs222.getString("nmt"))));
                    tcgsto = Math.round(Double.parseDouble(rs222.getString("nmt")));
                }
                catch (Exception exception) {}
            }
        }
        catch (Exception preparedStatement222) {
            // empty catch block
        }
        try {
            preparedStatement222 = con.prepareStatement("select SUM(invoice_tax_details.sgstamount) as nmt FROM invoice,invoice_tax_details where invoice.invoice_no=invoice_tax_details.invoice_no and  invoice.date between ? and ?");
            preparedStatement222.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement222.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            System.out.println("preparedStatement1 " + preparedStatement222);
            rs222 = preparedStatement222.executeQuery();
            if (rs222.next()) {
                try {
                    bean2.setSgst25("" + Math.round(Double.parseDouble(rs222.getString("nmt"))));
                    tsgsto = Math.round(Double.parseDouble(rs222.getString("nmt")));
                }
                catch (Exception exception) {}
            }
        }
        catch (Exception preparedStatement23) {
            // empty catch block
        }
        try {
            preparedStatement222 = con.prepareStatement("select SUM(invoice_tax_details.igstamount) as nmt FROM invoice,invoice_tax_details where invoice.invoice_no=invoice_tax_details.invoice_no and  invoice.date between ? and ?");
            preparedStatement222.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement222.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            System.out.println("preparedStatement1 " + preparedStatement222);
            rs222 = preparedStatement222.executeQuery();
            if (rs222.next()) {
                try {
                    bean2.setIgst5("" + Math.round(Double.parseDouble(rs222.getString("nmt"))));
                    tigsto = Math.round(Double.parseDouble(rs222.getString("nmt")));
                }
                catch (Exception exception) {}
            }
        }
        catch (Exception preparedStatement24) {
            // empty catch block
        }
        report.add(bean2);
        purchase_bean bean1 = new purchase_bean();
        bean1.setCgst6("INPUT");
        try {
            preparedStatement25 = con.prepareStatement("select SUM(lrform_detailsv.cgstamount) as nmt FROM lrformv,lrform_detailsv where lrformv.lr_no=lrform_detailsv.lr_no and  lrformv.lr_date between ? and ?");
            System.out.println("preparedStatement1 " + preparedStatement25);
            preparedStatement25.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement25.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            System.out.println("preparedStatement1 " + preparedStatement25);
            rs22 = preparedStatement25.executeQuery();
            if (rs22.next()) {
                try {
                    bean1.setCgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                    tcgsti = Math.round(Double.parseDouble(rs22.getString("nmt")));
                }
                catch (Exception exception) {}
            }
        }
        catch (Exception preparedStatement25) {
            // empty catch block
        }
        try {
            preparedStatement25 = con.prepareStatement("select SUM(lrform_detailsv.sgstamount) as nmt FROM lrformv,lrform_detailsv where lrformv.lr_no=lrform_detailsv.lr_no and  lrformv.lr_date between ? and ?");
            preparedStatement25.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement25.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            System.out.println("preparedStatement1 " + preparedStatement25);
            rs22 = preparedStatement25.executeQuery();
            if (rs22.next()) {
                try {
                    bean1.setSgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                    tsgsti = Math.round(Double.parseDouble(rs22.getString("nmt")));
                }
                catch (Exception exception) {}
            }
        }
        catch (Exception preparedStatement26) {
            // empty catch block
        }
        try {
            preparedStatement25 = con.prepareStatement("select SUM(lrform_detailsv.igstamount) as nmt FROM lrformv,lrform_detailsv where lrformv.lr_no=lrform_detailsv.lr_no and  lrformv.lr_date between ? and ?");
            preparedStatement25.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement25.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            System.out.println("preparedStatement1 " + preparedStatement25);
            rs22 = preparedStatement25.executeQuery();
            if (rs22.next()) {
                try {
                    bean1.setIgst5("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                    tigsti = Math.round(Double.parseDouble(rs22.getString("nmt")));
                }
                catch (Exception exception) {}
            }
        }
        catch (Exception preparedStatement27) {
            // empty catch block
        }
        report.add(bean1);
        purchase_bean bean3 = new purchase_bean();
        bean3.setCgst6("TOTAL");
        bean3.setCgst25("" + (tcgsto - tcgsti));
        bean3.setSgst25("" + (tsgsto - tsgsti));
        bean3.setIgst5("" + (tigsto - tigsti));
        report.add(bean3);
        return report;
    }

    public List<purchase_bean> salereportsubmit(String datefrom, String dateto) throws SQLException, Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv ,date,total,vehicle_no from invoice where date between ? and ?  and wotax='yes' ");
        purchase_bean bean = new purchase_bean();
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement1 " + preparedStatement1);
        ResultSet rs11 = preparedStatement1.executeQuery();
        Double totalamount = 0.0;
        Double tcgst25 = 0.0;
        Double tcgst6 = 0.0;
        Double tcgst9 = 0.0;
        Double tcgst14 = 0.0;
        Double tsgst25 = 0.0;
        Double tsgst6 = 0.0;
        Double tsgst9 = 0.0;
        Double tsgst14 = 0.0;
        Double tigst5 = 0.0;
        Double tigst12 = 0.0;
        Double tigst18 = 0.0;
        Double tigst28 = 0.0;
        while (rs11.next()) {
            purchase_bean bean1;
            block89: {
                ResultSet rs44;
                PreparedStatement preparedStatement42;
                block88: {
                    block87: {
                        block86: {
                            block85: {
                                block84: {
                                    block83: {
                                        ResultSet rs55;
                                        PreparedStatement preparedStatement52;
                                        block82: {
                                            block81: {
                                                ResultSet rs33;
                                                PreparedStatement preparedStatement32;
                                                block80: {
                                                    block79: {
                                                        ResultSet rs22;
                                                        PreparedStatement preparedStatement22;
                                                        block78: {
                                                            bean1 = new purchase_bean();
                                                            try {
                                                                preparedStatement22 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=? and cgstrate='2.5' group by  invoice_no");
                                                                preparedStatement22.setString(1, rs11.getString("inv"));
                                                                rs22 = preparedStatement22.executeQuery();
                                                                if (!rs22.next()) break block78;
                                                                try {
                                                                    bean1.setCgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                                }
                                                                catch (Exception exception) {
                                                                    // empty catch block
                                                                }
                                                                try {
                                                                    tcgst25 = tcgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                                }
                                                                catch (Exception exception) {}
                                                            }
                                                            catch (Exception preparedStatement22) {
                                                                // empty catch block
                                                            }
                                                        }
                                                        try {
                                                            preparedStatement22 = con.prepareStatement("select SUM(sgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=? and sgstrate='2.5' group by  invoice_no");
                                                            preparedStatement22.setString(1, rs11.getString("inv"));
                                                            rs22 = preparedStatement22.executeQuery();
                                                            if (!rs22.next()) break block79;
                                                            try {
                                                                bean1.setSgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                            }
                                                            catch (Exception exception) {
                                                                // empty catch block
                                                            }
                                                            try {
                                                                tsgst25 = tsgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                            }
                                                            catch (Exception exception) {}
                                                        }
                                                        catch (Exception preparedStatement23) {
                                                            // empty catch block
                                                        }
                                                    }
                                                    try {
                                                        preparedStatement32 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=? and cgstrate='6'  group by  invoice_no");
                                                        preparedStatement32.setString(1, rs11.getString("inv"));
                                                        rs33 = preparedStatement32.executeQuery();
                                                        if (!rs33.next()) break block80;
                                                        try {
                                                            System.out.println("total labour wct" + rs33.getString("nmt"));
                                                            bean1.setCgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                        }
                                                        catch (Exception exception) {
                                                            // empty catch block
                                                        }
                                                        try {
                                                            tcgst6 = tcgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                        }
                                                        catch (Exception exception) {}
                                                    }
                                                    catch (Exception preparedStatement32) {
                                                        // empty catch block
                                                    }
                                                }
                                                try {
                                                    preparedStatement32 = con.prepareStatement("select SUM(sgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=? and sgstrate='6'  group by  invoice_no");
                                                    preparedStatement32.setString(1, rs11.getString("inv"));
                                                    rs33 = preparedStatement32.executeQuery();
                                                    if (!rs33.next()) break block81;
                                                    try {
                                                        bean1.setSgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                    }
                                                    catch (Exception exception) {
                                                        // empty catch block
                                                    }
                                                    try {
                                                        tsgst6 = tsgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                    }
                                                    catch (Exception exception) {}
                                                }
                                                catch (Exception preparedStatement33) {
                                                    // empty catch block
                                                }
                                            }
                                            try {
                                                preparedStatement52 = con.prepareStatement("select SUM(cgstamount) as nmt ,net_amt FROM invoice_tax_details WHERE invoice_no=? and cgstrate='9'    group by  invoice_no");
                                                preparedStatement52.setString(1, rs11.getString("inv"));
                                                rs55 = preparedStatement52.executeQuery();
                                                if (!rs55.next()) break block82;
                                                try {
                                                    bean1.setCgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                                }
                                                catch (Exception exception) {
                                                    // empty catch block
                                                }
                                                try {
                                                    tcgst9 = tcgst9 + Double.parseDouble(rs55.getString("nmt"));
                                                }
                                                catch (Exception exception) {}
                                            }
                                            catch (Exception preparedStatement52) {
                                                // empty catch block
                                            }
                                        }
                                        try {
                                            preparedStatement52 = con.prepareStatement("select SUM(sgstamount) as nmt ,net_amt FROM invoice_tax_details WHERE invoice_no=? and sgstrate='9'    group by  invoice_no");
                                            preparedStatement52.setString(1, rs11.getString("inv"));
                                            rs55 = preparedStatement52.executeQuery();
                                            if (!rs55.next()) break block83;
                                            try {
                                                bean1.setSgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                            }
                                            catch (Exception exception) {
                                                // empty catch block
                                            }
                                            try {
                                                tsgst9 = tsgst9 + Double.parseDouble(rs55.getString("nmt"));
                                            }
                                            catch (Exception exception) {}
                                        }
                                        catch (Exception preparedStatement53) {
                                            // empty catch block
                                        }
                                    }
                                    try {
                                        preparedStatement42 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and cgstrate='14'  group by  invoice_no");
                                        preparedStatement42.setString(1, rs11.getString("inv"));
                                        rs44 = preparedStatement42.executeQuery();
                                        if (!rs44.next()) break block84;
                                        try {
                                            bean1.setCgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                        }
                                        catch (Exception exception) {
                                            // empty catch block
                                        }
                                        try {
                                            tcgst14 = tcgst14 + Double.parseDouble(rs44.getString("nmt"));
                                        }
                                        catch (Exception exception) {}
                                    }
                                    catch (Exception preparedStatement42) {
                                        // empty catch block
                                    }
                                }
                                try {
                                    preparedStatement42 = con.prepareStatement("select SUM(sgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and sgstrate='14'  group by  invoice_no");
                                    preparedStatement42.setString(1, rs11.getString("inv"));
                                    rs44 = preparedStatement42.executeQuery();
                                    if (!rs44.next()) break block85;
                                    try {
                                        bean1.setSgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                    }
                                    catch (Exception exception) {
                                        // empty catch block
                                    }
                                    try {
                                        tsgst14 = tsgst14 + Double.parseDouble(rs44.getString("nmt"));
                                    }
                                    catch (Exception exception) {}
                                }
                                catch (Exception preparedStatement43) {
                                    // empty catch block
                                }
                            }
                            try {
                                preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and igstrate='5'  group by  invoice_no");
                                preparedStatement42.setString(1, rs11.getString("inv"));
                                rs44 = preparedStatement42.executeQuery();
                                if (!rs44.next()) break block86;
                                try {
                                    bean1.setIgst5("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                }
                                catch (Exception exception) {
                                    // empty catch block
                                }
                                try {
                                    tigst5 = tigst5 + Double.parseDouble(rs44.getString("nmt"));
                                }
                                catch (Exception exception) {}
                            }
                            catch (Exception preparedStatement44) {
                                // empty catch block
                            }
                        }
                        try {
                            preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and igstrate='12'  group by  invoice_no");
                            preparedStatement42.setString(1, rs11.getString("inv"));
                            rs44 = preparedStatement42.executeQuery();
                            if (!rs44.next()) break block87;
                            try {
                                bean1.setIgst12("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            try {
                                tigst12 = tigst12 + Double.parseDouble(rs44.getString("nmt"));
                            }
                            catch (Exception exception) {}
                        }
                        catch (Exception preparedStatement45) {
                            // empty catch block
                        }
                    }
                    try {
                        preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and igstrate='18'  group by  invoice_no");
                        preparedStatement42.setString(1, rs11.getString("inv"));
                        rs44 = preparedStatement42.executeQuery();
                        if (!rs44.next()) break block88;
                        try {
                            bean1.setIgst18("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        try {
                            tigst18 = tigst18 + Double.parseDouble(rs44.getString("nmt"));
                        }
                        catch (Exception exception) {}
                    }
                    catch (Exception preparedStatement46) {
                        // empty catch block
                    }
                }
                try {
                    preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  and igstrate='28'  group by  invoice_no");
                    preparedStatement42.setString(1, rs11.getString("inv"));
                    rs44 = preparedStatement42.executeQuery();
                    if (!rs44.next()) break block89;
                    try {
                        bean1.setIgst28("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    try {
                        tigst28 = tigst28 + Double.parseDouble(rs44.getString("nmt"));
                    }
                    catch (Exception exception) {}
                }
                catch (Exception preparedStatement47) {
                    // empty catch block
                }
            }
            try {
                totalamount = totalamount + Double.parseDouble(rs11.getString("total"));
            }
            catch (Exception preparedStatement47) {
                // empty catch block
            }
            try {
                PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master where cust_id='" + rs11.getString("vehicle_no") + "'");
                ResultSet resultSetx = preparedStatementx.executeQuery();
                if (resultSetx.next()) {
                    bean1.setCust_name(resultSetx.getString("cust_name"));
                    bean1.setGstnno(resultSetx.getString("company_vat"));
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
            bean1.setInvoice_no(rs11.getString("inv"));
            bean1.setTcgst25("" + Math.round(tcgst25));
            bean1.setTcgst6("" + Math.round(tcgst6));
            bean1.setTcgst9("" + Math.round(tcgst9));
            bean1.setTcgst14("" + Math.round(tcgst14));
            bean1.setTotalnetamt(rs11.getString("total"));
            bean1.setTotalamount1("" + Math.round(totalamount));
            bean1.setTsgst25("" + Math.round(tsgst25));
            bean1.setTsgst6("" + Math.round(tsgst6));
            bean1.setTsgst9("" + Math.round(tsgst9));
            bean1.setTsgst14("" + Math.round(tsgst14));
            bean1.setTigst5("" + Math.round(tigst5));
            bean1.setTigst12("" + Math.round(tigst12));
            bean1.setTigst18("" + Math.round(tigst18));
            bean1.setTigst28("" + Math.round(tigst28));
            report.add(bean1);
        }
        System.out.println("report size " + report.size());
        return report;
    }

    public List<purchase_bean> salereturnreportsubmit(String datefrom, String dateto) throws SQLException, Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv ,date,total,vehicle_no from invoice_sales_return where date between ? and ?");
        purchase_bean bean = new purchase_bean();
        preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
        preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
        System.out.println("preparedStatement1 " + preparedStatement1);
        ResultSet rs11 = preparedStatement1.executeQuery();
        Double totalamount = 0.0;
        Double tcgst25 = 0.0;
        Double tcgst6 = 0.0;
        Double tcgst9 = 0.0;
        Double tcgst14 = 0.0;
        Double tsgst25 = 0.0;
        Double tsgst6 = 0.0;
        Double tsgst9 = 0.0;
        Double tsgst14 = 0.0;
        Double tigst5 = 0.0;
        Double tigst12 = 0.0;
        Double tigst18 = 0.0;
        Double tigst28 = 0.0;
        while (rs11.next()) {
            purchase_bean bean1;
            block89: {
                ResultSet rs44;
                PreparedStatement preparedStatement42;
                block88: {
                    block87: {
                        block86: {
                            block85: {
                                block84: {
                                    block83: {
                                        ResultSet rs55;
                                        PreparedStatement preparedStatement52;
                                        block82: {
                                            block81: {
                                                ResultSet rs33;
                                                PreparedStatement preparedStatement32;
                                                block80: {
                                                    block79: {
                                                        ResultSet rs22;
                                                        PreparedStatement preparedStatement22;
                                                        block78: {
                                                            bean1 = new purchase_bean();
                                                            try {
                                                                preparedStatement22 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=? and cgstrate='2.5' group by  invoice_no");
                                                                preparedStatement22.setString(1, rs11.getString("inv"));
                                                                rs22 = preparedStatement22.executeQuery();
                                                                if (!rs22.next()) break block78;
                                                                try {
                                                                    bean1.setCgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                                }
                                                                catch (Exception exception) {
                                                                    // empty catch block
                                                                }
                                                                try {
                                                                    tcgst25 = tcgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                                }
                                                                catch (Exception exception) {}
                                                            }
                                                            catch (Exception preparedStatement22) {
                                                                // empty catch block
                                                            }
                                                        }
                                                        try {
                                                            preparedStatement22 = con.prepareStatement("select SUM(sgstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=? and sgstrate='2.5' group by  invoice_no");
                                                            preparedStatement22.setString(1, rs11.getString("inv"));
                                                            rs22 = preparedStatement22.executeQuery();
                                                            if (!rs22.next()) break block79;
                                                            try {
                                                                bean1.setSgst25("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                                                            }
                                                            catch (Exception exception) {
                                                                // empty catch block
                                                            }
                                                            try {
                                                                tsgst25 = tsgst25 + Double.parseDouble(rs22.getString("nmt"));
                                                            }
                                                            catch (Exception exception) {}
                                                        }
                                                        catch (Exception preparedStatement23) {
                                                            // empty catch block
                                                        }
                                                    }
                                                    try {
                                                        preparedStatement32 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=? and cgstrate='6'  group by  invoice_no");
                                                        preparedStatement32.setString(1, rs11.getString("inv"));
                                                        rs33 = preparedStatement32.executeQuery();
                                                        if (!rs33.next()) break block80;
                                                        try {
                                                            System.out.println("total labour wct" + rs33.getString("nmt"));
                                                            bean1.setCgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                        }
                                                        catch (Exception exception) {
                                                            // empty catch block
                                                        }
                                                        try {
                                                            tcgst6 = tcgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                        }
                                                        catch (Exception exception) {}
                                                    }
                                                    catch (Exception preparedStatement32) {
                                                        // empty catch block
                                                    }
                                                }
                                                try {
                                                    preparedStatement32 = con.prepareStatement("select SUM(sgstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=? and sgstrate='6'  group by  invoice_no");
                                                    preparedStatement32.setString(1, rs11.getString("inv"));
                                                    rs33 = preparedStatement32.executeQuery();
                                                    if (!rs33.next()) break block81;
                                                    try {
                                                        bean1.setSgst6("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                                                    }
                                                    catch (Exception exception) {
                                                        // empty catch block
                                                    }
                                                    try {
                                                        tsgst6 = tsgst6 + Double.parseDouble(rs33.getString("nmt"));
                                                    }
                                                    catch (Exception exception) {}
                                                }
                                                catch (Exception preparedStatement33) {
                                                    // empty catch block
                                                }
                                            }
                                            try {
                                                preparedStatement52 = con.prepareStatement("select SUM(cgstamount) as nmt ,net_amt FROM invoice_tax_details_sales_return WHERE invoice_no=? and cgstrate='9'    group by  invoice_no");
                                                preparedStatement52.setString(1, rs11.getString("inv"));
                                                rs55 = preparedStatement52.executeQuery();
                                                if (!rs55.next()) break block82;
                                                try {
                                                    bean1.setCgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                                }
                                                catch (Exception exception) {
                                                    // empty catch block
                                                }
                                                try {
                                                    tcgst9 = tcgst9 + Double.parseDouble(rs55.getString("nmt"));
                                                }
                                                catch (Exception exception) {}
                                            }
                                            catch (Exception preparedStatement52) {
                                                // empty catch block
                                            }
                                        }
                                        try {
                                            preparedStatement52 = con.prepareStatement("select SUM(sgstamount) as nmt ,net_amt FROM invoice_tax_details_sales_return WHERE invoice_no=? and sgstrate='9'    group by  invoice_no");
                                            preparedStatement52.setString(1, rs11.getString("inv"));
                                            rs55 = preparedStatement52.executeQuery();
                                            if (!rs55.next()) break block83;
                                            try {
                                                bean1.setSgst9("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                                            }
                                            catch (Exception exception) {
                                                // empty catch block
                                            }
                                            try {
                                                tsgst9 = tsgst9 + Double.parseDouble(rs55.getString("nmt"));
                                            }
                                            catch (Exception exception) {}
                                        }
                                        catch (Exception preparedStatement53) {
                                            // empty catch block
                                        }
                                    }
                                    try {
                                        preparedStatement42 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=?  and cgstrate='14'  group by  invoice_no");
                                        preparedStatement42.setString(1, rs11.getString("inv"));
                                        rs44 = preparedStatement42.executeQuery();
                                        if (!rs44.next()) break block84;
                                        try {
                                            bean1.setCgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                        }
                                        catch (Exception exception) {
                                            // empty catch block
                                        }
                                        try {
                                            tcgst14 = tcgst14 + Double.parseDouble(rs44.getString("nmt"));
                                        }
                                        catch (Exception exception) {}
                                    }
                                    catch (Exception preparedStatement42) {
                                        // empty catch block
                                    }
                                }
                                try {
                                    preparedStatement42 = con.prepareStatement("select SUM(sgstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=?  and sgstrate='14'  group by  invoice_no");
                                    preparedStatement42.setString(1, rs11.getString("inv"));
                                    rs44 = preparedStatement42.executeQuery();
                                    if (!rs44.next()) break block85;
                                    try {
                                        bean1.setSgst14("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                    }
                                    catch (Exception exception) {
                                        // empty catch block
                                    }
                                    try {
                                        tsgst14 = tsgst14 + Double.parseDouble(rs44.getString("nmt"));
                                    }
                                    catch (Exception exception) {}
                                }
                                catch (Exception preparedStatement43) {
                                    // empty catch block
                                }
                            }
                            try {
                                preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=?  and igstrate='5'  group by  invoice_no");
                                preparedStatement42.setString(1, rs11.getString("inv"));
                                rs44 = preparedStatement42.executeQuery();
                                if (!rs44.next()) break block86;
                                try {
                                    bean1.setIgst5("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                                }
                                catch (Exception exception) {
                                    // empty catch block
                                }
                                try {
                                    tigst5 = tigst5 + Double.parseDouble(rs44.getString("nmt"));
                                }
                                catch (Exception exception) {}
                            }
                            catch (Exception preparedStatement44) {
                                // empty catch block
                            }
                        }
                        try {
                            preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=?  and igstrate='12'  group by  invoice_no");
                            preparedStatement42.setString(1, rs11.getString("inv"));
                            rs44 = preparedStatement42.executeQuery();
                            if (!rs44.next()) break block87;
                            try {
                                bean1.setIgst12("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            try {
                                tigst12 = tigst12 + Double.parseDouble(rs44.getString("nmt"));
                            }
                            catch (Exception exception) {}
                        }
                        catch (Exception preparedStatement45) {
                            // empty catch block
                        }
                    }
                    try {
                        preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=?  and igstrate='18'  group by  invoice_no");
                        preparedStatement42.setString(1, rs11.getString("inv"));
                        rs44 = preparedStatement42.executeQuery();
                        if (!rs44.next()) break block88;
                        try {
                            bean1.setIgst18("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        try {
                            tigst18 = tigst18 + Double.parseDouble(rs44.getString("nmt"));
                        }
                        catch (Exception exception) {}
                    }
                    catch (Exception preparedStatement46) {
                        // empty catch block
                    }
                }
                try {
                    preparedStatement42 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details_sales_return WHERE invoice_no=?  and igstrate='28'  group by  invoice_no");
                    preparedStatement42.setString(1, rs11.getString("inv"));
                    rs44 = preparedStatement42.executeQuery();
                    if (!rs44.next()) break block89;
                    try {
                        bean1.setIgst28("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    try {
                        tigst28 = tigst28 + Double.parseDouble(rs44.getString("nmt"));
                    }
                    catch (Exception exception) {}
                }
                catch (Exception preparedStatement47) {
                    // empty catch block
                }
            }
            try {
                totalamount = totalamount + Double.parseDouble(rs11.getString("total"));
            }
            catch (Exception preparedStatement47) {
                // empty catch block
            }
            try {
                PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master where cust_id='" + rs11.getString("vehicle_no") + "'");
                ResultSet resultSetx = preparedStatementx.executeQuery();
                if (resultSetx.next()) {
                    bean1.setCust_name(resultSetx.getString("cust_name"));
                    bean1.setGstnno(resultSetx.getString("company_vat"));
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
            bean1.setInvoice_no(rs11.getString("inv"));
            bean1.setTcgst25("" + Math.round(tcgst25));
            bean1.setTcgst6("" + Math.round(tcgst6));
            bean1.setTcgst9("" + Math.round(tcgst9));
            bean1.setTcgst14("" + Math.round(tcgst14));
            bean1.setTotalnetamt(rs11.getString("total"));
            bean1.setTotalamount1("" + Math.round(totalamount));
            bean1.setTsgst25("" + Math.round(tsgst25));
            bean1.setTsgst6("" + Math.round(tsgst6));
            bean1.setTsgst9("" + Math.round(tsgst9));
            bean1.setTsgst14("" + Math.round(tsgst14));
            bean1.setTigst5("" + Math.round(tigst5));
            bean1.setTigst12("" + Math.round(tigst12));
            bean1.setTigst18("" + Math.round(tigst18));
            bean1.setTigst28("" + Math.round(tigst28));
            report.add(bean1);
        }
        System.out.println("report size " + report.size());
        return report;
    }

    public purchase_bean FetchspareMaterial(String autoinvoice) {
        purchase_bean bean1 = new purchase_bean();
        int sparesize = 0;
        ArrayList<String> inv = new ArrayList<String>();
        ArrayList<String> d1 = new ArrayList<String>();
        ArrayList<String> totamt = new ArrayList<String>();
        ArrayList<String> remamt = new ArrayList<String>();
        System.out.println(">>>>>>>");
        try {
            boolean sno = true;
            DBConnection connection = new DBConnection();
            Connection con = connection.getConnection();
            System.out.println(">>>>>>11111>");
            PreparedStatement pst = con.prepareStatement("select * from lrformv  where company_id='" + autoinvoice + "' and remaining_amount > 0 ");
            System.out.println("SQL:" + pst);
            ResultSet rs = pst.executeQuery();
            double totalmn = 0.0;
            double qtynew = 0.0;
            while (rs.next()) {
                inv.add(rs.getString("lr_no"));
                d1.add(rs.getString("lr_date"));
                totamt.add(rs.getString("net_amount"));
                remamt.add(rs.getString("remaining_amount"));
                ++sparesize;
            }
            try {
                con.close();
            }
            catch (Exception exception) {}
        }
        catch (Exception exception) {
            // empty catch block
        }
        bean1.setSparesize(sparesize);
        bean1.setInv1(inv);
        bean1.setD11(d1);
        bean1.setTotamt1(totamt);
        bean1.setReamt1(remamt);
        return bean1;
    }

    public purchase_bean FetchspareMaterial12(String autoinvoice) {
        purchase_bean bean1 = new purchase_bean();
        int sparesize = 0;
        ArrayList<String> inv = new ArrayList<String>();
        ArrayList<String> d1 = new ArrayList<String>();
        ArrayList<String> totamt = new ArrayList<String>();
        ArrayList<String> remamt = new ArrayList<String>();
        ArrayList<String> recno = new ArrayList<String>();
        try {
            boolean sno = true;
            DBConnection connection = new DBConnection();
            Connection con = connection.getConnection();
            PreparedStatement pst = con.prepareStatement("select * from invoice  where vehicle_no='" + autoinvoice + "' and remaining_amount > 0 ");
            System.out.println("SQL:" + pst);
            ResultSet rs = pst.executeQuery();
            double totalmn = 0.0;
            double qtynew = 0.0;
            while (rs.next()) {
                inv.add(rs.getString("invoice_no"));
                d1.add(rs.getString("date"));
                totamt.add(rs.getString("total"));
                remamt.add(rs.getString("remaining_amount"));
                recno.add(rs.getString("access_id"));
                ++sparesize;
            }
            try {
                con.close();
            }
            catch (Exception exception) {}
        }
        catch (Exception exception) {
            // empty catch block
        }
        bean1.setSparesize(sparesize);
        bean1.setInv1(inv);
        bean1.setD11(d1);
        bean1.setTotamt1(totamt);
        bean1.setReamt1(remamt);
        bean1.setRecno(recno);
        return bean1;
    }

    public List<purchase_bean> purchaseorderreport() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select * from purchase_order_details where qtyremaining > 0");
        ResultSet rs112 = preparedStatement1.executeQuery();
        String jobcarno = "";
        Double totos = 0.0;
        while (rs112.next()) {
            purchase_bean bean = new purchase_bean();
            bean.setInvoice_no(rs112.getString("pono"));
            bean.setCust_name(rs112.getString("custid"));
            bean.setAddress(rs112.getString("descrip"));
            bean.setQty1(rs112.getString("qty"));
            bean.setRecidno(rs112.getString("qtyremaining"));
            PreparedStatement preparedStatement12 = con.prepareStatement("select * from customer_master_details where customer_no=?    ");
            preparedStatement12.setString(1, rs112.getString(1));
            ResultSet resultSet1 = preparedStatement12.executeQuery();
            System.out.println(preparedStatement12);
            if (resultSet1.next()) {
                bean.setCustomername(resultSet1.getString("customer_name"));
            }
            report.add(bean);
        }
        return report;
    }

    public List<purchase_bean> DcOsReport() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select * from purchase_order_details where dcqty > 0");
        ResultSet rs112 = preparedStatement1.executeQuery();
        String jobcarno = "";
        Double totos = 0.0;
        while (rs112.next()) {
            purchase_bean bean = new purchase_bean();
            bean.setInvoice_no(rs112.getString("invoice_no"));
            bean.setCust_name(rs112.getString("custid"));
            bean.setAddress(rs112.getString("descrip"));
            bean.setQty1(rs112.getString("qty"));
            bean.setRecidno(rs112.getString("dcqty"));
            PreparedStatement preparedStatement12 = con.prepareStatement("select * from customer_master_details where customer_no=?    ");
            preparedStatement12.setString(1, rs112.getString(1));
            ResultSet resultSet1 = preparedStatement12.executeQuery();
            System.out.println(preparedStatement12);
            if (resultSet1.next()) {
                bean.setCustomername(resultSet1.getString("customer_name"));
            }
            report.add(bean);
        }
        return report;
    }

    public List<purchase_bean> DcOwSrcOsReport() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select * from outsrc_dc_details where remainingqty > 0");
        ResultSet rs112 = preparedStatement1.executeQuery();
        String jobcarno = "";
        Double totos = 0.0;
        while (rs112.next()) {
            purchase_bean bean = new purchase_bean();
            bean.setInvoice_no(rs112.getString("Dc_id"));
            bean.setAddress(rs112.getString("description"));
            bean.setQty1(rs112.getString("qty"));
            bean.setRecidno(rs112.getString("remainingqty"));
            PreparedStatement preparedStatement12 = con.prepareStatement("select * from outsrcdc where Dc_id=?    ");
            preparedStatement12.setString(1, rs112.getString("Dc_id"));
            ResultSet resultSet1 = preparedStatement12.executeQuery();
            System.out.println(preparedStatement12);
            if (resultSet1.next()) {
                bean.setCustomername(resultSet1.getString("cust_name"));
            }
            report.add(bean);
        }
        return report;
    }

    public List<purchase_bean> AgeingReport() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        PreparedStatement preparedStatement1 = con.prepareStatement("select * from invoice where remaining_amount > 0");
        ResultSet rs112 = preparedStatement1.executeQuery();
        boolean flag = false;
        String jobcarno = "";
        Double totos = 0.0;
        while (rs112.next()) {
            int ss = rs112.getInt("termcond");
            String months = "0";
            String days = "0";
            int diffInDays = 0;
            try {
                String startDateString;
                String startDateString1 = startDateString = rs112.getString("date");
                String dt = startDateString;
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                Calendar c = Calendar.getInstance();
                c.setTime(sdf.parse(dt));
                startDateString = dt = sdf.format(c.getTime());
                String newDateString = "";
                String newDateString1 = "";
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd");
                Date startDate = null;
                Date startDate1 = null;
                try {
                    startDate = df.parse(startDateString);
                    newDateString = df.format(startDate);
                    startDate1 = df.parse(startDateString1);
                    newDateString1 = df.format(startDate1);
                    System.out.println(newDateString1);
                }
                catch (ParseException e) {
                    e.printStackTrace();
                }
                Date datee = new Date();
                String datese = df.format(datee);
                datee = df.parse(datese);
                Calendar startCalendar = Calendar.getInstance();
                startCalendar.setTime(startDate);
                Calendar startCalendar1 = Calendar.getInstance();
                startCalendar1.setTime(startDate1);
                Calendar endCalendar = Calendar.getInstance();
                endCalendar.setTime(datee);
                int diffYear = endCalendar.get(1) - startCalendar1.get(1);
                int diffMonth = diffYear * 12 + endCalendar.get(2) - startCalendar1.get(2);
                int diffDay = endCalendar.get(5) - startCalendar.get(5);
                days = String.valueOf(diffDay);
                months = String.valueOf(diffMonth);
                diffInDays = (int)((datee.getTime() - startDate.getTime()) / 86400000L);
            }
            catch (Exception startDateString) {
                // empty catch block
            }
            flag = ss >= diffInDays;
            if (flag) continue;
            purchase_bean bean = new purchase_bean();
            if (diffInDays == 0) {
                bean.setAddress("Today");
            } else {
                bean.setAddress(String.valueOf(diffInDays));
            }
            bean.setInvoice_no(rs112.getString("invoice_no"));
            bean.setCust_name(rs112.getString("vehicle_no"));
            try {
                bean.setDate(CoreData.getDateFormatAsUser(rs112.getString("date")));
            }
            catch (Exception startDateString1) {
                // empty catch block
            }
            bean.setTot(rs112.getString("remaining_amount"));
            PreparedStatement preparedStatement12 = con.prepareStatement("select * from customer_master_details where customer_no=?    ");
            preparedStatement12.setString(1, rs112.getString("vehicle_no"));
            ResultSet resultSet1 = preparedStatement12.executeQuery();
            System.out.println(preparedStatement12);
            if (resultSet1.next()) {
                bean.setCustomername(resultSet1.getString("customer_name"));
            }
            report.add(bean);
        }
        return report;
    }

    public List<purchase_bean> enquiryReportDetails(String datefrom, String dateto) {
        ArrayList<purchase_bean> list = new ArrayList<purchase_bean>();
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        try {
            datefrom = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00");
            dateto = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00");
            String[] d1 = datefrom.split(" ");
            String[] d2 = dateto.split(" ");
            PreparedStatement preparedStatement1 = con.prepareStatement("select * from inquiry where date between ? and ?");
            purchase_bean bean = new purchase_bean();
            preparedStatement1.setString(1, d1[0]);
            preparedStatement1.setString(2, d2[0]);
            System.out.println("preparedStatement1 " + preparedStatement1);
            ResultSet rs11 = preparedStatement1.executeQuery();
            while (rs11.next()) {
                purchase_bean b = new purchase_bean();
                b.setEnquiryid(rs11.getString("inquiry_id"));
                b.setCust_name(rs11.getString("name"));
                b.setSource(rs11.getString("source"));
                b.setDestination(rs11.getString("destination"));
                b.setType(rs11.getString("type"));
                b.setBuyrate("");
                b.setBrocker(rs11.getString("contact_person"));
                try {
                    if (rs11.getString("status").equals("1")) {
                        b.setStatus("WON");
                    } else {
                        b.setStatus("LOOSE");
                    }
                }
                catch (Exception e) {
                    b.setStatus("LOOSE");
                }
                b.setRemark(rs11.getString("remark"));
                list.add(b);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<purchase_bean> LRReportDetails(String datefrom, String dateto, String customer, String transp) {
        ArrayList<purchase_bean> list = new ArrayList<purchase_bean>();
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        try {
            String cond1 = "";
            String cond2 = "";
            if (customer != null && !customer.equals("")) {
                String[] c = customer.split("-");
                cond1 = " and customer_no='" + c[1] + "' ";
            } else {
                cond1 = " ";
            }
            if (transp != null && !transp.equals("")) {
                String[] t = transp.split("-");
                cond2 = " and transporter_code='" + t[1] + "' ";
            } else {
                cond2 = "";
            }
            datefrom = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00");
            dateto = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00");
            String[] d1 = datefrom.split(" ");
            String[] d2 = dateto.split(" ");
            PreparedStatement preparedStatement1 = con.prepareStatement("select * from lr where date between ? and ? " + cond1 + " " + cond2 + " ");
            preparedStatement1.setString(1, d1[0]);
            preparedStatement1.setString(2, d2[0]);
            System.out.println("preparedStatement1 " + preparedStatement1);
            ResultSet rs11 = preparedStatement1.executeQuery();
            while (rs11.next()) {
                purchase_bean b = new purchase_bean();
                b.setLrno(rs11.getString("LR_no"));
                b.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
                b.setCust_name(rs11.getString("Customer_name"));
                b.setBookingby(rs11.getString("booking"));
                b.setSource(rs11.getString("source"));
                b.setDestination(rs11.getString("destination"));
                b.setType(rs11.getString("vehicle_Type"));
                b.setBuyrate(rs11.getString("total_amount"));
                b.setSellrate(rs11.getString("invoice_value"));
                b.setTransporter(rs11.getString("transporter_name"));
                b.setTransporterref(rs11.getString("invoice_No"));
                list.add(b);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<purchase_bean> monthlybookingdetails(String datefrom, String dateto) {
        ArrayList<purchase_bean> list = new ArrayList<purchase_bean>();
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        try {
            datefrom = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00");
            dateto = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00");
            String[] d1 = datefrom.split(" ");
            String[] d2 = dateto.split(" ");
            PreparedStatement preparedStatement1 = con.prepareStatement("select * from lr where date between ? and ? GROUP BY vehicle_Type");
            preparedStatement1.setString(1, d1[0]);
            preparedStatement1.setString(2, d2[0]);
            ResultSet rs = preparedStatement1.executeQuery();
            double d = 0.0;
            while (rs.next()) {
                purchase_bean b = new purchase_bean();
                PreparedStatement ps = con.prepareStatement("select SUM(invoice_value) as selling,SUM(total_amount) as purchase,COUNT(vehicle_Type) as vcount from lr where date between ? and ? and vehicle_Type='" + rs.getString("vehicle_Type") + "'");
                ps.setString(1, d1[0]);
                ps.setString(2, d2[0]);
                ResultSet rs2 = ps.executeQuery();
                if (!rs2.next()) continue;
                b.setTotallr(rs2.getString("vcount"));
                b.setVehicletype(rs.getString("vehicle_Type"));
                b.setVehiclebrkup("");
                b.setBuyrate(rs2.getString("purchase"));
                b.setSellrate(rs2.getString("selling"));
                double dsell = 0.0;
                double dpur = 0.0;
                double dprofit = 0.0;
                try {
                    dsell = Double.parseDouble(rs2.getString("selling"));
                }
                catch (Exception e) {
                    dsell = 0.0;
                }
                try {
                    dpur = Double.parseDouble(rs2.getString("purchase"));
                }
                catch (Exception e) {
                    dpur = 0.0;
                }
                dprofit = dsell - dpur;
                b.setProfit("" + dprofit);
                try {
                    d += Double.parseDouble(rs2.getString("selling"));
                }
                catch (Exception e) {
                    d += 0.0;
                }
                list.add(b);
            }
            purchase_bean b2 = new purchase_bean();
            b2.setTot("" + d);
            list.add(b2);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}

