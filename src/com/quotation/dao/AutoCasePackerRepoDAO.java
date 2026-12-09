/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.AutoCasePackerRepoModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AutoCasePackerRepoDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public List<AutoCasePackerRepoModel> fetchAutocasePackerreports() {
        ArrayList<AutoCasePackerRepoModel> list = new ArrayList<AutoCasePackerRepoModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `autocase_packer_id`,`quotation_name` FROM `autocase_packer_config_master`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                AutoCasePackerRepoModel autocasePacker = new AutoCasePackerRepoModel();
                autocasePacker.setAutocasepacker_id(rs.getInt(1));
                autocasePacker.setQuotation_name(rs.getString(2));
                list.add(autocasePacker);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

