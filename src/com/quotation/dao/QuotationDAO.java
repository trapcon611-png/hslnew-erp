/*
 * Decompiled with CFR 0.152.
 */
package com.quotation.dao;

import com.DB.DBConnection;
import com.master.model.QuotationModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class QuotationDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insert_quotation_details(QuotationModel quotation) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("INSERT INTO quotation_master(customer_name,quotation_status) VALUES (?,?)");
            pst.setString(1, quotation.getQuotation_status());
            pst.setString(2, quotation.getCustomer_name());
            i = pst.executeUpdate();
            if (i > 0) {
                int lead_id;
                PreparedStatement pst2;
                System.out.println("inserted successFully");
                PreparedStatement pst1 = this.conn.prepareStatement("SELECT MAX(lead_id) FROM lead_deatils WHERE lead_deatils.customer_name='" + quotation.getCustomer_name() + "' ");
                ResultSet rs = pst1.executeQuery();
                if (rs.next() && (i = (pst2 = this.conn.prepareStatement("UPDATE `status_master` SET `quotation`='YES' WHERE status_master.lead_id=" + (lead_id = Integer.parseInt(rs.getString(1))))).executeUpdate()) > 0) {
                    System.out.println("Updated SuccessFully...!!!");
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<QuotationModel> fetchQuotationPages(QuotationModel quotationmodel) {
        ArrayList<QuotationModel> list = new ArrayList<QuotationModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `page_id`, `index_name` FROM `quotation_pages`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                QuotationModel quotationmodel1 = new QuotationModel();
                quotationmodel1.setQuotationPages_id(rs.getInt(1));
                quotationmodel1.setName_of_index(rs.getString(2));
                list.add(quotationmodel1);
                System.out.println("list:" + rs.getInt(1));
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

