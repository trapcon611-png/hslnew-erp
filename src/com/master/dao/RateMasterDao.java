/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.RateMasterModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RateMasterDao {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public List<RateMasterModel> fetchRateMasterDetails(RateMasterModel rate_modal) {
        ArrayList<RateMasterModel> list = new ArrayList<RateMasterModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT * from rate_master ");
            ResultSet rs = pst.executeQuery();
            System.out.println("pst ---- " + pst);
            while (rs.next()) {
                RateMasterModel rateMasterModel = new RateMasterModel();
                rateMasterModel.setCustomer(rs.getString(1));
                rateMasterModel.setType(rs.getString(2));
                rateMasterModel.setRateid(rs.getInt(4));
                list.add(rateMasterModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<RateMasterModel> fetchCityMasterDetails() {
        ArrayList<RateMasterModel> list = new ArrayList<RateMasterModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT * from vehicle_type_master ");
            ResultSet rs = pst.executeQuery();
            System.out.println("pst ---- " + pst);
            while (rs.next()) {
                RateMasterModel rateMasterModel = new RateMasterModel();
                rateMasterModel.setType(rs.getString("model"));
                list.add(rateMasterModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

