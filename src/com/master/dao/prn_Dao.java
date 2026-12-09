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
        try {
            PreparedStatement preparedStatement3 = conn.prepareStatement("select dist_name,mobile_no,date,DC_no,total from stock_form where date between ? and ?");
            purchase_bean bean = new purchase_bean();
            preparedStatement3.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement3.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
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
                } catch (Exception ignored) {}
                bean.setTotalamount1("" + totalamount);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs11, preparedStatement3);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> prodd1(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv ,date, invtype from invoice where  date between ? and ?");
            preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            ResultSet rs11 = preparedStatement1.executeQuery();
            Double tparts = 0.0;
            Double tlabour = 0.0;
            Double tlabourwct = 0.0;
            Double tot = 0.0;
            while (rs11.next()) {
                purchase_bean bean1 = new purchase_bean();
                if ("sgst".equals(rs11.getString("invtype"))) {
                    PreparedStatement preparedStatement2 = con.prepareStatement("select SUM(cgstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  group by  invoice_no");
                    preparedStatement2.setString(1, rs11.getString("inv"));
                    ResultSet rs22 = preparedStatement2.executeQuery();
                    if (rs22.next()) {
                        try {
                            bean1.setTotalamtparts("" + Math.round(Double.parseDouble(rs22.getString("nmt"))));
                        } catch (Exception ignored) {}
                        try {
                            tparts = tparts + Double.parseDouble(rs22.getString("nmt"));
                        } catch (Exception ignored) {}
                    }
                    DBConnection.closeQuietly(rs22, preparedStatement2);

                    PreparedStatement preparedStatement5 = con.prepareStatement("select SUM(sgstamount) as nmt ,net_amt FROM invoice_tax_details WHERE invoice_no=? group by  invoice_no");
                    preparedStatement5.setString(1, rs11.getString("inv"));
                    ResultSet rs55 = preparedStatement5.executeQuery();
                    if (rs55.next()) {
                        try {
                            bean1.setTotalamtlabour("" + Math.round(Double.parseDouble(rs55.getString("nmt"))));
                        } catch (Exception ignored) {}
                        try {
                            tlabour = tlabour + Double.parseDouble(rs55.getString("nmt"));
                        } catch (Exception ignored) {}
                    }
                    DBConnection.closeQuietly(rs55, preparedStatement5);
                }
                if ("igst".equals(rs11.getString("invtype"))) {
                    PreparedStatement preparedStatement3 = con.prepareStatement("select SUM(igstamount) as nmt FROM invoice_tax_details WHERE invoice_no=?  group by  invoice_no");
                    preparedStatement3.setString(1, rs11.getString("inv"));
                    ResultSet rs33 = preparedStatement3.executeQuery();
                    if (rs33.next()) {
                        try {
                            bean1.setTotalamtlabourwct("" + Math.round(Double.parseDouble(rs33.getString("nmt"))));
                        } catch (Exception ignored) {}
                        try {
                            tlabourwct = tlabourwct + Double.parseDouble(rs33.getString("nmt"));
                        } catch (Exception ignored) {}
                    }
                    DBConnection.closeQuietly(rs33, preparedStatement3);
                }
                PreparedStatement preparedStatement4 = con.prepareStatement("select SUM(net_amt) as nmt FROM invoice_tax_details WHERE invoice_no=? group by  invoice_no");
                preparedStatement4.setString(1, rs11.getString("inv"));
                ResultSet rs44 = preparedStatement4.executeQuery();
                if (rs44.next()) {
                    try {
                        bean1.setTotalnetamt("" + Math.round(Double.parseDouble(rs44.getString("nmt"))));
                    } catch (Exception ignored) {}
                    try {
                        tot = tot + Double.parseDouble(rs44.getString("nmt"));
                    } catch (Exception ignored) {}
                }
                DBConnection.closeQuietly(rs44, preparedStatement4);

                bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
                bean1.setInvoice_no(rs11.getString("inv"));
                bean1.setTparts("" + Math.round(tparts));
                bean1.setTlabour("" + Math.round(tlabour));
                bean1.setTlabourwct("" + Math.round(tlabourwct));
                bean1.setTot("" + Math.round(tot));
                report.add(bean1);
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> prodd2(String from_date, String to_date1, String mode) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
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
                } catch (Exception ignored) {}
                PreparedStatement preparedStatement3 = con.prepareStatement("select cust_name from customer_master where cust_id=?");
                preparedStatement3.setString(1, rs11.getString("vehicle_no"));
                ResultSet rs33 = preparedStatement3.executeQuery();
                if (rs33.next()) {
                    bean.setCust_name(rs33.getString("cust_name"));
                }
                DBConnection.closeQuietly(rs33, preparedStatement3);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> tax(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select invoice_no,date from invoice where date between ? and ?");
            preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            ResultSet rs11 = preparedStatement1.executeQuery();
            BigDecimal totalamount = BigDecimal.ZERO;
            while (rs11.next()) {
                purchase_bean bean = new purchase_bean();
                bean.setInvoice_no(rs11.getString(1));
                bean.setDate(CoreData.getDateFormatAsUser(rs11.getString(2)));
                PreparedStatement preparedStatement1x = con.prepareStatement("select tax_amt from invoice_tax_collection where tax_type='VAT 5.5%:' and invoice_no=?");
                preparedStatement1x.setString(1, rs11.getString(1));
                ResultSet rs11x = preparedStatement1x.executeQuery();
                if (rs11x.next()) bean.setVat1(rs11x.getString(1));
                DBConnection.closeQuietly(rs11x, preparedStatement1x);

                PreparedStatement preparedStatement1x1 = con.prepareStatement("select tax_amt from invoice_tax_collection where tax_type='VAT 12.5%:' and invoice_no=?");
                preparedStatement1x1.setString(1, rs11.getString(1));
                ResultSet rs11x1 = preparedStatement1x1.executeQuery();
                if (rs11x1.next()) bean.setVat2(rs11x1.getString(1));
                DBConnection.closeQuietly(rs11x1, preparedStatement1x1);

                PreparedStatement preparedStatement1x2 = con.prepareStatement("select tax_amt from invoice_tax_collection where tax_type='SERVICE TAX 14%:' and invoice_no=?");
                preparedStatement1x2.setString(1, rs11.getString(1));
                ResultSet rs11x2 = preparedStatement1x2.executeQuery();
                if (rs11x2.next()) bean.setVat3(rs11x2.getString(1));
                DBConnection.closeQuietly(rs11x2, preparedStatement1x2);

                PreparedStatement preparedStatement1x3 = con.prepareStatement("select tax_amt from invoice_tax_collection where tax_type='SERVICE TAX 14% on 25% of D/P:' and invoice_no=?");
                preparedStatement1x3.setString(1, rs11.getString(1));
                ResultSet rs11x3 = preparedStatement1x3.executeQuery();
                if (rs11x3.next()) bean.setVat4(rs11x3.getString(1));
                DBConnection.closeQuietly(rs11x3, preparedStatement1x3);

                PreparedStatement preparedStatement1x4 = con.prepareStatement("select tax_amt from invoice_tax_collection where tax_type='VAT @ 12.5% on 75% of D/P:' and invoice_no=?");
                preparedStatement1x4.setString(1, rs11.getString(1));
                ResultSet rs11x4 = preparedStatement1x4.executeQuery();
                if (rs11x4.next()) bean.setVat5(rs11x4.getString(1));
                DBConnection.closeQuietly(rs11x4, preparedStatement1x4);

                PreparedStatement preparedStatement1x5 = con.prepareStatement("select tax_amt from invoice_tax_collection where tax_type='SWATCH BHARAT CESS 0.5%:' and invoice_no=?");
                preparedStatement1x5.setString(1, rs11.getString(1));
                ResultSet rs11x5 = preparedStatement1x5.executeQuery();
                if (rs11x5.next()) bean.setVat6(rs11x5.getString(1));
                DBConnection.closeQuietly(rs11x5, preparedStatement1x5);

                try {
                    totalamount = totalamount.add(rs11.getBigDecimal(2));
                } catch (Exception ignored) {}
                bean.setTotalamount1("" + totalamount);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> tax_detail_report(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select date,job_card_no,invoice_no,vehicle_no from invoice where date between ? and ?");
            purchase_bean bean = new purchase_bean();
            preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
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
                    } catch (Exception ignored) {}
                    bean.setTotalamount1("" + totalamount);
                }
                DBConnection.closeQuietly(rs22, preparedStatement2);

                PreparedStatement preparedStatement3 = con.prepareStatement("select cust_name from customer_master where vehicle_no=?");
                preparedStatement3.setString(1, rs11.getString("vehicle_no"));
                ResultSet rs33 = preparedStatement3.executeQuery();
                if (rs33.next()) {
                    bean.setCust_name(rs33.getString(1));
                }
                DBConnection.closeQuietly(rs33, preparedStatement3);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> estimate_search(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select cust_name,cust_address,mobile_no,vechical_no,date,est_id from estimate where date between ? and ?");
            purchase_bean bean = new purchase_bean();
            preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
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
                ResultSet rs22 = preparedStatement2.executeQuery();
                if (rs22.next()) {
                    bean.setTotal(rs22.getString(1));
                    try {
                        totalamount = totalamount.add(rs22.getBigDecimal(1));
                    } catch (Exception ignored) {}
                    bean.setTotalamount1("" + totalamount);
                }
                DBConnection.closeQuietly(rs22, preparedStatement2);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> invoice_report(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            String fDb = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00");
            String tDb = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00");
            purchase_bean bean = new purchase_bean();

            PreparedStatement preparedStatement3 = con.prepareStatement("select paybycash from invoice where date between ? and ? and pay_mode='CASH'");
            preparedStatement3.setString(1, fDb);
            preparedStatement3.setString(2, tDb);
            ResultSet rs11 = preparedStatement3.executeQuery();
            while (rs11.next()) {
                this.pay_cash += rs11.getInt(1);
            }
            DBConnection.closeQuietly(rs11, preparedStatement3);

            PreparedStatement preparedStatement4 = con.prepareStatement("select paybycheque from invoice where date between ? and ? and pay_mode='CHEQUE'");
            preparedStatement4.setString(1, fDb);
            preparedStatement4.setString(2, tDb);
            ResultSet rs22 = preparedStatement4.executeQuery();
            while (rs22.next()) {
                this.pay_cheque += rs22.getInt(1);
            }
            DBConnection.closeQuietly(rs22, preparedStatement4);

            PreparedStatement preparedStatement5 = con.prepareStatement("select paybycredit from invoice where date between ? and ? and pay_mode='CREDIT'");
            preparedStatement5.setString(1, fDb);
            preparedStatement5.setString(2, tDb);
            ResultSet rs33 = preparedStatement5.executeQuery();
            while (rs33.next()) {
                this.pay_credit += rs33.getInt(1);
            }
            DBConnection.closeQuietly(rs33, preparedStatement5);

            bean.setPaybycredit("" + this.pay_credit);
            bean.setPaybycheque("" + this.pay_cheque);
            bean.setPaybycash("" + this.pay_cash);
            report.add(bean);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public purchase_bean prodd122(String datefrom, String dateto) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        purchase_bean bean = new purchase_bean();
        try {
            String fDb = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00");
            String tDb = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00");

            PreparedStatement preparedStatement1 = con.prepareStatement("select sum(paybycash) as tot from invoice where date between ? and ?");
            preparedStatement1.setString(1, fDb);
            preparedStatement1.setString(2, tDb);
            ResultSet rs11 = preparedStatement1.executeQuery();
            if (rs11.next() && rs11.getString("tot") != null) {
                bean.setPaybycashtotal("" + Math.round(Double.parseDouble(rs11.getString("tot"))));
            } else {
                bean.setPaybycashtotal("0.0");
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);

            PreparedStatement preparedStatement12 = con.prepareStatement("select sum(paybycheque) as tot from invoice where date between ? and ?");
            preparedStatement12.setString(1, fDb);
            preparedStatement12.setString(2, tDb);
            ResultSet rs112 = preparedStatement12.executeQuery();
            if (rs112.next() && rs112.getString("tot") != null) {
                bean.setPaybychequetotal("" + Math.round(Double.parseDouble(rs112.getString("tot"))));
            } else {
                bean.setPaybychequetotal("0.0");
            }
            DBConnection.closeQuietly(rs112, preparedStatement12);

            PreparedStatement preparedStatement123 = con.prepareStatement("select sum(paybycredit) as tot from invoice where date between ? and ?");
            preparedStatement123.setString(1, fDb);
            preparedStatement123.setString(2, tDb);
            ResultSet rs1123 = preparedStatement123.executeQuery();
            if (rs1123.next() && rs1123.getString("tot") != null) {
                bean.setPaybycardtotal("" + Math.round(Double.parseDouble(rs1123.getString("tot"))));
            } else {
                bean.setPaybycardtotal("0.0");
            }
            DBConnection.closeQuietly(rs1123, preparedStatement123);
        } finally {
            DBConnection.closeConnection();
        }
        return bean;
    }

    public purchase_bean tax22(String datefrom, String dateto) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        purchase_bean bean = new purchase_bean();
        try {
            String fDb = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00");
            String tDb = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00");

            PreparedStatement preparedStatement1 = con.prepareStatement("select date,vat_percent,SUM(tax_amt_percent) as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and vat_percent='5' and date BETWEEN ? and ? GROUP BY vat_percent");
            preparedStatement1.setString(1, fDb);
            preparedStatement1.setString(2, tDb);
            ResultSet rs11 = preparedStatement1.executeQuery();
            if (rs11.next()) {
                bean.setVat1(rs11.getString("tot1"));
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);

            PreparedStatement preparedStatement2 = con.prepareStatement("select date,vat_percent,SUM(tax_amt_percent) as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and vat_percent='12' and date BETWEEN ? and ? GROUP BY vat_percent");
            preparedStatement2.setString(1, fDb);
            preparedStatement2.setString(2, tDb);
            ResultSet rs22 = preparedStatement2.executeQuery();
            if (rs22.next()) {
                bean.setVat2(rs22.getString("tot1"));
            }
            DBConnection.closeQuietly(rs22, preparedStatement2);

            PreparedStatement preparedStatement3 = con.prepareStatement("select date,vat_percent,SUM(tax_amt_percent) as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and vat_percent='18' and date BETWEEN ? and ? GROUP BY vat_percent");
            preparedStatement3.setString(1, fDb);
            preparedStatement3.setString(2, tDb);
            ResultSet rs33 = preparedStatement3.executeQuery();
            if (rs33.next()) {
                bean.setVat3(rs33.getString("tot1"));
            }
            DBConnection.closeQuietly(rs33, preparedStatement3);

            PreparedStatement preparedStatement33 = con.prepareStatement("select date,vat_percent,SUM(tax_amt_percent) as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and vat_percent='28' and date BETWEEN ? and ? GROUP BY vat_percent");
            preparedStatement33.setString(1, fDb);
            preparedStatement33.setString(2, tDb);
            ResultSet rs44 = preparedStatement33.executeQuery();
            if (rs44.next()) {
                bean.setVat4(rs44.getString("tot1"));
            }
            DBConnection.closeQuietly(rs44, preparedStatement33);

            // Fixed: removed GROUP BY vat_percent so grand total sums all tax slabs
            PreparedStatement preparedStatement7 = con.prepareStatement("select SUM(tax_amt_percent) as tot1 from invoice,invoice_tax_details where invoice.invoice_no = invoice_tax_details.invoice_no and date between ? and ?");
            preparedStatement7.setString(1, fDb);
            preparedStatement7.setString(2, tDb);
            ResultSet rs77 = preparedStatement7.executeQuery();
            if (rs77.next()) {
                bean.setTotvat(rs77.getString("tot1"));
            }
            DBConnection.closeQuietly(rs77, preparedStatement7);
        } finally {
            DBConnection.closeConnection();
        }
        return bean;
    }

    public List<purchase_bean> out22() throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv from invoice");
            ResultSet rs11 = preparedStatement1.executeQuery();
            String jobcarno = "";
            Double totos = 0.0;
            while (rs11.next()) {
                purchase_bean bean1 = new purchase_bean();
                PreparedStatement preparedStatement2 = con.prepareStatement("select total, vehicle_no,insurance_comp,job_card_no,paid_amount FROM invoice WHERE invoice_no=?");
                preparedStatement2.setString(1, rs11.getString("inv"));
                ResultSet rs22 = preparedStatement2.executeQuery();
                Double bal = 0.0;
                Double tot = 0.0;
                Double paid = 0.0;
                if (rs22.next()) {
                    try {
                        if (rs22.getString("total") != null && !rs22.getString("total").trim().isEmpty()) {
                            tot = Double.parseDouble(rs22.getString("total").trim());
                        }
                    } catch (Exception ignored) {}
                    try {
                        if (rs22.getString("paid_amount") != null && !rs22.getString("paid_amount").trim().isEmpty()) {
                            paid = Double.parseDouble(rs22.getString("paid_amount").trim());
                        }
                    } catch (Exception ignored) {}
                    bal = tot - paid;
                    bean1.setTotalamtparts("" + bal);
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
                        DBConnection.closeQuietly(rs1122, preparedStatement212);
                    }
                    DBConnection.closeQuietly(rs112, preparedStatement21);
                }
                DBConnection.closeQuietly(rs22, preparedStatement2);
                bean1.setInvoice_no(rs11.getString("inv"));
                if (bal > 0.0) {
                    totos = totos + bal;
                    bean1.setTotalamtlabour("" + totos);
                    report.add(bean1);
                }
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> alert22() throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            String date = "";
            String jobcarno = "";
            Date olderDate = new Date();
            PreparedStatement preparedStatement3x = con.prepareStatement("select DISTINCT vehicle_no from invoice");
            ResultSet rs3311x = preparedStatement3x.executeQuery();
            while (rs3311x.next()) {
                PreparedStatement preparedStatement3 = con.prepareStatement("select invoice_no,date,owsms from invoice where vehicle_no=? ORDER BY date desc");
                preparedStatement3.setString(1, rs3311x.getString("vehicle_no"));
                ResultSet rs3311 = preparedStatement3.executeQuery();
                if (!rs3311.next()) {
                    DBConnection.closeQuietly(rs3311, preparedStatement3);
                    continue;
                }
                purchase_bean bean1 = new purchase_bean();
                date = CoreData.getDateFormatAsUser(rs3311.getString("date"));
                bean1.setDate(date);
                SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");
                bean1.setBank(rs3311.getString("owsms"));
                try {
                    olderDate = formatter.parse(date);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                Date newerDate = new Date();
                Calendar c1 = Calendar.getInstance();
                c1.setTime(newerDate);
                Calendar c2 = Calendar.getInstance();
                c2.setTime(olderDate);
                int diff = (c1.get(1) - c2.get(1)) * 12 + c1.get(2) - c2.get(2);
                if (diff < 4) {
                    DBConnection.closeQuietly(rs3311, preparedStatement3);
                    continue;
                }
                String invNo = rs3311.getString("invoice_no");
                DBConnection.closeQuietly(rs3311, preparedStatement3);

                PreparedStatement preparedStatement2 = con.prepareStatement("select balance_amount, vehicle_no,insurance_comp,job_card_no FROM invoice WHERE invoice_no=?");
                preparedStatement2.setString(1, invNo);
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
                        DBConnection.closeQuietly(rs1122, preparedStatement212);
                    }
                    DBConnection.closeQuietly(rs112, preparedStatement21);
                }
                DBConnection.closeQuietly(rs22, preparedStatement2);
                bean1.setInvoice_no(invNo);
                report.add(bean1);
            }
            DBConnection.closeQuietly(rs3311x, preparedStatement3x);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> inv22() throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv from invoice");
            ResultSet rs11 = preparedStatement1.executeQuery();
            while (rs11.next()) {
                purchase_bean bean1 = new purchase_bean();
                PreparedStatement preparedStatement2 = con.prepareStatement("select total,date, vehicle_no,job_card_no,paid_amount,invoice_done_status FROM invoice WHERE invoice_no=?");
                preparedStatement2.setString(1, rs11.getString("inv"));
                ResultSet rs22 = preparedStatement2.executeQuery();
                Double tot = 0.0;
                Double paid = 0.0;
                if (rs22.next()) {
                    try {
                        if (rs22.getString("total") != null && !rs22.getString("total").trim().isEmpty()) {
                            tot = Double.parseDouble(rs22.getString("total").trim());
                        }
                    } catch (Exception ignored) {}
                    bean1.setTot("" + tot);
                    try {
                        if (rs22.getString("paid_amount") != null && !rs22.getString("paid_amount").trim().isEmpty()) {
                            paid = Double.parseDouble(rs22.getString("paid_amount").trim());
                        }
                    } catch (Exception ignored) {}
                    bean1.setPaid_amt("" + paid);
                    bean1.setDate(CoreData.getDateFormatAsUser(rs22.getString("date")));
                    bean1.setVechicle_no(rs22.getString("vehicle_no"));
                    bean1.setJob_card_no(rs22.getString("job_card_no"));
                    bean1.setInvstatus(rs22.getString("invoice_done_status"));
                }
                DBConnection.closeQuietly(rs22, preparedStatement2);
                bean1.setInvoice_no(rs11.getString("inv"));
                report.add(bean1);
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public purchase_bean Print22(String invoiceno, String jobcardno) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        purchase_bean bean = new purchase_bean();
        try {
            String pref = "HSL/TRI/REC";
            PreparedStatement preparedStatement11 = con.prepareStatement("select max(SUBSTRING(receiptno,-3)) as myval1 from receipt where LENGTH(receiptno)>5");
            String mystr1 = "";
            int myval1 = 0;
            String stringValue1 = "1";
            ResultSet resultSet11 = preparedStatement11.executeQuery();
            if (resultSet11.next()) {
                try {
                    mystr1 = resultSet11.getString("myval1");
                    myval1 = Integer.parseInt(mystr1);
                    ++myval1;
                } catch (Exception e) {
                    myval1 = 1;
                    mystr1 = "";
                }
            }
            DBConnection.closeQuietly(resultSet11, preparedStatement11);

            stringValue1 = mystr1.equals("") ? pref + "/000" + stringValue1
                    : (String.valueOf(myval1).length() == 1 ? pref + "/000" + myval1
                    : (String.valueOf(myval1).length() == 2 ? pref + "/00" + myval1
                    : (String.valueOf(myval1).length() == 3 ? pref + "/0" + myval1
                    : pref + "/" + myval1)));

            PreparedStatement preparedStatement1 = con.prepareStatement("insert into receipt (receiptno,invoiceno,date,jobcardno) values(?,?,?,?)");
            preparedStatement1.setString(1, stringValue1);
            preparedStatement1.setString(2, invoiceno);
            SimpleDateFormat ft = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");
            String date1 = ft.format(new Date());
            preparedStatement1.setString(3, date1);
            preparedStatement1.setString(4, jobcardno);
            preparedStatement1.executeUpdate();
            DBConnection.closeQuietly(null, preparedStatement1);

            PreparedStatement preparedStatement12 = con.prepareStatement("select * FROM invoice WHERE invoice_no=?");
            preparedStatement12.setString(1, invoiceno);
            ResultSet rs1 = preparedStatement12.executeQuery();
            while (rs1.next()) {
                String total = rs1.getString("paid_amount");
                if (total == null || total.trim().isEmpty()) {
                    total = "0";
                }
                String WholeNumber = total;
                boolean isDecimal = false;
                int decimalIndex = total.lastIndexOf(".");
                if (decimalIndex >= 0) {
                    WholeNumber = total.substring(0, decimalIndex);
                    isDecimal = true;
                }
                if (isDecimal) {
                    bean.setAmtinwords((" " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber))).toUpperCase());
                } else {
                    bean.setAmtinwords((" " + EnglishNumberToWords.convert(Integer.parseInt(total)) + "  only").toUpperCase());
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
                DBConnection.closeQuietly(rs12, preparedStatement123);
            }
            DBConnection.closeQuietly(rs1, preparedStatement12);

            PreparedStatement preparedStatement144 = con.prepareStatement("update invoice set invoice_done_status='1' where invoice_no=?");
            preparedStatement144.setString(1, invoiceno);
            preparedStatement144.executeUpdate();
            DBConnection.closeQuietly(null, preparedStatement144);
        } finally {
            DBConnection.closeConnection();
        }
        return bean;
    }

    public purchase_bean Print44(String invoiceno, String jobcardno) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        purchase_bean bean = new purchase_bean();
        try {
            PreparedStatement preparedStatement11 = con.prepareStatement("select * from receipt where invoiceno=?");
            preparedStatement11.setString(1, invoiceno);
            ResultSet resultSet11 = preparedStatement11.executeQuery();
            if (resultSet11.next()) {
                String mystr1 = resultSet11.getString("receiptno");
                bean.setRecidno(mystr1 != null ? mystr1 : "");
            }
            DBConnection.closeQuietly(resultSet11, preparedStatement11);

            SimpleDateFormat ft = new SimpleDateFormat("yyyy/MM/dd hh:mm:ss");
            String date1 = ft.format(new Date());
            PreparedStatement preparedStatement12 = con.prepareStatement("select * FROM invoice WHERE invoice_no=?");
            preparedStatement12.setString(1, invoiceno);
            ResultSet rs1 = preparedStatement12.executeQuery();
            while (rs1.next()) {
                String total = rs1.getString("paid_amount");
                if (total == null || total.trim().isEmpty()) {
                    total = "0";
                }
                String WholeNumber = total;
                boolean isDecimal = false;
                int decimalIndex = total.lastIndexOf(".");
                if (decimalIndex >= 0) {
                    WholeNumber = total.substring(0, decimalIndex);
                    isDecimal = true;
                }
                if (isDecimal) {
                    bean.setAmtinwords((" " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber))).toUpperCase());
                } else {
                    bean.setAmtinwords((" " + EnglishNumberToWords.convert(Integer.parseInt(total)) + "  only").toUpperCase());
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
                DBConnection.closeQuietly(rs12, preparedStatement123);
            }
            DBConnection.closeQuietly(rs1, preparedStatement12);
        } finally {
            DBConnection.closeConnection();
        }
        return bean;
    }

    public List<purchase_bean> out221() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv from invoice where Cast(remaining_amount as DECIMAL(10,2)) > 0");
            ResultSet rs112 = preparedStatement1.executeQuery();
            while (rs112.next()) {
                PreparedStatement preparedStatement2 = con.prepareStatement("select invoice_no,vehicle_no,job_card_no,total,paid_amount,smsstatus,remaining_amount FROM invoice WHERE invoice_no=?");
                preparedStatement2.setString(1, rs112.getString("inv"));
                ResultSet rs11 = preparedStatement2.executeQuery();
                while (rs11.next()) {
                    double total_amount1 = 0.0;
                    double paid_amount1 = 0.0;
                    double balance_amount1 = 0.0;

                    purchase_bean bean = new purchase_bean();
                    bean.setInvoice_no(rs11.getString(1));
                    bean.setJob_card_no(rs11.getString(3));

                    // Fixed: parse total, paid_amount, and remaining_amount into their respective columns
                    try {
                        if (rs11.getString("total") != null && !rs11.getString("total").trim().isEmpty()) {
                            total_amount1 = Double.parseDouble(rs11.getString("total").trim());
                        }
                    } catch (Exception ignored) {}
                    try {
                        if (rs11.getString("paid_amount") != null && !rs11.getString("paid_amount").trim().isEmpty()) {
                            paid_amount1 = Double.parseDouble(rs11.getString("paid_amount").trim());
                        }
                    } catch (Exception ignored) {}
                    try {
                        if (rs11.getString("remaining_amount") != null && !rs11.getString("remaining_amount").trim().isEmpty()) {
                            balance_amount1 = Double.parseDouble(rs11.getString("remaining_amount").trim());
                        }
                    } catch (Exception ignored) {}

                    bean.setTot("" + total_amount1);
                    bean.setPaid_amt("" + paid_amount1);
                    bean.setBalance_amount("" + Math.round(balance_amount1));
                    bean.setBank(rs11.getString("smsstatus"));

                    PreparedStatement preparedStatement4 = con.prepareStatement("select cust_name,cust_address,mobile_no from customer_master where cust_id=?");
                    preparedStatement4.setString(1, rs11.getString(2));
                    ResultSet rs22 = preparedStatement4.executeQuery();
                    if (rs22.next()) {
                        bean.setCust_name(rs22.getString(1));
                        bean.setCust_address(rs22.getString(2));
                        bean.setMobile_no(rs22.getString(3));
                    }
                    DBConnection.closeQuietly(rs22, preparedStatement4);

                    bean.setVechicle_no(rs11.getString(2));
                    report.add(bean);
                }
                DBConnection.closeQuietly(rs11, preparedStatement2);
            }
            DBConnection.closeQuietly(rs112, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public purchase_bean insertcustpayment(purchase_bean psb) throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        try {
            int len1 = 0;
            PreparedStatement preparedStatement1x = con.prepareStatement("SELECT COUNT(*) FROM customercreditdebit");
            ResultSet resultSet1x = preparedStatement1x.executeQuery();
            if (resultSet1x.next()) {
                len1 = resultSet1x.getInt(1);
            }
            DBConnection.closeQuietly(resultSet1x, preparedStatement1x);

            int size = len1 + 1;
            String stringValue = String.valueOf(size);
            String ap = "CP";
            stringValue = stringValue.length() == 1 ? "HSL/RCP/" + ap + "/000" + stringValue
                    : (stringValue.length() == 2 ? "HSL/RCP/" + ap + "/00" + stringValue
                    : (stringValue.length() == 3 ? "HSL/RCP/" + ap + "/0" + stringValue
                    : "HSL/RCP/" + ap + "/" + stringValue));
            psb.setBillno(stringValue);

            PreparedStatement pstcx9 = con.prepareStatement("insert into customerpayment(Invoiceno,customername,customeraddress,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,receiptno) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            pstcx9.setString(1, psb.getIccr_no() != null ? psb.getIccr_no() : "");
            pstcx9.setString(2, psb.getCust_name());
            pstcx9.setString(3, psb.getAddress() != null ? psb.getAddress() : "");
            pstcx9.setString(13, CoreData.getDateFormatAsDb(psb.getDate()));
            pstcx9.setString(14, psb.getBillno());

            if (psb.getPaymod().trim().equals("CASH")) {
                String paybycash = psb.getNet_amount();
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
                String paybycash = psb.getCheque_amt();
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
                String paybycash = psb.getNet_amountcard();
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
                String paybycash = psb.getPaid_amt22();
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
                String paybycash = psb.getPaid_amt();
                String ppmode = psb.getPaymod();
                if (psb.getR1().equalsIgnoreCase("partpaymentcash")) {
                    ppmode = psb.getR1() + "~CASH";
                    pstcx9.setString(10, paybycash);
                    pstcx9.setString(11, "0");
                    pstcx9.setString(12, "0");
                } else if (psb.getR1().equalsIgnoreCase("partpaymentcheque")) {
                    ppmode = psb.getR1() + "~CHEQUE";
                    pstcx9.setString(11, paybycash);
                    pstcx9.setString(10, "0");
                    pstcx9.setString(12, "0");
                } else if (psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                    ppmode = psb.getR1() + "~CARD";
                    pstcx9.setString(10, "0");
                    pstcx9.setString(11, "0");
                    pstcx9.setString(12, paybycash);
                } else {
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
                String paybycash = psb.getCashhh();
                String credit = psb.getCarddd();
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
            int j9 = pstcx9.executeUpdate();
            DBConnection.closeQuietly(null, pstcx9);

            PreparedStatement pstcx99 = con.prepareStatement("INSERT INTO customercreditdebit(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name) VALUES(?,?,?,?,?,?,?,?)");
            pstcx99.setString(1, psb.getCust_id());
            pstcx99.setString(2, CoreData.getDateFormatAsDb(psb.getDate()));
            pstcx99.setString(3, psb.getBillno());
            pstcx99.setString(4, "Customer Payment");
            // Fixed: Typecode 201 (was 202)
            pstcx99.setString(5, "201");
            pstcx99.setString(6, "Credit");
            pstcx99.setString(8, psb.getCust_name());
            if (psb.getPaymod().trim().equals("CASH")) {
                pstcx99.setString(7, psb.getNet_amount());
            } else if (psb.getPaymod().equalsIgnoreCase("CHEQUE")) {
                pstcx99.setString(7, psb.getCheque_amt());
            } else if (psb.getPaymod().equalsIgnoreCase("CREDIT")) {
                pstcx99.setString(7, psb.getNet_amountcard());
            } else if (psb.getPaymod().equalsIgnoreCase("PARTPAYMENT")) {
                if (psb.getR1().equalsIgnoreCase("partpaymentcash")
                        || psb.getR1().equalsIgnoreCase("partpaymentcheque")
                        || psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                    pstcx99.setString(7, psb.getPaid_amt());
                } else {
                    pstcx99.setString(7, "0");
                }
            } else {
                pstcx99.setString(7, "0");
            }
            int j7 = pstcx99.executeUpdate();
            DBConnection.closeQuietly(null, pstcx99);

            if (j7 > 0 || j9 > 0) {
                psb.setResponse("success");
            } else {
                psb.setResponse("fail");
            }
        } finally {
            DBConnection.closeConnection();
        }
        return psb;
    }

    public List<purchase_bean> purchasereport() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select * from purchase_order");
            ResultSet rs112 = preparedStatement1.executeQuery();
            while (rs112.next()) {
                purchase_bean bean = new purchase_bean();
                bean.setInvoice_no(rs112.getString("invoice_no"));
                bean.setCust_name(rs112.getString("vehicle_no"));
                bean.setPanno(rs112.getString("pono"));
                try {
                    bean.setDate(CoreData.getDateFormatAsUser(rs112.getString("date")));
                } catch (Exception ignored) {}
                bean.setTot(rs112.getString("total"));
                PreparedStatement preparedStatement12 = con.prepareStatement("select * from customer_master where cust_id=?");
                preparedStatement12.setString(1, rs112.getString("vehicle_no"));
                ResultSet resultSet1 = preparedStatement12.executeQuery();
                if (resultSet1.next()) {
                    bean.setCustomername(resultSet1.getString("cust_name"));
                }
                DBConnection.closeQuietly(resultSet1, preparedStatement12);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs112, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public purchase_bean viewpo(String pono) throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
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
        try {
            PreparedStatement pst1 = con.prepareStatement("select * from purchase_order where invoice_no=?");
            pst1.setString(1, pono);
            ResultSet rs11 = pst1.executeQuery();
            if (rs11.next()) {
                bean.setCust_name(rs11.getString("vehicle_no"));
                bean.setPono(rs11.getString("pono"));
                PreparedStatement pst1x = con.prepareStatement("select * from customer_master where cust_id=?");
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
                DBConnection.closeQuietly(rs11x, pst1x);

                bean.setMydate(CoreData.getDateFormatAsUser(rs11.getString("date")));
                bean.setPayeterm(rs11.getString("termcond"));
                bean.setTotal(rs11.getString("total"));

                PreparedStatement pst122 = con.prepareStatement("select * from purchase_order_details where invoice_no=?");
                pst122.setString(1, pono);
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
                DBConnection.closeQuietly(rs122, pst122);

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
            DBConnection.closeQuietly(rs11, pst1);
        } finally {
            DBConnection.closeConnection();
        }
        return bean;
    }

    public List<purchase_bean> StockReport() throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select * from ho_bulk_spare_stockv");
            ResultSet rs11 = preparedStatement1.executeQuery();
            while (rs11.next()) {
                purchase_bean bean = new purchase_bean();
                bean.setSpare(rs11.getString("spare_code"));
                bean.setQty1(rs11.getString("spare_qty"));
                bean.setUnit(rs11.getString("unit"));
                report.add(bean);
            }
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public purchase_bean insert(purchase_bean psb) throws SQLException {
        int j4 = 0;
        int j9 = 0;
        double ppamount = 0.0;
        double paybycash49 = 0.0;
        double paybycheque49 = 0.0;
        double paybycredit49 = 0.0;
        double rem49 = 0.0;
        double newlyPaid = 0.0;

        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        try {
            try {
                if (psb.getPpamount() != null && !psb.getPpamount().trim().isEmpty()) {
                    ppamount = Double.parseDouble(psb.getPpamount().trim());
                }
            } catch (Exception e) {
                ppamount = 0.0;
            }

            PreparedStatement pstcx49 = con.prepareStatement("select paybycash,paybycheque,paybycredit,remaining_amount from invoice where invoice_no=?");
            pstcx49.setString(1, psb.getIccr_no());
            ResultSet resultSet49 = pstcx49.executeQuery();
            if (resultSet49.next()) {
                try { paybycash49 = Double.parseDouble(resultSet49.getString("paybycash")); } catch (Exception ignored) {}
                try { paybycheque49 = Double.parseDouble(resultSet49.getString("paybycheque")); } catch (Exception ignored) {}
                try { paybycredit49 = Double.parseDouble(resultSet49.getString("paybycredit")); } catch (Exception ignored) {}
                try { rem49 = Double.parseDouble(resultSet49.getString("remaining_amount")); } catch (Exception ignored) {}
            }
            DBConnection.closeQuietly(resultSet49, pstcx49);

            // Fixed: also update remaining_amount cleanly
            PreparedStatement pstcx4 = con.prepareStatement("update invoice set paid_amount=?, paybycash=?, paybycheque=?, paybycredit=?, remaining_amount=? where invoice_no=?");
            if (psb.getPaymod().trim().equals("CASH")) {
                double paybycash1 = Double.parseDouble(psb.getNet_amount());
                newlyPaid = paybycash1;
                pstcx4.setString(1, "" + (ppamount + paybycash1));
                pstcx4.setString(2, "" + (paybycash49 + paybycash1));
                pstcx4.setString(3, "" + paybycheque49);
                pstcx4.setString(4, "" + paybycredit49);
            } else if (psb.getPaymod().equalsIgnoreCase("CHEQUE")) {
                double paybycash1 = Double.parseDouble(psb.getCheque_amt());
                newlyPaid = paybycash1;
                pstcx4.setString(1, "" + (ppamount + paybycash1));
                pstcx4.setString(2, "" + paybycash49);
                pstcx4.setString(3, "" + (paybycheque49 + paybycash1));
                pstcx4.setString(4, "" + paybycredit49);
            } else if (psb.getPaymod().equalsIgnoreCase("CREDIT")) {
                double paybycash1 = Double.parseDouble(psb.getNet_amountcard());
                newlyPaid = paybycash1;
                pstcx4.setString(1, "" + (ppamount + paybycash1));
                pstcx4.setString(2, "" + paybycash49);
                pstcx4.setString(3, "" + paybycheque49);
                pstcx4.setString(4, "" + (paybycredit49 + paybycash1));
            } else if (psb.getPaymod().equalsIgnoreCase("INSURANCE")) {
                double paybycash1 = Double.parseDouble(psb.getPaid_amt22());
                newlyPaid = paybycash1;
                pstcx4.setString(1, "" + (ppamount + paybycash1));
                pstcx4.setString(2, "" + paybycash49);
                pstcx4.setString(3, "" + paybycheque49);
                pstcx4.setString(4, "" + paybycredit49);
            } else if (psb.getPaymod().equalsIgnoreCase("PARTPAYMENT")) {
                double paybycash1 = Double.parseDouble(psb.getPaid_amt());
                newlyPaid = paybycash1;
                pstcx4.setString(1, "" + (ppamount + paybycash1));
                if (psb.getR1().equalsIgnoreCase("partpaymentcash")) {
                    pstcx4.setString(2, "" + (paybycash49 + paybycash1));
                    pstcx4.setString(3, "" + paybycheque49);
                    pstcx4.setString(4, "" + paybycredit49);
                } else if (psb.getR1().equalsIgnoreCase("partpaymentcheque")) {
                    pstcx4.setString(2, "" + paybycash49);
                    pstcx4.setString(3, "" + (paybycheque49 + paybycash1));
                    pstcx4.setString(4, "" + paybycredit49);
                } else if (psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                    pstcx4.setString(2, "" + paybycash49);
                    pstcx4.setString(3, "" + paybycheque49);
                    pstcx4.setString(4, "" + (paybycredit49 + paybycash1));
                } else {
                    pstcx4.setString(2, "0");
                    pstcx4.setString(3, "0");
                    pstcx4.setString(4, "0");
                }
            } else if (psb.getPaymod().equalsIgnoreCase("CARDANDCASH")) {
                double paybycash1 = Double.parseDouble(psb.getCashhh());
                double paybycash12 = Double.parseDouble(psb.getCarddd());
                newlyPaid = paybycash1 + paybycash12;
                pstcx4.setString(1, "" + (ppamount + newlyPaid));
                pstcx4.setString(2, "" + (paybycash49 + paybycash1));
                pstcx4.setString(3, "" + paybycheque49);
                pstcx4.setString(4, "" + (paybycredit49 + paybycash12));
            } else {
                pstcx4.setString(1, "" + ppamount);
                pstcx4.setString(2, "" + paybycash49);
                pstcx4.setString(3, "" + paybycheque49);
                pstcx4.setString(4, "" + paybycredit49);
            }
            double newRem = Math.max(0.0, Math.round((rem49 - newlyPaid) * 100.0) / 100.0);
            pstcx4.setString(5, String.valueOf(newRem));
            pstcx4.setString(6, psb.getIccr_no());
            j4 = pstcx4.executeUpdate();
            DBConnection.closeQuietly(null, pstcx4);

            int len1 = 0;
            PreparedStatement preparedStatement1x = con.prepareStatement("SELECT COUNT(*) FROM customercreditdebit");
            ResultSet resultSet1x = preparedStatement1x.executeQuery();
            if (resultSet1x.next()) {
                len1 = resultSet1x.getInt(1);
            }
            DBConnection.closeQuietly(resultSet1x, preparedStatement1x);

            // Fixed: use len1 + 1 (was len + 1, which was always 1)
            int size = len1 + 1;
            String stringValue = String.valueOf(size);
            String ap = "CP";
            stringValue = stringValue.length() == 1 ? "HSL/RCP/" + ap + "/000" + stringValue
                    : (stringValue.length() == 2 ? "HSL/RCP/" + ap + "/00" + stringValue
                    : (stringValue.length() == 3 ? "HSL/RCP/" + ap + "/0" + stringValue
                    : "HSL/RCP/" + ap + "/" + stringValue));
            psb.setBillno(stringValue);

            PreparedStatement pstcx9 = con.prepareStatement("insert into customerpayment(Invoiceno,customername,customeraddress,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,receiptno) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
            pstcx9.setString(1, psb.getIccr_no());
            pstcx9.setString(2, psb.getCust_name());
            pstcx9.setString(3, psb.getAddress());
            pstcx9.setString(13, CoreData.getDateFormatAsDb(psb.getDate()));
            pstcx9.setString(14, psb.getBillno());
            if (psb.getPaymod().trim().equals("CASH")) {
                String paybycash2 = psb.getNet_amount();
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
                String ppmode = psb.getPaymod();
                if (psb.getR1().equalsIgnoreCase("partpaymentcash")) {
                    ppmode = psb.getR1() + "~CASH";
                    pstcx9.setString(10, paybycash6);
                    pstcx9.setString(11, "0");
                    pstcx9.setString(12, "0");
                } else if (psb.getR1().equalsIgnoreCase("partpaymentcheque")) {
                    ppmode = psb.getR1() + "~CHEQUE";
                    pstcx9.setString(11, paybycash6);
                    pstcx9.setString(10, "0");
                    pstcx9.setString(12, "0");
                } else if (psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                    ppmode = psb.getR1() + "~CARD";
                    pstcx9.setString(10, "0");
                    pstcx9.setString(11, "0");
                    pstcx9.setString(12, paybycash6);
                } else {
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
            j9 = pstcx9.executeUpdate();
            DBConnection.closeQuietly(null, pstcx9);

            PreparedStatement pstcx = con.prepareStatement("select * from customer_master where cust_name=?");
            pstcx.setString(1, psb.getCust_name());
            ResultSet resultSet = pstcx.executeQuery();
            String ccode = "";
            if (resultSet.next()) {
                ccode = resultSet.getString("cust_id");
            }
            DBConnection.closeQuietly(resultSet, pstcx);

            PreparedStatement pstcx99 = con.prepareStatement("INSERT INTO customercreditdebit(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name) VALUES(?,?,?,?,?,?,?,?)");
            pstcx99.setString(1, ccode);
            pstcx99.setString(2, CoreData.getDateFormatAsDb(psb.getDate()));
            pstcx99.setString(3, psb.getBillno());
            pstcx99.setString(4, "Customer Payment");
            // Fixed: Typecode 201 (was 202)
            pstcx99.setString(5, "201");
            pstcx99.setString(6, "Credit");
            pstcx99.setString(8, psb.getCust_name());
            if (psb.getPaymod().trim().equals("CASH")) {
                pstcx99.setString(7, psb.getNet_amount());
            } else if (psb.getPaymod().equalsIgnoreCase("CHEQUE")) {
                pstcx99.setString(7, psb.getCheque_amt());
            } else if (psb.getPaymod().equalsIgnoreCase("CREDIT")) {
                pstcx99.setString(7, psb.getNet_amountcard());
            } else if (psb.getPaymod().equalsIgnoreCase("PARTPAYMENT")) {
                if (psb.getR1().equalsIgnoreCase("partpaymentcash")
                        || psb.getR1().equalsIgnoreCase("partpaymentcheque")
                        || psb.getR1().equalsIgnoreCase("partpaymentcard")) {
                    pstcx99.setString(7, psb.getPaid_amt());
                } else {
                    pstcx99.setString(7, "0");
                }
            } else {
                pstcx99.setString(7, String.valueOf(newlyPaid));
            }
            j9 = pstcx99.executeUpdate();
            DBConnection.closeQuietly(null, pstcx99);

            if (j4 > 0 || j9 > 0) {
                psb.setResponse("success");
            } else {
                psb.setResponse("fail");
            }
        } finally {
            DBConnection.closeConnection();
        }
        return psb;
    }

    public List<purchase_bean> collection_summary_tax(String from_date, String to_date1) throws SQLException, Exception {
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv ,date from invoice where date between ? and ?");
            preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            ResultSet rs11 = preparedStatement1.executeQuery();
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
                purchase_bean bean1 = new purchase_bean();
                String inv = rs11.getString("inv");
                tcgst25 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "cgstamount", "cgstrate", "2.5", bean1, "cgst25");
                tsgst25 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "sgstamount", "sgstrate", "2.5", bean1, "sgst25");
                tcgst6 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "cgstamount", "cgstrate", "6", bean1, "cgst6");
                tsgst6 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "sgstamount", "sgstrate", "6", bean1, "sgst6");
                tcgst9 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "cgstamount", "cgstrate", "9", bean1, "cgst9");
                tsgst9 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "sgstamount", "sgstrate", "9", bean1, "sgst9");
                tcgst14 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "cgstamount", "cgstrate", "14", bean1, "cgst14");
                tsgst14 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "sgstamount", "sgstrate", "14", bean1, "sgst14");
                tigst5 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "igstamount", "igstrate", "5", bean1, "igst5");
                tigst12 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "igstamount", "igstrate", "12", bean1, "igst12");
                tigst18 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "igstamount", "igstrate", "18", bean1, "igst18");
                tigst28 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "igstamount", "igstrate", "28", bean1, "igst28");

                bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
                bean1.setInvoice_no(inv);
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
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    private double sumTaxSlab(Connection con, String table, String keyCol, String keyVal, String amtCol, String rateCol, String rateVal, purchase_bean bean1, String target) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        double val = 0.0;
        try {
            ps = con.prepareStatement("select SUM(" + amtCol + ") as nmt FROM " + table + " WHERE " + keyCol + "=? and CAST(" + rateCol + " AS DECIMAL(6,2))=CAST(? AS DECIMAL(6,2)) group by " + keyCol);
            ps.setString(1, keyVal);
            ps.setString(2, rateVal);
            rs = ps.executeQuery();
            if (rs.next() && rs.getString("nmt") != null) {
                val = Double.parseDouble(rs.getString("nmt"));
                String rounded = "" + Math.round(val);
                if ("cgst25".equals(target)) bean1.setCgst25(rounded);
                else if ("sgst25".equals(target)) bean1.setSgst25(rounded);
                else if ("cgst6".equals(target)) bean1.setCgst6(rounded);
                else if ("sgst6".equals(target)) bean1.setSgst6(rounded);
                else if ("cgst9".equals(target)) bean1.setCgst9(rounded);
                else if ("sgst9".equals(target)) bean1.setSgst9(rounded);
                else if ("cgst14".equals(target)) bean1.setCgst14(rounded);
                else if ("sgst14".equals(target)) bean1.setSgst14(rounded);
                else if ("igst5".equals(target)) bean1.setIgst5(rounded);
                else if ("igst12".equals(target)) bean1.setIgst12(rounded);
                else if ("igst18".equals(target)) bean1.setIgst18(rounded);
                else if ("igst28".equals(target)) bean1.setIgst28(rounded);
            }
        } catch (Exception ignored) {
        } finally {
            DBConnection.closeQuietly(rs, ps);
        }
        return val;
    }

    public List<purchase_bean> collection_summary_tax(String from_date, String to_date1, String mode) throws Exception {
        return prodd2(from_date, to_date1, mode);
    }

    public List<purchase_bean> collection_summary_taxip(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT lr_no as inv ,lr_date as date,company_id from lrformv where lr_date between ? and ?");
            preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            ResultSet rs11 = preparedStatement1.executeQuery();
            Double tcgst25 = 0.0, tcgst6 = 0.0, tcgst9 = 0.0, tcgst14 = 0.0;
            Double tsgst25 = 0.0, tsgst6 = 0.0, tsgst9 = 0.0, tsgst14 = 0.0;
            Double tigst5 = 0.0, tigst12 = 0.0, tigst18 = 0.0, tigst28 = 0.0;
            while (rs11.next()) {
                purchase_bean bean1 = new purchase_bean();
                String inv = rs11.getString("inv");
                tcgst25 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "cgstamount", "cgstrate", "2.5", bean1, "cgst25");
                tsgst25 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "sgstamount", "sgstrate", "2.5", bean1, "sgst25");
                tcgst6 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "cgstamount", "cgstrate", "6", bean1, "cgst6");
                tsgst6 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "sgstamount", "sgstrate", "6", bean1, "sgst6");
                tcgst9 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "cgstamount", "cgstrate", "9", bean1, "cgst9");
                tsgst9 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "sgstamount", "sgstrate", "9", bean1, "sgst9");
                tcgst14 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "cgstamount", "cgstrate", "14", bean1, "cgst14");
                tsgst14 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "sgstamount", "sgstrate", "14", bean1, "sgst14");
                tigst5 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "igstamount", "igstrate", "5", bean1, "igst5");
                tigst12 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "igstamount", "igstrate", "12", bean1, "igst12");
                tigst18 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "igstamount", "igstrate", "18", bean1, "igst18");
                tigst28 += sumTaxSlab(con, "lrform_detailsv", "lr_no", inv, "igstamount", "igstrate", "28", bean1, "igst28");

                PreparedStatement preparedStatement = con.prepareStatement("select * from company_master where company_id=?");
                preparedStatement.setString(1, rs11.getString("company_id"));
                ResultSet resultSet = preparedStatement.executeQuery();
                if (resultSet.next()) {
                    bean1.setCust_name(resultSet.getString("company_name"));
                    bean1.setGstnno(resultSet.getString("vatno"));
                }
                DBConnection.closeQuietly(resultSet, preparedStatement);

                bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
                bean1.setInvoice_no(inv);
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
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> PurchaseReturnReport(String from_date, String to_date1) throws Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT lr_no as inv ,lr_date as date from lrformv_sales_return where lr_date between ? and ?");
            preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00"));
            preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00"));
            ResultSet rs11 = preparedStatement1.executeQuery();
            Double tcgst25 = 0.0, tcgst6 = 0.0, tcgst9 = 0.0, tcgst14 = 0.0;
            Double tsgst25 = 0.0, tsgst6 = 0.0, tsgst9 = 0.0, tsgst14 = 0.0;
            Double tigst5 = 0.0, tigst12 = 0.0, tigst18 = 0.0, tigst28 = 0.0;
            while (rs11.next()) {
                purchase_bean bean1 = new purchase_bean();
                String inv = rs11.getString("inv");
                tcgst25 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "cgstamount", "cgstrate", "2.5", bean1, "cgst25");
                tsgst25 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "sgstamount", "sgstrate", "2.5", bean1, "sgst25");
                tcgst6 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "cgstamount", "cgstrate", "6", bean1, "cgst6");
                tsgst6 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "sgstamount", "sgstrate", "6", bean1, "sgst6");
                tcgst9 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "cgstamount", "cgstrate", "9", bean1, "cgst9");
                tsgst9 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "sgstamount", "sgstrate", "9", bean1, "sgst9");
                tcgst14 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "cgstamount", "cgstrate", "14", bean1, "cgst14");
                tsgst14 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "sgstamount", "sgstrate", "14", bean1, "sgst14");
                tigst5 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "igstamount", "igstrate", "5", bean1, "igst5");
                tigst12 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "igstamount", "igstrate", "12", bean1, "igst12");
                tigst18 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "igstamount", "igstrate", "18", bean1, "igst18");
                tigst28 += sumTaxSlab(con, "lrform_detailsv_sales_return", "lr_no", inv, "igstamount", "igstrate", "28", bean1, "igst28");

                bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
                bean1.setInvoice_no(inv);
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
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> collection_summary_taxactual(String from_date, String to_date1) throws SQLException, Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            String fDb = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(from_date.replace("/", "-")) + " 00:00:00");
            String tDb = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(to_date1.replace("/", "-")) + " 00:00:00");
            Double tcgsti = 0.0, tcgsto = 0.0, tsgsti = 0.0, tsgsto = 0.0, tigsti = 0.0, tigsto = 0.0;

            purchase_bean bean2 = new purchase_bean();
            bean2.setCgst6("OUTPUT");
            tcgsto = querySingleSum(con, "select SUM(invoice_tax_details.cgstamount) as nmt FROM invoice,invoice_tax_details where invoice.invoice_no=invoice_tax_details.invoice_no and invoice.date between ? and ?", fDb, tDb);
            tsgsto = querySingleSum(con, "select SUM(invoice_tax_details.sgstamount) as nmt FROM invoice,invoice_tax_details where invoice.invoice_no=invoice_tax_details.invoice_no and invoice.date between ? and ?", fDb, tDb);
            tigsto = querySingleSum(con, "select SUM(invoice_tax_details.igstamount) as nmt FROM invoice,invoice_tax_details where invoice.invoice_no=invoice_tax_details.invoice_no and invoice.date between ? and ?", fDb, tDb);
            bean2.setCgst25("" + Math.round(tcgsto));
            bean2.setSgst25("" + Math.round(tsgsto));
            bean2.setIgst5("" + Math.round(tigsto));
            report.add(bean2);

            purchase_bean bean1 = new purchase_bean();
            bean1.setCgst6("INPUT");
            tcgsti = querySingleSum(con, "select SUM(lrform_detailsv.cgstamount) as nmt FROM lrformv,lrform_detailsv where lrformv.lr_no=lrform_detailsv.lr_no and lrformv.lr_date between ? and ?", fDb, tDb);
            tsgsti = querySingleSum(con, "select SUM(lrform_detailsv.sgstamount) as nmt FROM lrformv,lrform_detailsv where lrformv.lr_no=lrform_detailsv.lr_no and lrformv.lr_date between ? and ?", fDb, tDb);
            tigsti = querySingleSum(con, "select SUM(lrform_detailsv.igstamount) as nmt FROM lrformv,lrform_detailsv where lrformv.lr_no=lrform_detailsv.lr_no and lrformv.lr_date between ? and ?", fDb, tDb);
            bean1.setCgst25("" + Math.round(tcgsti));
            bean1.setSgst25("" + Math.round(tsgsti));
            bean1.setIgst5("" + Math.round(tigsti));
            report.add(bean1);

            purchase_bean bean3 = new purchase_bean();
            bean3.setCgst6("TOTAL");
            bean3.setCgst25("" + (Math.round(tcgsto) - Math.round(tcgsti)));
            bean3.setSgst25("" + (Math.round(tsgsto) - Math.round(tsgsti)));
            bean3.setIgst5("" + (Math.round(tigsto) - Math.round(tigsti)));
            report.add(bean3);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    private double querySingleSum(Connection con, String sql, String fDb, String tDb) {
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ps = con.prepareStatement(sql);
            ps.setString(1, fDb);
            ps.setString(2, tDb);
            rs = ps.executeQuery();
            if (rs.next() && rs.getString("nmt") != null) {
                return Double.parseDouble(rs.getString("nmt"));
            }
        } catch (Exception ignored) {
        } finally {
            DBConnection.closeQuietly(rs, ps);
        }
        return 0.0;
    }

    public List<purchase_bean> salereportsubmit(String datefrom, String dateto) throws SQLException, Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv ,date,total,vehicle_no from invoice where date between ? and ? and wotax='yes'");
            preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
            preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
            ResultSet rs11 = preparedStatement1.executeQuery();
            Double totalamount = 0.0;
            Double tcgst25 = 0.0, tcgst6 = 0.0, tcgst9 = 0.0, tcgst14 = 0.0;
            Double tsgst25 = 0.0, tsgst6 = 0.0, tsgst9 = 0.0, tsgst14 = 0.0;
            Double tigst5 = 0.0, tigst12 = 0.0, tigst18 = 0.0, tigst28 = 0.0;
            while (rs11.next()) {
                purchase_bean bean1 = new purchase_bean();
                String inv = rs11.getString("inv");
                tcgst25 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "cgstamount", "cgstrate", "2.5", bean1, "cgst25");
                tsgst25 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "sgstamount", "sgstrate", "2.5", bean1, "sgst25");
                tcgst6 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "cgstamount", "cgstrate", "6", bean1, "cgst6");
                tsgst6 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "sgstamount", "sgstrate", "6", bean1, "sgst6");
                tcgst9 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "cgstamount", "cgstrate", "9", bean1, "cgst9");
                tsgst9 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "sgstamount", "sgstrate", "9", bean1, "sgst9");
                tcgst14 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "cgstamount", "cgstrate", "14", bean1, "cgst14");
                tsgst14 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "sgstamount", "sgstrate", "14", bean1, "sgst14");
                tigst5 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "igstamount", "igstrate", "5", bean1, "igst5");
                tigst12 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "igstamount", "igstrate", "12", bean1, "igst12");
                tigst18 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "igstamount", "igstrate", "18", bean1, "igst18");
                tigst28 += sumTaxSlab(con, "invoice_tax_details", "invoice_no", inv, "igstamount", "igstrate", "28", bean1, "igst28");

                try {
                    totalamount = totalamount + Double.parseDouble(rs11.getString("total"));
                } catch (Exception ignored) {}

                PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master where cust_id=?");
                preparedStatementx.setString(1, rs11.getString("vehicle_no"));
                ResultSet resultSetx = preparedStatementx.executeQuery();
                if (resultSetx.next()) {
                    bean1.setCust_name(resultSetx.getString("cust_name"));
                    bean1.setGstnno(resultSetx.getString("company_vat"));
                }
                DBConnection.closeQuietly(resultSetx, preparedStatementx);

                bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
                bean1.setInvoice_no(inv);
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
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> salereturnreportsubmit(String datefrom, String dateto) throws SQLException, Exception {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select DISTINCT invoice_no as inv ,date,total,vehicle_no from invoice_sales_return where date between ? and ?");
            preparedStatement1.setString(1, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00"));
            preparedStatement1.setString(2, SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00"));
            ResultSet rs11 = preparedStatement1.executeQuery();
            Double totalamount = 0.0;
            Double tcgst25 = 0.0, tcgst6 = 0.0, tcgst9 = 0.0, tcgst14 = 0.0;
            Double tsgst25 = 0.0, tsgst6 = 0.0, tsgst9 = 0.0, tsgst14 = 0.0;
            Double tigst5 = 0.0, tigst12 = 0.0, tigst18 = 0.0, tigst28 = 0.0;
            while (rs11.next()) {
                purchase_bean bean1 = new purchase_bean();
                String inv = rs11.getString("inv");
                tcgst25 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "cgstamount", "cgstrate", "2.5", bean1, "cgst25");
                tsgst25 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "sgstamount", "sgstrate", "2.5", bean1, "sgst25");
                tcgst6 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "cgstamount", "cgstrate", "6", bean1, "cgst6");
                tsgst6 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "sgstamount", "sgstrate", "6", bean1, "sgst6");
                tcgst9 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "cgstamount", "cgstrate", "9", bean1, "cgst9");
                tsgst9 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "sgstamount", "sgstrate", "9", bean1, "sgst9");
                tcgst14 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "cgstamount", "cgstrate", "14", bean1, "cgst14");
                tsgst14 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "sgstamount", "sgstrate", "14", bean1, "sgst14");
                tigst5 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "igstamount", "igstrate", "5", bean1, "igst5");
                tigst12 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "igstamount", "igstrate", "12", bean1, "igst12");
                tigst18 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "igstamount", "igstrate", "18", bean1, "igst18");
                tigst28 += sumTaxSlab(con, "invoice_tax_details_sales_return", "invoice_no", inv, "igstamount", "igstrate", "28", bean1, "igst28");

                try {
                    totalamount = totalamount + Double.parseDouble(rs11.getString("total"));
                } catch (Exception ignored) {}

                PreparedStatement preparedStatementx = con.prepareStatement("select * from customer_master where cust_id=?");
                preparedStatementx.setString(1, rs11.getString("vehicle_no"));
                ResultSet resultSetx = preparedStatementx.executeQuery();
                if (resultSetx.next()) {
                    bean1.setCust_name(resultSetx.getString("cust_name"));
                    bean1.setGstnno(resultSetx.getString("company_vat"));
                }
                DBConnection.closeQuietly(resultSetx, preparedStatementx);

                bean1.setDate(CoreData.getDateFormatAsUser(rs11.getString("date")));
                bean1.setInvoice_no(inv);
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
            DBConnection.closeQuietly(rs11, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public purchase_bean FetchspareMaterial(String autoinvoice) {
        purchase_bean bean1 = new purchase_bean();
        int sparesize = 0;
        ArrayList<String> inv = new ArrayList<String>();
        ArrayList<String> d1 = new ArrayList<String>();
        ArrayList<String> totamt = new ArrayList<String>();
        ArrayList<String> remamt = new ArrayList<String>();
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            DBConnection connection = new DBConnection();
            Connection con = connection.getConnection();
            pst = con.prepareStatement("select * from lrformv where company_id = ? and CAST(remaining_amount AS DECIMAL(14,2)) > 0");
            pst.setString(1, autoinvoice);
            rs = pst.executeQuery();
            while (rs.next()) {
                inv.add(rs.getString("lr_no"));
                d1.add(rs.getString("lr_date"));
                totamt.add(rs.getString("net_amount"));
                remamt.add(rs.getString("remaining_amount"));
                ++sparesize;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs, pst);
            DBConnection.closeConnection();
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
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            DBConnection connection = new DBConnection();
            Connection con = connection.getConnection();
            // Fixed: parameterized query with numeric CAST and ThreadLocal cleanup
            pst = con.prepareStatement("select * from invoice where vehicle_no = ? and CAST(remaining_amount AS DECIMAL(14,2)) > 0");
            pst.setString(1, autoinvoice);
            rs = pst.executeQuery();
            while (rs.next()) {
                inv.add(rs.getString("invoice_no"));
                d1.add(rs.getString("date"));
                totamt.add(rs.getString("total"));
                remamt.add(rs.getString("remaining_amount"));
                recno.add(rs.getString("access_id"));
                ++sparesize;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs, pst);
            DBConnection.closeConnection();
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
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select * from purchase_order_details where qtyremaining > 0");
            ResultSet rs112 = preparedStatement1.executeQuery();
            while (rs112.next()) {
                purchase_bean bean = new purchase_bean();
                bean.setInvoice_no(rs112.getString("pono"));
                bean.setCust_name(rs112.getString("custid"));
                bean.setAddress(rs112.getString("descrip"));
                bean.setQty1(rs112.getString("qty"));
                bean.setRecidno(rs112.getString("qtyremaining"));
                PreparedStatement preparedStatement12 = con.prepareStatement("select * from customer_master_details where customer_no=?");
                preparedStatement12.setString(1, rs112.getString(1));
                ResultSet resultSet1 = preparedStatement12.executeQuery();
                if (resultSet1.next()) {
                    bean.setCustomername(resultSet1.getString("customer_name"));
                }
                DBConnection.closeQuietly(resultSet1, preparedStatement12);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs112, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> DcOsReport() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select * from purchase_order_details where dcqty > 0");
            ResultSet rs112 = preparedStatement1.executeQuery();
            while (rs112.next()) {
                purchase_bean bean = new purchase_bean();
                bean.setInvoice_no(rs112.getString("invoice_no"));
                bean.setCust_name(rs112.getString("custid"));
                bean.setAddress(rs112.getString("descrip"));
                bean.setQty1(rs112.getString("qty"));
                bean.setRecidno(rs112.getString("dcqty"));
                PreparedStatement preparedStatement12 = con.prepareStatement("select * from customer_master_details where customer_no=?");
                preparedStatement12.setString(1, rs112.getString(1));
                ResultSet resultSet1 = preparedStatement12.executeQuery();
                if (resultSet1.next()) {
                    bean.setCustomername(resultSet1.getString("customer_name"));
                }
                DBConnection.closeQuietly(resultSet1, preparedStatement12);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs112, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> DcOwSrcOsReport() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select * from outsrc_dc_details where remainingqty > 0");
            ResultSet rs112 = preparedStatement1.executeQuery();
            while (rs112.next()) {
                purchase_bean bean = new purchase_bean();
                bean.setInvoice_no(rs112.getString("Dc_id"));
                bean.setAddress(rs112.getString("description"));
                bean.setQty1(rs112.getString("qty"));
                bean.setRecidno(rs112.getString("remainingqty"));
                PreparedStatement preparedStatement12 = con.prepareStatement("select * from outsrcdc where Dc_id=?");
                preparedStatement12.setString(1, rs112.getString("Dc_id"));
                ResultSet resultSet1 = preparedStatement12.executeQuery();
                if (resultSet1.next()) {
                    bean.setCustomername(resultSet1.getString("cust_name"));
                }
                DBConnection.closeQuietly(resultSet1, preparedStatement12);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs112, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> AgeingReport() throws SQLException {
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        ArrayList<purchase_bean> report = new ArrayList<purchase_bean>();
        try {
            PreparedStatement preparedStatement1 = con.prepareStatement("select * from invoice where CAST(remaining_amount AS DECIMAL(14,2)) > 0");
            ResultSet rs112 = preparedStatement1.executeQuery();
            while (rs112.next()) {
                int ss = 0;
                try { ss = rs112.getInt("termcond"); } catch (Exception ignored) {}
                int diffInDays = 0;
                try {
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    Date startDate = sdf.parse(rs112.getString("date"));
                    Date today = sdf.parse(sdf.format(new Date()));
                    diffInDays = (int) ((today.getTime() - startDate.getTime()) / 86400000L);
                } catch (Exception ignored) {}
                if (ss >= diffInDays) continue;

                purchase_bean bean = new purchase_bean();
                bean.setAddress(diffInDays == 0 ? "Today" : String.valueOf(diffInDays));
                bean.setInvoice_no(rs112.getString("invoice_no"));
                bean.setCust_name(rs112.getString("vehicle_no"));
                try {
                    bean.setDate(CoreData.getDateFormatAsUser(rs112.getString("date")));
                } catch (Exception ignored) {}
                bean.setTot(rs112.getString("remaining_amount"));

                PreparedStatement preparedStatement12 = con.prepareStatement("select * from customer_master_details where customer_no=?");
                preparedStatement12.setString(1, rs112.getString("vehicle_no"));
                ResultSet resultSet1 = preparedStatement12.executeQuery();
                if (resultSet1.next()) {
                    bean.setCustomername(resultSet1.getString("customer_name"));
                }
                DBConnection.closeQuietly(resultSet1, preparedStatement12);
                report.add(bean);
            }
            DBConnection.closeQuietly(rs112, preparedStatement1);
        } finally {
            DBConnection.closeConnection();
        }
        return report;
    }

    public List<purchase_bean> enquiryReportDetails(String datefrom, String dateto) {
        ArrayList<purchase_bean> list = new ArrayList<purchase_bean>();
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        PreparedStatement preparedStatement1 = null;
        ResultSet rs11 = null;
        try {
            datefrom = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00");
            dateto = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00");
            String[] d1 = datefrom.split(" ");
            String[] d2 = dateto.split(" ");
            preparedStatement1 = con.prepareStatement("select * from inquiry where date between ? and ?");
            preparedStatement1.setString(1, d1[0]);
            preparedStatement1.setString(2, d2[0]);
            rs11 = preparedStatement1.executeQuery();
            while (rs11.next()) {
                purchase_bean b = new purchase_bean();
                b.setEnquiryid(rs11.getString("inquiry_id"));
                b.setCust_name(rs11.getString("name"));
                b.setSource(rs11.getString("source"));
                b.setDestination(rs11.getString("destination"));
                b.setType(rs11.getString("type"));
                b.setBuyrate("");
                b.setBrocker(rs11.getString("contact_person"));
                b.setStatus("1".equals(rs11.getString("status")) ? "WON" : "LOOSE");
                b.setRemark(rs11.getString("remark"));
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs11, preparedStatement1);
            DBConnection.closeConnection();
        }
        return list;
    }

    public List<purchase_bean> LRReportDetails(String datefrom, String dateto, String customer, String transp) {
        ArrayList<purchase_bean> list = new ArrayList<purchase_bean>();
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        PreparedStatement preparedStatement1 = null;
        ResultSet rs11 = null;
        try {
            String cond1 = "";
            String cond2 = "";
            if (customer != null && !customer.trim().isEmpty()) {
                String[] c = customer.split("-");
                if (c.length > 1) cond1 = " and customer_no='" + c[1].trim() + "' ";
            }
            if (transp != null && !transp.trim().isEmpty()) {
                String[] t = transp.split("-");
                if (t.length > 1) cond2 = " and transporter_code='" + t[1].trim() + "' ";
            }
            datefrom = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00");
            dateto = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00");
            String[] d1 = datefrom.split(" ");
            String[] d2 = dateto.split(" ");
            preparedStatement1 = con.prepareStatement("select * from lr where date between ? and ? " + cond1 + " " + cond2);
            preparedStatement1.setString(1, d1[0]);
            preparedStatement1.setString(2, d2[0]);
            rs11 = preparedStatement1.executeQuery();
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
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs11, preparedStatement1);
            DBConnection.closeConnection();
        }
        return list;
    }

    public List<purchase_bean> monthlybookingdetails(String datefrom, String dateto) {
        ArrayList<purchase_bean> list = new ArrayList<purchase_bean>();
        DBConnection connection = new DBConnection();
        Connection con = connection.getConnection();
        PreparedStatement preparedStatement1 = null;
        ResultSet rs = null;
        try {
            datefrom = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(datefrom.replace("/", "-")) + " 00:00:00");
            dateto = SystemDateTime.From_dd_mm_yyyy_HH_mm_ss_to_yyyy_mm_dd_HH_mm_ss(String.valueOf(dateto.replace("/", "-")) + " 00:00:00");
            String[] d1 = datefrom.split(" ");
            String[] d2 = dateto.split(" ");
            preparedStatement1 = con.prepareStatement("select * from lr where date between ? and ? GROUP BY vehicle_Type");
            preparedStatement1.setString(1, d1[0]);
            preparedStatement1.setString(2, d2[0]);
            rs = preparedStatement1.executeQuery();
            double d = 0.0;
            while (rs.next()) {
                purchase_bean b = new purchase_bean();
                PreparedStatement ps = con.prepareStatement("select SUM(invoice_value) as selling,SUM(total_amount) as purchase,COUNT(vehicle_Type) as vcount from lr where date between ? and ? and vehicle_Type=?");
                ps.setString(1, d1[0]);
                ps.setString(2, d2[0]);
                ps.setString(3, rs.getString("vehicle_Type"));
                ResultSet rs2 = ps.executeQuery();
                if (rs2.next()) {
                    b.setTotallr(rs2.getString("vcount"));
                    b.setVehicletype(rs.getString("vehicle_Type"));
                    b.setVehiclebrkup("");
                    b.setBuyrate(rs2.getString("purchase"));
                    b.setSellrate(rs2.getString("selling"));
                    double dsell = 0.0;
                    double dpur = 0.0;
                    try { dsell = Double.parseDouble(rs2.getString("selling")); } catch (Exception ignored) {}
                    try { dpur = Double.parseDouble(rs2.getString("purchase")); } catch (Exception ignored) {}
                    b.setProfit("" + (dsell - dpur));
                    d += dsell;
                    list.add(b);
                }
                DBConnection.closeQuietly(rs2, ps);
            }
            purchase_bean b2 = new purchase_bean();
            b2.setTot("" + d);
            list.add(b2);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs, preparedStatement1);
            DBConnection.closeConnection();
        }
        return list;
    }
}