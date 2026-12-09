/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.CityModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RouteMasterDao {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insert_route_Details(CityModel citymodel) {
        int i;
        block3: {
            i = 0;
            PreparedStatement psac = this.conn.prepareStatement("select * from route_master where route = '" + citymodel.getRoute() + "'");
            ResultSet rsac = psac.executeQuery();
            if (!rsac.next()) break block3;
            return -1;
        }
        try {
            PreparedStatement pst = this.conn.prepareStatement("insert into `route_master` (`route`) values(?)");
            pst.setString(1, citymodel.getRoute());
            i = pst.executeUpdate();
            System.out.println("i:" + i + "pst:" + pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public int update_route_details(CityModel citymodel, String update_route) {
        int i = 0;
        int route_id = Integer.parseInt(update_route);
        try {
            PreparedStatement pst = this.conn.prepareStatement("UPDATE `route_master` SET `route`=? WHERE `id`=?");
            pst.setString(1, citymodel.getRoute());
            pst.setInt(2, route_id);
            i = pst.executeUpdate();
            System.out.println(pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }
}

