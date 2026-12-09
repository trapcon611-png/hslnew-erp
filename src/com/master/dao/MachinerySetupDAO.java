/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.MachinerySetupModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MachinerySetupDAO {
    List<String> list_of_machinery_setup = new ArrayList<String>();

    public int insert_machinery_details(MachinerySetupModel machinery_setup) {
        int status = 0;
        String status1 = "";
        String lm_id = "";
        try {
            DBConnection conn = new DBConnection();
            Connection connection = conn.getConnection();
            PreparedStatement pst = connection.prepareStatement("INSERT INTO `list_of_machinery`(`name_of_index`) VALUES (?)");
            pst.setString(1, machinery_setup.getName_of_index());
            status = pst.executeUpdate();
            if (status > 0) {
                System.out.println("hiiii");
                PreparedStatement pst1 = connection.prepareStatement("SELECT MAX(list_of_machinery.lm_id) FROM list_of_machinery ");
                ResultSet rs = pst1.executeQuery();
                while (rs.next()) {
                    lm_id = rs.getString(1);
                }
                int list_of_machinery_id = Integer.parseInt(lm_id);
                System.out.println("lm_id:" + list_of_machinery_id);
                int i = 0;
                while (i < machinery_setup.getMachinery_setup().length) {
                    PreparedStatement pst11 = connection.prepareStatement("INSERT INTO `machinery_and_setup_details`(`lm_id`, `machinery_name_and_setup`) VALUES (?,?)");
                    pst11.setInt(1, list_of_machinery_id);
                    pst11.setString(2, machinery_setup.getMachinery_setup()[i]);
                    status = pst11.executeUpdate();
                    ++i;
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return status;
    }

    public List<MachinerySetupModel> fetchnameOfIndex(MachinerySetupModel machinery_setup_model) {
        ArrayList<MachinerySetupModel> list = new ArrayList<MachinerySetupModel>();
        int machinery = 0;
        try {
            DBConnection conn = new DBConnection();
            Connection connection = conn.getConnection();
            PreparedStatement pst = connection.prepareStatement("SELECT list_of_machinery.lm_id,list_of_machinery.name_of_index FROM list_of_machinery ");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                machinery = rs.getInt(1);
                MachinerySetupModel machinery_setup = new MachinerySetupModel();
                machinery_setup.setMachinery_id(rs.getString(1));
                machinery_setup.setName_of_index(rs.getString(2));
                list.add(machinery_setup);
                System.out.println("Machinery_id:" + machinery);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

