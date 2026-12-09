/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.QuotationNameModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuotationNameDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();
    int i = 0;

    public int saveQuotationName(QuotationNameModel quotationNameModel) {
        try {
            PreparedStatement pst = this.conn.prepareStatement("INSERT INTO `quotation_name_master`(`quotation_name`) VALUES (?)");
            pst.setString(1, quotationNameModel.getQuotation_name());
            this.i = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return this.i;
    }

    public List<QuotationNameModel> fetchQuotationNameReports(QuotationNameModel quotationNameModel) {
        ArrayList<QuotationNameModel> list = new ArrayList<QuotationNameModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `quotation_id`, `quotation_name` FROM `quotation_name_master`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                QuotationNameModel quotationname = new QuotationNameModel();
                quotationname.setQuotation_id(rs.getInt(1));
                quotationname.setQuotation_name(rs.getString(2));
                list.add(quotationname);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

