/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.ResourceMasterModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ResourceMasterDAO {
    public int insert_resource_master(ResourceMasterModel resource) {
        int i = 0;
        DBConnection connection = new DBConnection();
        Connection conn = connection.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement("INSERT INTO `resource_master`(`resource_name`) VALUES (?)");
            pst.setString(1, resource.getResource_name());
            i = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
}

