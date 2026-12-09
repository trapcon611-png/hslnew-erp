/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.FABRFCReportsModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FABRFCReportsDAO {
    DBConnection connection = new DBConnection();

    public List<FABRFCReportsModel> fetchFABRFCReports(FABRFCReportsModel fabrfc) {
        ArrayList<FABRFCReportsModel> list = new ArrayList<FABRFCReportsModel>();
        Connection conn = this.connection.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement("SELECT `fab_rins_fill_cap_maid`, `quotation_name` FROM `fab_rfc_master`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                FABRFCReportsModel fabrfc1 = new FABRFCReportsModel();
                fabrfc1.setFabrfc_id(rs.getInt(1));
                fabrfc1.setQuotation_name(rs.getString(2));
                list.add(fabrfc1);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

