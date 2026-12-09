/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.pwpcReportsModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class pwpcReportsDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public List<pwpcReportsModel> fetchPWPCReports(pwpcReportsModel pwpc) {
        ArrayList<pwpcReportsModel> pwpc1 = new ArrayList<pwpcReportsModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `pwpc_id`,`quotation_name` FROM `product_wise_prod_cost_config_master`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                pwpcReportsModel pwpc11 = new pwpcReportsModel();
                pwpc11.setPwpc_id(rs.getInt(1));
                pwpc11.setQuotation_name(rs.getString(2));
                pwpc1.add(pwpc11);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return pwpc1;
    }
}

