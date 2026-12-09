/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.BankMasterModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BankMasterDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insert_bank_details(BankMasterModel bankmastermodel) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("INSERT INTO `bank_master`(`bank_name`, `branch_name`, `status`) VALUES (?,?,?)");
            pst.setString(1, bankmastermodel.getBank_name());
            pst.setString(2, bankmastermodel.getBranch_name());
            pst.setInt(3, bankmastermodel.getBank_id());
            i = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<BankMasterModel> fetchBankMaster(BankMasterModel bankmastermodel) {
        ArrayList<BankMasterModel> list = new ArrayList<BankMasterModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `bank_id`, `bank_name`, `branch_name` FROM `bank_master` WHERE 1");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                BankMasterModel bankmodel = new BankMasterModel();
                bankmodel.setBank_id(rs.getInt(1));
                bankmodel.setBank_name(rs.getString(2));
                bankmodel.setBranch_name(rs.getString(3));
                list.add(bankmodel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

