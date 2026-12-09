/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.quotation.model.TermsConditionsReportsModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TermsConditionsReportsDAO {
    DBConnection connection = new DBConnection();

    public List<TermsConditionsReportsModel> fetchTermsConditionsDetails(TermsConditionsReportsModel termsConditions) {
        ArrayList<TermsConditionsReportsModel> list = new ArrayList<TermsConditionsReportsModel>();
        Connection conn = this.connection.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement("SELECT `terms_cond_id`,`quotation_name` FROM `terms_conditions_config_master`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                TermsConditionsReportsModel termsConditions1 = new TermsConditionsReportsModel();
                termsConditions1.setTerms_conditions_id(rs.getInt(1));
                termsConditions1.setQuotation_name(rs.getString(2));
                list.add(termsConditions1);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

