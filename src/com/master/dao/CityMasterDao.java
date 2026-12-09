/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.CityModel;
import com.master.model.RateMasterModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CityMasterDao {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public int insert_city_Details(CityModel citymodel) {
        int i;
        block3: {
            i = 0;
            PreparedStatement psac = this.conn.prepareStatement("select * from city_master where city_name = '" + citymodel.getCity_name() + "'");
            ResultSet rsac = psac.executeQuery();
            if (!rsac.next()) break block3;
            return -1;
        }
        try {
            PreparedStatement pst = this.conn.prepareStatement("insert into `city_master` (`city_name`,  `state_name`) values(?,?)");
            pst.setString(1, citymodel.getCity_name());
            pst.setString(2, citymodel.getState_name());
            i = pst.executeUpdate();
            System.out.println("i:" + i + "pst:" + pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<CityModel> fetchCityMasterDetails(CityModel city_model) {
        ArrayList<CityModel> list = new ArrayList<CityModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `id`, `city_name`, `state_name` FROM `city_master`");
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                CityModel cityModel = new CityModel();
                cityModel.setCity_id(rs.getString(1));
                cityModel.setCity_name(rs.getString(2));
                cityModel.setState_name(rs.getString(3));
                list.add(cityModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<CityModel> fetchRouteMasterDetails(CityModel city_modal) {
        ArrayList<CityModel> list = new ArrayList<CityModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `route`, `id` FROM `route_master`");
            ResultSet rs = pst.executeQuery();
            System.out.println("1...." + pst);
            while (rs.next()) {
                CityModel cityModel = new CityModel();
                cityModel.setRoute(rs.getString(1));
                cityModel.setRoute_id(rs.getString(2));
                list.add(cityModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<CityModel> fetchResourceMasterDetails(CityModel city_modal) {
        ArrayList<CityModel> list = new ArrayList<CityModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `route`, `id` FROM `resource_master`");
            ResultSet rs = pst.executeQuery();
            System.out.println("1...." + pst);
            while (rs.next()) {
                CityModel cityModel = new CityModel();
                cityModel.setRoute(rs.getString(1));
                cityModel.setRoute_id(rs.getString(2));
                list.add(cityModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<CityModel> fetchForUpdateCityDetailss(CityModel city_modal, String city_id) {
        ArrayList<CityModel> list = new ArrayList<CityModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `id`, `city_name`, `state_name` from city_master WHERE id='" + city_id + "'");
            ResultSet rs = pst.executeQuery();
            System.out.println("pst ---- " + pst);
            while (rs.next()) {
                CityModel cityModel = new CityModel();
                cityModel.setCity_id(rs.getString(1));
                cityModel.setCity_name(rs.getString(2));
                cityModel.setState_name(rs.getString(3));
                list.add(cityModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int deleteCity_master(CityModel city_modal, String delete_city_id) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("DELETE FROM `city_master` WHERE id=" + delete_city_id);
            i = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<CityModel> fetchForUpdateRouteDetailss(CityModel city_modal, String route_id) {
        ArrayList<CityModel> list = new ArrayList<CityModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT `id`, `route` from route_master WHERE id='" + route_id + "'");
            ResultSet rs = pst.executeQuery();
            System.out.println("pst ---- " + pst);
            while (rs.next()) {
                CityModel cityModel = new CityModel();
                cityModel.setRoute_id(rs.getString(1));
                cityModel.setRoute(rs.getString(2));
                list.add(cityModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int deleteRoute_master(CityModel city_modal, String delete_route_id) {
        int i = 0;
        try {
            PreparedStatement pst = this.conn.prepareStatement("DELETE FROM `route_master` WHERE id=" + delete_route_id);
            i = pst.executeUpdate();
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public int update_city_details(CityModel city_modal, String update_city) {
        int i = 0;
        int city_id = Integer.parseInt(update_city);
        try {
            PreparedStatement pst = this.conn.prepareStatement("UPDATE `city_master` SET `city_name`=?,`state_name`=? WHERE `id`=?");
            pst.setString(1, city_modal.getCity_name());
            pst.setString(2, city_modal.getState_name());
            pst.setInt(3, city_id);
            i = pst.executeUpdate();
            System.out.println(pst);
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return i;
    }

    public List<RateMasterModel> fetchRateMasterDetails(RateMasterModel rate_modal) {
        ArrayList<RateMasterModel> list = new ArrayList<RateMasterModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("SELECT * from rate_master ");
            ResultSet rs = pst.executeQuery();
            System.out.println("pst ---- " + pst);
            while (rs.next()) {
                RateMasterModel rateMasterModel = new RateMasterModel();
                rateMasterModel.setCustomer(rs.getString(1));
                rateMasterModel.setType(rs.getString(2));
                rateMasterModel.setPurchaserate(rs.getString(3));
                rateMasterModel.setSalerate(rs.getString(4));
                list.add(rateMasterModel);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

