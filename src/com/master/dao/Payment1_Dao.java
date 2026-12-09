package com.master.dao;

import com.DB.DBConnection;
import com.master.model.Payment1Model;
import com.master.util.CoreData;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Payment1_Dao {
    DBConnection connection = new DBConnection();

    private String toDbDate(String d) {
        if (d == null || d.trim().isEmpty()) {
            return d;
        }
        String trimmed = d.trim();
        if (trimmed.matches("\\d{4}-\\d{2}-\\d{2}.*")) {
            return trimmed.substring(0, 10);
        }
        try {
            return CoreData.getDateFormatAsDb(trimmed);
        } catch (Exception e) {
            return trimmed;
        }
    }

    private BigDecimal subtractNonNegative(String currentAmt, String paidAmt) {
        BigDecimal cur = BigDecimal.ZERO;
        BigDecimal paid = BigDecimal.ZERO;
        try {
            if (currentAmt != null && !currentAmt.trim().isEmpty()) {
                cur = new BigDecimal(currentAmt.trim());
            }
        } catch (Exception ignored) {}
        try {
            if (paidAmt != null && !paidAmt.trim().isEmpty()) {
                paid = new BigDecimal(paidAmt.trim());
            }
        } catch (Exception ignored) {}
        BigDecimal res = cur.subtract(paid);
        if (res.compareTo(BigDecimal.ZERO) < 0) {
            res = BigDecimal.ZERO;
        }
        return res.setScale(2, RoundingMode.HALF_UP);
    }

    public Payment1Model FetchspareMaterial12(String transporter_code) {
        Payment1Model bean1 = new Payment1Model();
        int sparesize = 0;
        ArrayList<String> trip_id2 = new ArrayList<String>();
        ArrayList<String> updown_id2 = new ArrayList<String>();
        ArrayList<String> lr_number2 = new ArrayList<String>();
        ArrayList<String> commision2 = new ArrayList<String>();
        ArrayList<String> remaining_amount2 = new ArrayList<String>();
        ArrayList<String> date2 = new ArrayList<String>();
        PreparedStatement pst1 = null;
        ResultSet rs1 = null;
        try {
            Connection conn = this.connection.getConnection();
            pst1 = conn.prepareStatement("SELECT * FROM commission WHERE transporter_code = ? AND CAST(remaining_amount AS DECIMAL(14,2)) > 0");
            pst1.setString(1, transporter_code);
            rs1 = pst1.executeQuery();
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
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs1, pst1);
            DBConnection.closeConnection();
        }
        return bean1;
    }

    public String inserttransporterpaymentv(Payment1Model dpb) {
        String response = "fail";
        PreparedStatement preparedStatement3 = null;
        ResultSet resultSet2 = null;
        PreparedStatement pstcx9 = null;
        PreparedStatement pst31 = null;
        PreparedStatement pst331 = null;
        try {
            Connection conn = this.connection.getConnection();
            preparedStatement3 = conn.prepareStatement("SELECT MAX(CAST(SUBSTRING(Documentsno, -4) AS UNSIGNED)) AS myval1 FROM transportercreditdebit");
            int myval2 = 1;
            resultSet2 = preparedStatement3.executeQuery();
            if (resultSet2.next()) {
                try {
                    String mystr2 = resultSet2.getString("myval1");
                    if (mystr2 != null && !mystr2.trim().isEmpty()) {
                        myval2 = Integer.parseInt(mystr2.trim()) + 1;
                    }
                } catch (Exception e) {
                    myval2 = 1;
                }
            }
            String stringValue = String.valueOf(myval2);
            String ap = "TP";
            stringValue = stringValue.length() == 1 ? "HSL/RTP/" + ap + "/000" + stringValue
                    : (stringValue.length() == 2 ? "HSL/RTP/" + ap + "/00" + stringValue
                    : (stringValue.length() == 3 ? "HSL/RTP/" + ap + "/0" + stringValue
                    : "HSL/RTP/" + ap + "/" + stringValue));
            dpb.setVoucher_no(stringValue);

            String dealercode = "";
            String name = "";
            String name_id = "";
            try {
                String s = dpb.getTransporter_name();
                if (s != null && s.contains("-")) {
                    String[] parts = s.split("-");
                    name = parts[0].trim();
                    dealercode = parts[1].trim();
                    name_id = parts[1].trim();
                } else if (s != null) {
                    name = s.trim();
                }
            } catch (Exception ignored) {}

            try {
                if ("1".equals(dpb.getPaymod())) {
                    dpb.setTotal_amount(dpb.getNet_amount());
                }
            } catch (Exception ignored) {}

            String payDateDb = toDbDate(dpb.getPayment_date());
            String paybycash = dpb.getTotal_amount();

            pstcx9 = conn.prepareStatement(
                "INSERT INTO transporterpayment(Invoiceno,transporter_name,transporter_address,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,particular,bankname,receiptno,verifyby,transporter_id) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"
            );
            pstcx9.setString(1, stringValue);
            pstcx9.setString(2, name);
            pstcx9.setString(3, "");
            pstcx9.setString(4, paybycash);
            pstcx9.setString(5, dpb.getPaymod());
            try {
                String chqDate = dpb.getCheque_date();
                pstcx9.setString(6, (chqDate != null && !chqDate.trim().isEmpty()) ? toDbDate(chqDate) : null);
            } catch (Exception e) {
                pstcx9.setString(6, null);
            }
            pstcx9.setString(7, dpb.getCheque_no());
            pstcx9.setString(8, dpb.getTranscation_id() != null ? dpb.getTranscation_id() : "");
            pstcx9.setString(9, "");
            pstcx9.setString(10, "1".equals(dpb.getPaymod()) ? paybycash : "");
            pstcx9.setString(11, "3".equals(dpb.getPaymod()) ? paybycash : "");
            pstcx9.setString(12, "4".equals(dpb.getPaymod()) ? paybycash : "");
            pstcx9.setString(13, payDateDb);
            pstcx9.setString(14, dpb.getRemark() != null ? dpb.getRemark() : "");
            pstcx9.setString(15, dpb.getBankname() != null ? dpb.getBankname() : "");
            pstcx9.setString(16, stringValue);
            pstcx9.setString(17, dpb.getVerifyby() != null ? dpb.getVerifyby() : "");
            pstcx9.setString(18, dealercode);
            pstcx9.executeUpdate();

            pst31 = conn.prepareStatement(
                "INSERT INTO transportercreditdebit(Transporter_code, Date, Documentsno, Remark, Typecode, type, Amount, Name) VALUES (?,?,?,'Payment to Transporter','201','Debit',?,?)"
            );
            pst31.setString(1, dealercode);
            pst31.setString(2, payDateDb);
            pst31.setString(3, stringValue);
            pst31.setString(4, paybycash);
            pst31.setString(5, name);
            pst31.executeUpdate();

            String paymod = "";
            if ("1".equals(dpb.getPaymod())) {
                paymod = "cash";
            } else if ("3".equals(dpb.getPaymod())) {
                paymod = "Cheque";
            } else if ("4".equals(dpb.getPaymod())) {
                paymod = "NEFT";
            }

            // Money OUT (payout to transporter) must be Debit / Typecode 101 in Daily Cash Report
            pst331 = conn.prepareStatement(
                "INSERT INTO diley_cashreport(Customercode, Date, Documentsno, Remark, Typecode, type, Amount, Name, emp_id, cash_source, form_source) VALUES (?,?,?,?,'101','Debit',?,?,?,?,'Transporter Payment Form')"
            );
            pst331.setString(1, dealercode);
            pst331.setString(2, payDateDb);
            pst331.setString(3, stringValue);
            pst331.setString(4, dpb.getRemark() != null ? dpb.getRemark() : "");
            pst331.setString(5, paybycash);
            pst331.setString(6, name);
            pst331.setString(7, name_id);
            pst331.setString(8, paymod);
            pst331.executeUpdate();

            if (dpb.getLr_number2() != null && dpb.getCommcheck() != null) {
                for (int i = 0; i < dpb.getLr_number2().size(); i++) {
                    if (i >= dpb.getCommcheck().length) break;
                    String chk = dpb.getCommcheck()[i];
                    if (chk == null || chk.trim().isEmpty()) continue;

                    PreparedStatement pstcx99 = null;
                    PreparedStatement pst = null;
                    ResultSet rst = null;
                    PreparedStatement pst11 = null;
                    try {
                        pstcx99 = conn.prepareStatement(
                            "INSERT INTO transporter_payment_details(suppliername,date,invoiceno,balanceamount,paidamount,voucherno,suppcode) VALUES(?,?,?,?,?,?,?)"
                        );
                        pstcx99.setString(1, name);
                        pstcx99.setString(2, dpb.getDate2().get(i));
                        pstcx99.setString(3, dpb.getLr_number2().get(i));
                        pstcx99.setString(4, dpb.getCommision2().get(i));
                        pstcx99.setString(5, dpb.getRemaining_amount2().get(i));
                        pstcx99.setString(6, stringValue);
                        pstcx99.setString(7, dealercode);
                        pstcx99.executeUpdate();

                        boolean hasTrip = dpb.getTrip_id2() != null && i < dpb.getTrip_id2().size()
                                && dpb.getTrip_id2().get(i) != null && !dpb.getTrip_id2().get(i).trim().isEmpty();

                        if (hasTrip) {
                            pst = conn.prepareStatement("SELECT remaining_amount FROM commission WHERE LR_no = ? AND transporter_code = ? AND trip_id = ?");
                            pst.setString(1, dpb.getLr_number2().get(i));
                            pst.setString(2, dealercode);
                            pst.setString(3, dpb.getTrip_id2().get(i));
                        } else {
                            pst = conn.prepareStatement("SELECT remaining_amount FROM commission WHERE LR_no = ? AND transporter_code = ?");
                            pst.setString(1, dpb.getLr_number2().get(i));
                            pst.setString(2, dealercode);
                        }
                        rst = pst.executeQuery();
                        if (rst.next()) {
                            BigDecimal amtnew = subtractNonNegative(rst.getString("remaining_amount"), dpb.getRemaining_amount2().get(i));
                            if (hasTrip) {
                                pst11 = conn.prepareStatement("UPDATE commission SET remaining_amount = ? WHERE LR_no = ? AND transporter_code = ? AND trip_id = ?");
                                pst11.setString(1, amtnew.toPlainString());
                                pst11.setString(2, dpb.getLr_number2().get(i));
                                pst11.setString(3, dealercode);
                                pst11.setString(4, dpb.getTrip_id2().get(i));
                            } else {
                                pst11 = conn.prepareStatement("UPDATE commission SET remaining_amount = ? WHERE LR_no = ? AND transporter_code = ?");
                                pst11.setString(1, amtnew.toPlainString());
                                pst11.setString(2, dpb.getLr_number2().get(i));
                                pst11.setString(3, dealercode);
                            }
                            pst11.executeUpdate();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    } finally {
                        DBConnection.closeQuietly(null, pstcx99);
                        DBConnection.closeQuietly(rst, pst);
                        DBConnection.closeQuietly(null, pst11);
                    }
                }
            }
            response = "success";
        } catch (Exception e) {
            e.printStackTrace();
            response = "fail";
        } finally {
            DBConnection.closeQuietly(resultSet2, preparedStatement3);
            DBConnection.closeQuietly(null, pstcx9);
            DBConnection.closeQuietly(null, pst31);
            DBConnection.closeQuietly(null, pst331);
            DBConnection.closeConnection();
        }
        return response;
    }

    public String insertcustomerpaymentv(Payment1Model dpb) {
        PreparedStatement preparedStatement1x = null;
        ResultSet resultSet1x = null;
        PreparedStatement pstcx9 = null;
        PreparedStatement pst31 = null;
        PreparedStatement pstCash = null;
        try {
            Connection conn = this.connection.getConnection();
            int len1 = 0;
            preparedStatement1x = conn.prepareStatement("SELECT COUNT(*) FROM customercreditdebit");
            resultSet1x = preparedStatement1x.executeQuery();
            if (resultSet1x.next()) {
                len1 = resultSet1x.getInt(1);
            }
            int size = len1 + 1;
            String stringValue = String.valueOf(size);
            String ap = "CP";
            stringValue = stringValue.length() == 1 ? "HSL/CP/" + ap + "/000" + stringValue
                    : (stringValue.length() == 2 ? "HSL/CP/" + ap + "/00" + stringValue
                    : (stringValue.length() == 3 ? "HSL/CP/" + ap + "/0" + stringValue
                    : "HSL/CP/" + ap + "/" + stringValue));
            dpb.setVoucher_no(stringValue);

            String dealercode = "";
            String name = "";
            String name_id = "";
            try {
                String s = dpb.getCustomer_name();
                if (s != null && s.contains("-")) {
                    String[] parts = s.split("-");
                    name = parts[0].trim();
                    dealercode = parts[1].trim();
                    name_id = parts[1].trim();
                } else if (s != null) {
                    name = s.trim();
                }
            } catch (Exception ignored) {}

            try {
                if ("1".equals(dpb.getPaymod())) {
                    dpb.setTotal_amount(dpb.getNet_amount());
                }
            } catch (Exception ignored) {}

            String payDateDb = toDbDate(dpb.getPayment_date());
            String paybycash = dpb.getTotal_amount();

            pstcx9 = conn.prepareStatement(
                "INSERT INTO customerpayment(Invoiceno,customername,paidamount,pay_mode,CHECK_date,check_no,card_trn_id,insurance_comp,paybycash,paybycheque,paybycredit,date,particular,bankname,receiptno,verifyby,lead_no,status,customerid) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"
            );
            pstcx9.setString(1, stringValue);
            pstcx9.setString(2, name);
            pstcx9.setString(3, paybycash);
            pstcx9.setString(4, dpb.getPaymod());
            try {
                String chqDate = dpb.getCheque_date();
                pstcx9.setString(5, (chqDate != null && !chqDate.trim().isEmpty()) ? toDbDate(chqDate) : null);
            } catch (Exception e) {
                pstcx9.setString(5, null);
            }
            pstcx9.setString(6, dpb.getCheque_no());
            pstcx9.setString(7, dpb.getTranscation_id() != null ? dpb.getTranscation_id() : "");
            pstcx9.setString(8, "");
            pstcx9.setString(9, "1".equals(dpb.getPaymod()) ? paybycash : "");
            pstcx9.setString(10, "3".equals(dpb.getPaymod()) ? paybycash : "");
            pstcx9.setString(11, "4".equals(dpb.getPaymod()) ? paybycash : "");
            pstcx9.setString(12, payDateDb);
            pstcx9.setString(13, dpb.getRemark() != null ? dpb.getRemark() : "");
            // Fixed: parameter 14 (not 1)
            pstcx9.setString(14, dpb.getBankname() != null ? dpb.getBankname() : "");
            pstcx9.setString(15, stringValue);
            pstcx9.setString(16, dpb.getVerifyby() != null ? dpb.getVerifyby() : "");
            pstcx9.setString(17, "");
            pstcx9.setString(18, "1");
            pstcx9.setString(19, dealercode);
            pstcx9.executeUpdate();

            pst31 = conn.prepareStatement(
                "INSERT INTO customercreditdebit(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name) VALUES (?,?,?,'Customer Payment','201','Credit',?,?)"
            );
            pst31.setString(1, dealercode);
            pst31.setString(2, payDateDb);
            pst31.setString(3, stringValue);
            pst31.setString(4, paybycash);
            pst31.setString(5, name);
            pst31.executeUpdate();

            String paymod = "";
            if ("1".equals(dpb.getPaymod())) {
                paymod = "cash";
            } else if ("3".equals(dpb.getPaymod())) {
                paymod = "Cheque";
            } else if ("4".equals(dpb.getPaymod())) {
                paymod = "NEFT";
            }

            // Money IN (receipt from customer) is Credit / Typecode 201 in Daily Cash Report
            pstCash = conn.prepareStatement(
                "INSERT INTO diley_cashreport(Customercode,Date,Documentsno,Remark,Typecode,type,Amount,Name,emp_id,cash_source,form_source) VALUES (?,?,?,'Customer Payment','201','Credit',?,?,?,?,'Customer Payment Form')"
            );
            pstCash.setString(1, dealercode);
            pstCash.setString(2, payDateDb);
            pstCash.setString(3, stringValue);
            pstCash.setString(4, paybycash);
            pstCash.setString(5, name);
            pstCash.setString(6, name_id);
            pstCash.setString(7, paymod);
            pstCash.executeUpdate();

            if (dpb.getInv1() != null && dpb.getInvcheck() != null) {
                for (int i = 0; i < dpb.getInv1().length; i++) {
                    if (i >= dpb.getInvcheck().length) break;
                    String chk = dpb.getInvcheck()[i];
                    if (chk == null || chk.trim().isEmpty()) continue;

                    PreparedStatement pstcx99 = null;
                    PreparedStatement pst = null;
                    ResultSet rst = null;
                    PreparedStatement pst11 = null;
                    try {
                        pstcx99 = conn.prepareStatement(
                            "INSERT INTO customer_payment_details(suppliername,date,invoiceno,balanceamount,paidamount,voucherno,suppcode) VALUES(?,?,?,?,?,?,?)"
                        );
                        pstcx99.setString(1, name);
                        pstcx99.setString(2, toDbDate(dpb.getD11()[i]));
                        pstcx99.setString(3, dpb.getInv1()[i]);
                        pstcx99.setString(4, dpb.getTotamt1()[i]);
                        pstcx99.setString(5, dpb.getReamt1()[i]);
                        pstcx99.setString(6, stringValue);
                        pstcx99.setString(7, dealercode);
                        pstcx99.executeUpdate();

                        pst = conn.prepareStatement("SELECT remaining_amount FROM invoice WHERE invoice_no = ?");
                        pst.setString(1, dpb.getInv1()[i]);
                        rst = pst.executeQuery();
                        if (rst.next()) {
                            BigDecimal amtnew = subtractNonNegative(rst.getString("remaining_amount"), dpb.getReamt1()[i]);
                            pst11 = conn.prepareStatement("UPDATE invoice SET remaining_amount = ? WHERE invoice_no = ?");
                            pst11.setString(1, amtnew.toPlainString());
                            pst11.setString(2, dpb.getInv1()[i]);
                            pst11.executeUpdate();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    } finally {
                        DBConnection.closeQuietly(null, pstcx99);
                        DBConnection.closeQuietly(rst, pst);
                        DBConnection.closeQuietly(null, pst11);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(resultSet1x, preparedStatement1x);
            DBConnection.closeQuietly(null, pstcx9);
            DBConnection.closeQuietly(null, pst31);
            DBConnection.closeQuietly(null, pstCash);
            DBConnection.closeConnection();
        }
        return "success";
    }

    public List<Payment1Model> getTransporterOutstandingDetails() {
        ArrayList<Payment1Model> list = new ArrayList<Payment1Model>();
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            Connection conn = this.connection.getConnection();
            pst = conn.prepareStatement("SELECT DISTINCT transporter_code FROM transportercreditdebit WHERE transporter_code IS NOT NULL AND transporter_code <> ''");
            rs = pst.executeQuery();
            while (rs.next()) {
                String code = rs.getString(1);
                PreparedStatement pst1 = null;
                ResultSet rs1 = null;
                PreparedStatement pst2 = null;
                ResultSet rs2 = null;
                PreparedStatement pst3 = null;
                ResultSet rs3 = null;
                try {
                    BigDecimal sum_debit = BigDecimal.ZERO;
                    BigDecimal sum_credit = BigDecimal.ZERO;

                    pst1 = conn.prepareStatement("SELECT SUM(Amount) FROM transportercreditdebit WHERE transporter_code = ? AND Typecode = '101'");
                    pst1.setString(1, code);
                    rs1 = pst1.executeQuery();
                    if (rs1.next() && rs1.getBigDecimal(1) != null) {
                        sum_debit = rs1.getBigDecimal(1);
                    }

                    pst2 = conn.prepareStatement("SELECT SUM(Amount) FROM transportercreditdebit WHERE transporter_code = ? AND Typecode = '201'");
                    pst2.setString(1, code);
                    rs2 = pst2.executeQuery();
                    if (rs2.next() && rs2.getBigDecimal(1) != null) {
                        sum_credit = rs2.getBigDecimal(1);
                    }

                    BigDecimal debit_credit = sum_debit.subtract(sum_credit);
                    // Include both positive dues and negative (advance/overpaid) balances; skip only exact zero
                    if (debit_credit.compareTo(BigDecimal.ZERO) == 0) continue;

                    Payment1Model model = new Payment1Model();
                    model.setTransporter_code(code);
                    pst3 = conn.prepareStatement("SELECT * FROM transporter_master WHERE transporter_no = ?");
                    pst3.setString(1, code);
                    rs3 = pst3.executeQuery();
                    if (rs3.next()) {
                        model.setTransporter_name(rs3.getString("transporter_name"));
                        model.setTransporter_address(rs3.getString("transporter_address"));
                        model.setTransporter_mobile(rs3.getString("mobile"));
                        model.setCity(rs3.getString("city"));
                        model.setCompany(rs3.getString("company_name"));
                    }
                    model.setAmt2(debit_credit.setScale(2, RoundingMode.HALF_UP).toPlainString());
                    list.add(model);
                } finally {
                    DBConnection.closeQuietly(rs1, pst1);
                    DBConnection.closeQuietly(rs2, pst2);
                    DBConnection.closeQuietly(rs3, pst3);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs, pst);
            DBConnection.closeConnection();
        }
        return list;
    }

    public List<Payment1Model> getCustomerOutstandingDetails() {
        ArrayList<Payment1Model> list = new ArrayList<Payment1Model>();
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            Connection conn = this.connection.getConnection();
            pst = conn.prepareStatement("SELECT DISTINCT Customercode FROM customercreditdebit WHERE Customercode IS NOT NULL AND Customercode <> ''");
            rs = pst.executeQuery();
            while (rs.next()) {
                String code = rs.getString(1);
                PreparedStatement pst1 = null;
                ResultSet rs1 = null;
                PreparedStatement pst2 = null;
                ResultSet rs2 = null;
                PreparedStatement pst3 = null;
                ResultSet rs3 = null;
                try {
                    BigDecimal sum_debit = BigDecimal.ZERO;
                    BigDecimal sum_credit = BigDecimal.ZERO;

                    pst1 = conn.prepareStatement("SELECT SUM(Amount) FROM customercreditdebit WHERE Customercode = ? AND Typecode = '101'");
                    pst1.setString(1, code);
                    rs1 = pst1.executeQuery();
                    if (rs1.next() && rs1.getBigDecimal(1) != null) {
                        sum_debit = rs1.getBigDecimal(1);
                    }

                    // Include both 201 and legacy 202 payment credits
                    pst2 = conn.prepareStatement("SELECT SUM(Amount) FROM customercreditdebit WHERE Customercode = ? AND Typecode IN ('201', '202')");
                    pst2.setString(1, code);
                    rs2 = pst2.executeQuery();
                    if (rs2.next() && rs2.getBigDecimal(1) != null) {
                        sum_credit = rs2.getBigDecimal(1);
                    }

                    BigDecimal debit_credit = sum_debit.subtract(sum_credit);
                    // Include both positive dues and negative (advance/overpaid) balances; skip only exact zero
                    if (debit_credit.compareTo(BigDecimal.ZERO) == 0) continue;

                    Payment1Model model = new Payment1Model();
                    model.setTransporter_code(code);
                    pst3 = conn.prepareStatement("SELECT * FROM customer_master_details WHERE customer_no = ?");
                    pst3.setString(1, code);
                    rs3 = pst3.executeQuery();
                    if (rs3.next()) {
                        model.setTransporter_name(rs3.getString("customer_name"));
                        model.setTransporter_address(rs3.getString("customer_address"));
                        model.setTransporter_mobile(rs3.getString("mobile_no"));
                        model.setCity(rs3.getString("city"));
                        model.setCompany(rs3.getString("company_name"));
                    }
                    model.setAmt2(debit_credit.setScale(2, RoundingMode.HALF_UP).toPlainString());
                    list.add(model);
                } finally {
                    DBConnection.closeQuietly(rs1, pst1);
                    DBConnection.closeQuietly(rs2, pst2);
                    DBConnection.closeQuietly(rs3, pst3);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs, pst);
            DBConnection.closeConnection();
        }
        return list;
    }

    public List<Payment1Model> getTransporterPayDetails(String transporter_name, String from_date, String to_date) {
        ArrayList<Payment1Model> list = new ArrayList<Payment1Model>();
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            String[] trans = transporter_name != null ? transporter_name.split("-") : new String[0];
            String transId = trans.length > 1 ? trans[1].trim() : (trans.length == 1 ? trans[0].trim() : "");
            Connection conn = this.connection.getConnection();
            pst = conn.prepareStatement("SELECT * FROM transporterpayment WHERE transporter_id = ? AND date BETWEEN ? AND ?");
            pst.setString(1, transId);
            pst.setString(2, toDbDate(from_date));
            pst.setString(3, toDbDate(to_date));
            rs = pst.executeQuery();
            while (rs.next()) {
                Payment1Model model = new Payment1Model();
                model.setTransporter_name(rs.getString("transporter_name"));
                model.setReceipt_no(rs.getString("receiptno"));
                model.setDate(rs.getString("date"));
                model.setPaid_amount(rs.getString("paidamount"));
                list.add(model);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs, pst);
            DBConnection.closeConnection();
        }
        return list;
    }

    public List<Payment1Model> getCustomerPayDetails(String customer_name, String from_date, String to_date) {
        ArrayList<Payment1Model> list = new ArrayList<Payment1Model>();
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            String[] cust = customer_name != null ? customer_name.split("-") : new String[0];
            String custId = cust.length > 1 ? cust[1].trim() : (cust.length == 1 ? cust[0].trim() : "");
            Connection conn = this.connection.getConnection();
            pst = conn.prepareStatement("SELECT * FROM customerpayment WHERE customerid = ? AND date BETWEEN ? AND ?");
            pst.setString(1, custId);
            pst.setString(2, toDbDate(from_date));
            pst.setString(3, toDbDate(to_date));
            rs = pst.executeQuery();
            while (rs.next()) {
                Payment1Model model = new Payment1Model();
                model.setTransporter_name(rs.getString("customername"));
                model.setReceipt_no(rs.getString("receiptno"));
                model.setDate(rs.getString("date"));
                model.setPaid_amount(rs.getString("paidamount"));
                list.add(model);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            DBConnection.closeQuietly(rs, pst);
            DBConnection.closeConnection();
        }
        return list;
    }
}