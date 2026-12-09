/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.FlowChartsReportsModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FlowChartsReportsDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public List<FlowChartsReportsModel> fetchFlowchartsReports(List<FlowChartsReportsModel> flowcharts) {
        ArrayList<FlowChartsReportsModel> list = new ArrayList<FlowChartsReportsModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `flow_chart_id`,`quotation_name` FROM `flow_chart_config`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                FlowChartsReportsModel flow = new FlowChartsReportsModel();
                flow.setFlowchart_id(rs.getInt(1));
                flow.setQuotation_name(rs.getString(2));
                list.add(flow);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

