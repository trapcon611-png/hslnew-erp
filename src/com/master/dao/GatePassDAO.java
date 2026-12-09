/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.GatePassModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GatePassDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insertGatePassMaster(GatePassModel gatepassmodel) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("INSERT INTO `gate_pass_master`(`lead_no`, `date`, `gp_no`, `customer_name`, `issue_emp`) VALUES (?,?,?,?,?)");
            pst.setString(1, gatepassmodel.getLead_no());
            pst.setString(2, gatepassmodel.getReqDate());
            pst.setString(3, gatepassmodel.getGpno());
            pst.setString(4, gatepassmodel.getCustomer_name());
            pst.setString(5, gatepassmodel.getIssue());
            i = pst.executeUpdate();
            PreparedStatement pst1 = this.conn.prepareStatement("SELECT MAX(gate_pass_master.gp_id) as maxGPId FROM gate_pass_master");
            ResultSet rs = pst1.executeQuery();
            String max_count_gp_id = rs.getString(1);
            int j = 0;
            while (i < gatepassmodel.getSpecifications().length) {
                PreparedStatement pst2 = this.conn.prepareStatement("INSERT INTO `gate_pass_details`(`gate_pass_master_id`, `specification`, `quantity`) VALUES (?,?,?)");
                pst2.setString(1, max_count_gp_id);
                pst2.setString(2, gatepassmodel.getSpecifications()[j]);
                pst2.setString(4, gatepassmodel.getQuantity()[j]);
                i = pst2.executeUpdate();
                ++j;
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
}

