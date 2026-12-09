/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.MaterialReceivedModel;
import com.master.model.invoicebean;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MAterialReceivedDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public List<MaterialReceivedModel> insert_material_details(String pono, MaterialReceivedModel materialReceived) {
        ArrayList<MaterialReceivedModel> products = new ArrayList<MaterialReceivedModel>();
        ArrayList stock = new ArrayList();
        int i = 0;
        try {
            PreparedStatement preparedStatement1 = this.conn.prepareStatement("select * from purchase_order_details where pono=? and remaining_quantity>0 ");
            preparedStatement1.setString(1, pono);
            ResultSet resultSet1 = preparedStatement1.executeQuery();
            System.out.println(preparedStatement1);
            while (resultSet1.next()) {
                MaterialReceivedModel m_bean = new MaterialReceivedModel();
                m_bean.setMaterial_code1(resultSet1.getString("descrip"));
                m_bean.setRemain(resultSet1.getString("remaining_quantity"));
                m_bean.setBalance_qty(resultSet1.getString("quantity"));
                products.add(m_bean);
                ++i;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }

    public String insertMaterialDetails(MaterialReceivedModel mrm) throws SQLException {
        String response = "";
        try {
            ResultSet resultSet11;
            PreparedStatement preparedStatement11;
            String stringValue = "";
            String stringValue1 = "";
            int len = 0;
            PreparedStatement preparedStatement1 = this.conn.prepareStatement("select  max(SUBSTRING(mr_no,-4)) as myval1 from material_received  ");
            String mystr1 = "";
            int myval1 = 0;
            ResultSet resultSet1 = preparedStatement1.executeQuery();
            if (resultSet1.next()) {
                try {
                    mystr1 = resultSet1.getString("myval1");
                    myval1 = Integer.parseInt(mystr1);
                    ++myval1;
                }
                catch (Exception e) {
                    myval1 = 1;
                    mystr1 = "";
                }
            }
            int size = len + 1;
            stringValue = String.valueOf(myval1);
            stringValue = stringValue.length() == 1 ? "MR/000" + stringValue : (stringValue.length() == 2 ? "MR/00" + stringValue : (stringValue.length() == 3 ? "MR/0" + stringValue : "MR/" + stringValue));
            mrm.setMaterial_num(stringValue);
            int j = 0;
            PreparedStatement pst1 = this.conn.prepareStatement("insert into material_received(mr_no, customer_name, date, pono, customer_code, supplier) values(?,?,?,?,?,?)");
            pst1.setString(1, mrm.getMaterial_num());
            pst1.setString(2, mrm.getCustomer_name());
            pst1.setString(3, mrm.getDate());
            pst1.setString(4, mrm.getPono());
            pst1.setString(5, mrm.getCustomer_code());
            pst1.setString(6, mrm.getSupplier());
            j = pst1.executeUpdate();
            int k = 0;
            PreparedStatement pst2 = this.conn.prepareStatement("insert into material_rec_details(mr_no, pono, descrip, quantity, received_quantity) values(?,?,?,?,?)");
            try {
                int l = 0;
                while (l < mrm.getDescription().length) {
                    if (mrm.getDescription()[l] != "") {
                        pst2.setString(1, mrm.getMaterial_num());
                        pst2.setString(2, mrm.getPono());
                        pst2.setString(3, mrm.getDescription()[l]);
                        pst2.setString(4, mrm.getQuantity()[l]);
                        pst2.setString(5, mrm.getReceivedquantity()[l]);
                        k = pst2.executeUpdate();
                    }
                    ++l;
                }
            }
            catch (Exception l) {
                // empty catch block
            }
            try {
                int l = 0;
                while (l < mrm.getDescription().length) {
                    if (mrm.getDescription()[l] != "") {
                        PreparedStatement pst11;
                        PreparedStatement preparedStatement112 = this.conn.prepareStatement("select * from stock_details where description=?");
                        preparedStatement112.setString(1, String.valueOf(mrm.getDescription()[l]));
                        ResultSet resultSet112 = preparedStatement112.executeQuery();
                        if (resultSet112.next()) {
                            pst11 = this.conn.prepareStatement("Update stock_details set qty=qty+" + mrm.getReceivedquantity()[l] + " where description='" + mrm.getDescription()[l] + "' ");
                            k = pst11.executeUpdate();
                        } else {
                            pst11 = this.conn.prepareStatement("insert into stock_details(description, qty) values(?,?)");
                            pst11.setString(1, mrm.getDescription()[l]);
                            pst11.setString(2, mrm.getReceivedquantity()[l]);
                            k = pst11.executeUpdate();
                        }
                    }
                    ++l;
                }
            }
            catch (Exception l) {
                // empty catch block
            }
            boolean flag1 = true;
            try {
                int l = 0;
                while (l < mrm.getDescription().length) {
                    if (mrm.getDescription()[l] != "") {
                        preparedStatement11 = this.conn.prepareStatement("select * from purchase_order_details where descrip=? and pono='" + mrm.getPono() + "' ");
                        preparedStatement11.setString(1, String.valueOf(mrm.getDescription()[l]));
                        resultSet11 = preparedStatement11.executeQuery();
                        if (resultSet11.next()) {
                            PreparedStatement pst11 = this.conn.prepareStatement("Update purchase_order_details set remaining_quantity=remaining_quantity-" + mrm.getReceivedquantity()[l] + " where descrip='" + mrm.getDescription()[l] + "' and pono='" + mrm.getPono() + "'    ");
                            k = pst11.executeUpdate();
                        }
                    }
                    ++l;
                }
            }
            catch (Exception l) {
                // empty catch block
            }
            int l = 0;
            while (l < mrm.getDescription().length) {
                if (mrm.getDescription()[l] != "") {
                    preparedStatement11 = this.conn.prepareStatement("select * from purchase_order_details where descrip=? and pono='" + mrm.getPono() + "' ");
                    preparedStatement11.setString(1, String.valueOf(mrm.getDescription()[l]));
                    resultSet11 = preparedStatement11.executeQuery();
                    if (resultSet11.next()) {
                        String remain = resultSet11.getString("remaining_quantity");
                        double remain_qty = Double.parseDouble(remain);
                        if (remain_qty == 0.0) {
                            flag1 = false;
                        } else {
                            flag1 = true;
                            break;
                        }
                    }
                }
                ++l;
            }
            if (!flag1) {
                String q1 = "update material_received set material_received_status='1' where pono='" + mrm.getPono() + "'";
                PreparedStatement ps = this.conn.prepareStatement(q1);
                ps.executeUpdate();
            }
            response = "success";
        }
        catch (Exception e) {
            response = "fail";
        }
        return response;
    }

    public List<MaterialReceivedModel> taxInvoiceReport() {
        ArrayList<MaterialReceivedModel> list = new ArrayList<MaterialReceivedModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("select * from material_received group by pono");
            ResultSet rs = pst.executeQuery();
            System.out.println(pst);
            while (rs.next()) {
                System.out.println(String.valueOf(rs.getString("material_received_status")) + "   " + rs.getString("customer_code"));
                if (rs.getString("material_received_status") == null || !rs.getString("material_received_status").equals("1")) continue;
                MaterialReceivedModel model = new MaterialReceivedModel();
                model.setCustomer_code(rs.getString("customer_code"));
                model.setCustomer_name(rs.getString("customer_name"));
                model.setPono(rs.getString("pono"));
                model.setDate(rs.getString("date"));
                model.setSupplier(rs.getString("supplier"));
                PreparedStatement pst1 = this.conn.prepareStatement("select company_id from company_master where company_name ='" + rs.getString("supplier") + "'");
                ResultSet rs1 = pst1.executeQuery();
                System.out.println(pst1);
                while (rs1.next()) {
                    model.setSupplier_id(rs1.getString(1));
                }
                System.out.println(model);
                list.add(model);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println(list.size());
        return list;
    }

    public List<invoicebean> invoiceFormDetails(String pono) {
        ArrayList<invoicebean> products = new ArrayList<invoicebean>();
        try {
            PreparedStatement preparedStatement1 = this.conn.prepareStatement("select * from material_rec_details where pono=?");
            preparedStatement1.setString(1, pono);
            ResultSet resultSet1 = preparedStatement1.executeQuery();
            System.out.println(preparedStatement1);
            double total = 0.0;
            while (resultSet1.next()) {
                invoicebean ibean = new invoicebean();
                ibean.setDescription(resultSet1.getString("descrip"));
                ibean.setQuantity(resultSet1.getString("received_quantity"));
                PreparedStatement preparedStatement2 = this.conn.prepareStatement("select * from item_master where item_name='" + ibean.getDescription() + "'");
                ResultSet resultSet2 = preparedStatement2.executeQuery();
                while (resultSet2.next()) {
                    ibean.setRate(resultSet2.getString("sale_price"));
                    ibean.setHsn(resultSet2.getString("hsn_code"));
                    int crate = Integer.parseInt(resultSet2.getString("tax_per")) / 2;
                    int srate = Integer.parseInt(resultSet2.getString("tax_per")) / 2;
                    ibean.setCrate(String.valueOf(crate));
                    ibean.setSrate(String.valueOf(srate));
                    double cgst = 0.0;
                    double sgst = 0.0;
                    double amount = Integer.parseInt(ibean.getQuantity()) * Integer.parseInt(ibean.getRate());
                    ibean.setAmount(String.valueOf(amount));
                    double cgstamt = amount * (double)crate / 100.0;
                    double sgstamt = amount * (double)srate / 100.0;
                    ibean.setCgstamt(String.valueOf(cgstamt));
                    ibean.setSgstamt(String.valueOf(sgstamt));
                    ibean.setCgst(String.valueOf(cgst += cgstamt));
                    ibean.setSgst(String.valueOf(sgst += sgstamt));
                    double netamt = amount + cgstamt + sgstamt;
                    ibean.setNet_amount(String.valueOf(netamt));
                    double tot_tax_amt = cgstamt + sgstamt;
                    ibean.setTot_tax_amt(String.valueOf(tot_tax_amt));
                    ibean.setTotal(String.valueOf(total += netamt));
                }
                System.out.println("Total--" + total);
                products.add(ibean);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }
}

