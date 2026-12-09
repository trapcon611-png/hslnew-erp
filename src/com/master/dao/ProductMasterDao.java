/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.ProductModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductMasterDao {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insert_product_Details(ProductModel productmodel) {
        int i;
        block3: {
            i = 0;
            PreparedStatement psac = this.conn.prepareStatement("select * from product_master where product_name = '" + productmodel.getProduct_name() + "'");
            ResultSet rsac = psac.executeQuery();
            if (!rsac.next()) break block3;
            return -1;
        }
        try {
            PreparedStatement pst = this.conn.prepareStatement("insert into `product_master` (`product_name`, `remark`, `hsn_code`, `tax_per`) values(?, ?, ?, ?)");
            pst.setString(1, productmodel.getProduct_name());
            pst.setString(2, productmodel.getRemark());
            pst.setString(3, productmodel.getHsn_code());
            pst.setString(4, productmodel.getTax_percentage());
            i = pst.executeUpdate();
            System.out.println("i:" + i + "pst:" + pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<ProductModel> fetchProductMasterDetails() {
        ArrayList<ProductModel> list = new ArrayList<ProductModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `id`, `product_name`, `remark`, `hsn_code`, `tax_per` FROM `product_master`");
            ResultSet rs = pst.executeQuery();
            System.out.println("1...." + pst);
            while (rs.next()) {
                ProductModel productModel = new ProductModel();
                productModel.setProduct_id(rs.getString(1));
                productModel.setProduct_name(rs.getString(2));
                productModel.setRemark(rs.getString(3));
                productModel.setHsn_code(rs.getString(4));
                productModel.setTax_percentage(rs.getString(5));
                list.add(productModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int deleteProduct_master(ProductModel product_model, String delete_product_id) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("DELETE FROM `product_master` WHERE id=" + delete_product_id);
            i = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<ProductModel> fetchForUpdateProductDetailss(ProductModel product_model, String product_id) {
        ArrayList<ProductModel> list = new ArrayList<ProductModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `id`, `product_name`, `remark`, `hsn_code`, `tax_per` from product_master WHERE id='" + product_id + "'");
            ResultSet rs = pst.executeQuery();
            System.out.println("pst ---- " + pst);
            while (rs.next()) {
                ProductModel productModel = new ProductModel();
                productModel.setProduct_id(rs.getString(1));
                productModel.setProduct_name(rs.getString(2));
                productModel.setRemark(rs.getString(3));
                productModel.setHsn_code(rs.getString(4));
                productModel.setTax_percentage(rs.getString(5));
                list.add(productModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int update_product_details(ProductModel productmodel, String update_product) {
        int i = 0;
        int product_id = Integer.parseInt(update_product);
        try {
            PreparedStatement pst = this.conn.prepareStatement("UPDATE `product_master` SET `product_name`=?, `remark`=?, `hsn_code`=?, `tax_per`=? WHERE `id`=?");
            pst.setString(1, productmodel.getProduct_name());
            pst.setString(2, productmodel.getRemark());
            pst.setString(3, productmodel.getHsn_code());
            pst.setString(4, productmodel.getTax_percentage());
            pst.setInt(5, product_id);
            i = pst.executeUpdate();
            System.out.println(pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public int insert_expense_Details(ProductModel productmodel) {
        int i;
        block3: {
            i = 0;
            PreparedStatement ps = this.conn.prepareStatement("select * from exp_part_master where name = '" + productmodel.getExp_parti() + "'");
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) break block3;
            return -1;
        }
        try {
            PreparedStatement pst = this.conn.prepareStatement("insert into `exp_part_master` (`name`, `remark`) values(?, ?)");
            pst.setString(1, productmodel.getExp_parti());
            pst.setString(2, productmodel.getRemark());
            i = pst.executeUpdate();
            System.out.println("i:" + i + "pst:" + pst);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<ProductModel> fetchExpenseMasterDetails() {
        ArrayList<ProductModel> list = new ArrayList<ProductModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `id`, `name`, `remark` FROM `exp_part_master`");
            ResultSet rs = pst.executeQuery();
            System.out.println("1...." + pst);
            while (rs.next()) {
                ProductModel productModel = new ProductModel();
                productModel.setExpense_id(rs.getString(1));
                productModel.setExp_parti(rs.getString(2));
                productModel.setRemark(rs.getString(3));
                list.add(productModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<ProductModel> fetchForUpdateExpenseDetailss(String expense_id) {
        ArrayList<ProductModel> list = new ArrayList<ProductModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `id`, `name`, `remark` from exp_part_master WHERE id='" + expense_id + "'");
            ResultSet rs = pst.executeQuery();
            System.out.println("pst ---- " + pst);
            while (rs.next()) {
                ProductModel productModel = new ProductModel();
                productModel.setExpense_id(rs.getString(1));
                productModel.setExp_parti(rs.getString(2));
                productModel.setRemark(rs.getString(3));
                list.add(productModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int update_expense_details(ProductModel productmodel, String update_expense) {
        int i = 0;
        int expense_id = Integer.parseInt(update_expense);
        try {
            PreparedStatement pst = this.conn.prepareStatement("UPDATE `exp_part_master` SET `name`=?, `remark`=? WHERE `id`=?");
            pst.setString(1, productmodel.getExp_parti());
            pst.setString(2, productmodel.getRemark());
            pst.setInt(3, expense_id);
            i = pst.executeUpdate();
            System.out.println(pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public int deleteExpense_master(ProductModel product_model, String delete_expense_id) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("DELETE FROM `exp_part_master` WHERE id=" + delete_expense_id);
            i = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
}

