/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.LPCReportsModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LPCReportsDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public List<LPCReportsModel> fetchLPCReportsDetails(LPCReportsModel lpcReporst) {
        ArrayList<LPCReportsModel> list = new ArrayList<LPCReportsModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `lpc_id`, `quotation_name` FROM `lpc_config_master`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                LPCReportsModel lpcreports = new LPCReportsModel();
                lpcreports.setLpc_id(rs.getInt(1));
                lpcreports.setQuotation_name(rs.getString(2));
                list.add(lpcreports);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

