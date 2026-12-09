/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.FlowChartModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FlowChartDAO {
    DBConnection connection = new DBConnection();

    public int insert_flowChart_details(FlowChartModel flowChart) {
        int i = 0;
        try {
            Connection conn = this.connection.getConnection();
            PreparedStatement pst = conn.prepareStatement("INSERT INTO `flow_chart_config`(`name_of_index`, `image`, `quotation_name`) VALUES (?,?,?)");
            pst.setString(1, flowChart.getName_of_index());
            pst.setString(2, flowChart.getImage());
            pst.setString(3, flowChart.getQuotation_name());
            i = pst.executeUpdate();
            if (i > 0) {
                System.out.println("inserted...!!!");
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
}

