/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.DesignationModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DesignationMasterDao {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insert_designation_Details(DesignationModel designationmodel) {
        int i;
        block3: {
            i = 0;
            PreparedStatement ps = this.conn.prepareStatement("select * from designation where designation_name = '" + designationmodel.getDesignation_name() + "'");
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) break block3;
            return -1;
        }
        try {
            PreparedStatement pst = this.conn.prepareStatement("insert into `designation` (`designation_name`, `remark`) values(?, ?)");
            pst.setString(1, designationmodel.getDesignation_name());
            pst.setString(2, designationmodel.getRemark());
            i = pst.executeUpdate();
            System.out.println("i:" + i + "pst:" + pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<DesignationModel> fetchDesigantionMasterDetails() {
        ArrayList<DesignationModel> list = new ArrayList<DesignationModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `id`, `designation_name`, `remark` FROM `designation`");
            ResultSet rs = pst.executeQuery();
            System.out.println("1...." + pst);
            while (rs.next()) {
                DesignationModel designationModel = new DesignationModel();
                designationModel.setDesignation_id(rs.getString(1));
                designationModel.setDesignation_name(rs.getString(2));
                designationModel.setRemark(rs.getString(3));
                list.add(designationModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<DesignationModel> fetchForUpdateDesignationDetailss(String designation_id) {
        ArrayList<DesignationModel> list = new ArrayList<DesignationModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `id`, `designation_name`, `remark` from designation WHERE id='" + designation_id + "'");
            ResultSet rs = pst.executeQuery();
            System.out.println("pst ---- " + pst);
            while (rs.next()) {
                DesignationModel designationModel = new DesignationModel();
                designationModel.setDesignation_id(rs.getString(1));
                designationModel.setDesignation_name(rs.getString(2));
                designationModel.setRemark(rs.getString(3));
                list.add(designationModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int update_designation_details(DesignationModel designationmodel, String update_designation) {
        int i = 0;
        int designation_id = Integer.parseInt(update_designation);
        try {
            PreparedStatement pst = this.conn.prepareStatement("UPDATE `designation` SET `designation_name`=?, `remark`=? WHERE `id`=?");
            pst.setString(1, designationmodel.getDesignation_name());
            pst.setString(2, designationmodel.getRemark());
            pst.setInt(3, designation_id);
            i = pst.executeUpdate();
            System.out.println(pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public int deleteDesignation_master(String delete_designation_id) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("DELETE FROM `designation` WHERE id=" + delete_designation_id);
            i = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
}

