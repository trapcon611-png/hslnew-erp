/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.LabChemMicroBioReportsModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LabChemMicroBioREportsDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public List<LabChemMicroBioReportsModel> fetchLabChemicalMicrobiology(LabChemMicroBioReportsModel lab) {
        ArrayList<LabChemMicroBioReportsModel> list = new ArrayList<LabChemMicroBioReportsModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `lab_id`,`quotation_name` FROM `lab_chem_micro_config_master`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                LabChemMicroBioReportsModel labReports = new LabChemMicroBioReportsModel();
                labReports.setLab_id(rs.getInt(1));
                labReports.setQuotation_name(rs.getString(2));
                list.add(labReports);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

