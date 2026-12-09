/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.AboutWaterATMModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AboutWaterATMDAO {
    DBConnection connection = new DBConnection();

    public int insert_aboutWaterATM(AboutWaterATMModel aboutWaterATM) {
        int i = 0;
        int max_count = 0;
        try {
            Connection conn = this.connection.getConnection();
            PreparedStatement pst = conn.prepareStatement("INSERT INTO `about_water_atm_master`(`name_of_index`) VALUES (?)");
            pst.setString(1, aboutWaterATM.getName_of_index());
            i = pst.executeUpdate();
            if (i > 0) {
                System.out.println("inserted...!!!");
                PreparedStatement pst1 = conn.prepareStatement("SELECT MAX(about_water_atm_master.water_atm_id) FROM about_water_atm_master");
                ResultSet rs = pst1.executeQuery();
                if (rs.next()) {
                    max_count = Integer.parseInt(rs.getString(1));
                    int j = 0;
                    while (j < aboutWaterATM.getLabelname().length) {
                        PreparedStatement pst11 = conn.prepareStatement("INSERT INTO `water_atm_details1`(`label_name`, `details`, `water_atm_id`) VALUES (?,?,?)");
                        pst11.setString(1, aboutWaterATM.getLabelname()[j]);
                        pst11.setString(2, aboutWaterATM.getDetails()[j]);
                        pst11.setInt(3, max_count);
                        i = pst11.executeUpdate();
                        ++j;
                    }
                    int k = 0;
                    while (k < aboutWaterATM.getFeatures().length) {
                        PreparedStatement pst111 = conn.prepareStatement("INSERT INTO `water_atm_features`(`features`, `water_atm_id`) VALUES (?,?)");
                        pst111.setString(1, aboutWaterATM.getFeatures()[k]);
                        pst111.setInt(2, max_count);
                        i = pst111.executeUpdate();
                        ++k;
                    }
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
}

