/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.CustomerPaymentModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerPaymentDAO {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insert_payment_details(CustomerPaymentModel customerPaymentModel) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("INSERT INTO customer_payment(customer_paymnet_status,customer_name) VALUES (?,?)");
            pst.setString(1, customerPaymentModel.getPayment_status());
            pst.setString(2, customerPaymentModel.getCustomer_name());
            i = pst.executeUpdate();
            if (i > 0) {
                System.out.println("inserted Successfully");
                System.out.println("cust:" + customerPaymentModel.getCustomer_name());
                PreparedStatement pst1 = this.conn.prepareStatement("SELECT MAX(lead_id) FROM lead_deatils WHERE lead_deatils.customer_name='" + customerPaymentModel.getCustomer_name() + "'");
                ResultSet rs = pst1.executeQuery();
                if (rs.next()) {
                    System.out.println("jhgdkjhfkjdfhljk:" + rs.getString(1));
                    int lead_id = Integer.parseInt(rs.getString(1));
                    PreparedStatement pst2 = this.conn.prepareStatement("UPDATE `status_master` SET `custpaymt`='YES' WHERE status_master.lead_id=" + lead_id);
                    i = pst2.executeUpdate();
                    if (i > 0) {
                        System.out.println("Updated SuccessFully...!!!");
                    }
                }
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
}

