/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.FABLabelingMCModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FABLAbelingMCDAO {
    DBConnection connection = new DBConnection();

    public List<FABLabelingMCModel> fetchFABLabelingmcDetails(FABLabelingMCModel fablabelingmc) {
        ArrayList<FABLabelingMCModel> list = new ArrayList<FABLabelingMCModel>();
        Connection conn = this.connection.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement("SELECT `fab_labeling_id`,`quotation_name` FROM `fab_labeling_mc_config_001`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                FABLabelingMCModel fablabeling = new FABLabelingMCModel();
                fablabeling.setLabeling_id(rs.getInt(1));
                fablabeling.setQuotation_name(rs.getString(2));
                list.add(fablabeling);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

