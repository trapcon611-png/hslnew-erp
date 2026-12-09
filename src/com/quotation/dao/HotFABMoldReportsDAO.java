/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.HOTFABMoldReportsModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HotFABMoldReportsDAO {
    DBConnection connection = new DBConnection();

    public List<HOTFABMoldReportsModel> fetchHotFabMoldingDetails(HOTFABMoldReportsModel hotfab) {
        ArrayList<HOTFABMoldReportsModel> list = new ArrayList<HOTFABMoldReportsModel>();
        Connection conn = this.connection.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement("SELECT `hotfabmoldingmc_id`,`quotation_name` FROM `hotfabmold_config_master`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                HOTFABMoldReportsModel hotfabmolding = new HOTFABMoldReportsModel();
                hotfabmolding.setHtfab_moldingId(rs.getInt(1));
                hotfabmolding.setQuotation_name(rs.getString(2));
                list.add(hotfabmolding);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

