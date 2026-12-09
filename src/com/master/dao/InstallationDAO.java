/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.InstallationModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class InstallationDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insert_installation_details(InstallationModel installatiomn) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("INSERT INTO installation_details(installation_status,customer_name) VALUES (?,?)");
            pst.setString(1, installatiomn.getInstallation_status());
            pst.setString(2, installatiomn.getCustomer_name());
            i = pst.executeUpdate();
            if (i > 0) {
                int lead_id;
                PreparedStatement pst2;
                System.out.println("inserted Succesfully");
                PreparedStatement pst1 = this.conn.prepareStatement("SELECT MAX(lead_id) FROM lead_deatils WHERE lead_deatils.customer_name='" + installatiomn.getCustomer_name() + "'");
                ResultSet rs = pst1.executeQuery();
                if (rs.next() && (i = (pst2 = this.conn.prepareStatement("UPDATE `status_master` SET `installation`='YES' WHERE status_master.lead_id=" + (lead_id = Integer.parseInt(rs.getString(1))))).executeUpdate()) > 0) {
                    System.out.println("Updated SuccessFully...!!!");
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
}

