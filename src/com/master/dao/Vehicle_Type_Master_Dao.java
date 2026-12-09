/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.login.loginModel.userinfo;
import com.master.model.TransportBean;
import com.master.util.SystemDateTime;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

public class Vehicle_Type_Master_Dao {
    static DBConnection connection = new DBConnection();

    public String insertVehicleTypeMaster(TransportBean bin, userinfo bean) throws SQLException, ParseException {
        String response;
        block6: {
            Connection conn = connection.getConnection();
            response = "";
            try {
                PreparedStatement pst = conn.prepareStatement("select *  from vehicle_type_master where model=? ");
                pst.setString(1, bin.getModel());
                ResultSet resultSet1 = pst.executeQuery();
                if (resultSet1.next()) {
                    response = "Already";
                    break block6;
                }
                String pref = "VECL";
                PreparedStatement preparedStatement11 = conn.prepareStatement("select  max(SUBSTRING(vehicle_id,-5)) as myval1 from vehicle_type_master  ");
                String mystr1 = "";
                int myval1 = 0;
                String stringValue1 = "1";
                ResultSet resultSet11 = preparedStatement11.executeQuery();
                if (resultSet11.next()) {
                    try {
                        mystr1 = resultSet11.getString("myval1");
                        myval1 = Integer.parseInt(mystr1);
                        ++myval1;
                    }
                    catch (Exception e) {
                        myval1 = 1;
                        mystr1 = "";
                    }
                }
                stringValue1 = mystr1.equals("") ? String.valueOf(pref) + "/0000" + stringValue1 : (String.valueOf(myval1).length() == 1 ? String.valueOf(pref) + "/0000" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 2 ? String.valueOf(pref) + "/000" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 3 ? String.valueOf(pref) + "/00" + String.valueOf(myval1) : (String.valueOf(myval1).length() == 4 ? String.valueOf(pref) + "/0" + String.valueOf(myval1) : String.valueOf(pref) + "/" + String.valueOf(myval1)))));
                bin.setVehicle_id(stringValue1);
                PreparedStatement pst2 = conn.prepareStatement("insert into vehicle_type_master(vehicle_id,model,size,no_of_bag,no_of_box,username,datetime,halt_charge) values(?,?,?,?,?,?,?,?) ");
                pst2.setString(1, bin.getVehicle_id());
                pst2.setString(2, bin.getModel().trim());
                pst2.setString(3, bin.getSize());
                pst2.setString(4, bin.getNo_of_bag());
                pst2.setString(5, bin.getNo_of_box());
                pst2.setString(6, bean.getUsername());
                pst2.setString(7, SystemDateTime.CurrentDateTime());
                pst2.setString(8, bin.getHalt_charge());
                pst2.executeUpdate();
                response = "success";
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        DBConnection.closeConnection();
        return response;
    }

    public List<TransportBean> displayVehicleTypeMaster(userinfo bean) {
        ArrayList<TransportBean> report = new ArrayList<TransportBean>();
        Connection conn = connection.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement("select *  from vehicle_type_master  ");
            ResultSet resultSet1 = pst.executeQuery();
            while (resultSet1.next()) {
                TransportBean bean1 = new TransportBean();
                bean1.setModel(resultSet1.getString("model"));
                bean1.setSize(resultSet1.getString("size"));
                bean1.setNo_of_bag(resultSet1.getString("no_of_bag"));
                bean1.setNo_of_box(resultSet1.getString("no_of_box"));
                bean1.setId(resultSet1.getString("id"));
                bean1.setHalt_charge(resultSet1.getString("halt_charge"));
                report.add(bean1);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        DBConnection.closeConnection();
        return report;
    }

    public List<TransportBean> displayVehicleTypeMasterEdit(userinfo bean, String id) {
        ArrayList<TransportBean> report = new ArrayList<TransportBean>();
        Connection conn = connection.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement("select *  from vehicle_type_master where id=" + id + " ");
            ResultSet resultSet1 = pst.executeQuery();
            while (resultSet1.next()) {
                TransportBean bean1 = new TransportBean();
                bean1.setModel(resultSet1.getString("model"));
                bean1.setSize(resultSet1.getString("size"));
                bean1.setNo_of_bag(resultSet1.getString("no_of_bag"));
                bean1.setNo_of_box(resultSet1.getString("no_of_box"));
                bean1.setId(resultSet1.getString("id"));
                bean1.setHalt_charge(resultSet1.getString("halt_charge"));
                report.add(bean1);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        DBConnection.closeConnection();
        return report;
    }

    public static List<TransportBean> updateVehicleTypeMaster(TransportBean pb, userinfo bean) throws Exception {
        ArrayList<TransportBean> clist = new ArrayList<TransportBean>();
        Connection conn = connection.getConnection();
        try {
            System.out.println("SQL:");
            String q1 = "update vehicle_type_master set model='" + pb.getModel() + "'," + "username='" + bean.getUsername() + "'," + "datetime='" + SystemDateTime.CurrentDateTime() + "'," + "size='" + pb.getSize() + "'," + "halt_charge='" + pb.getHalt_charge() + "'," + "no_of_bag='" + pb.getNo_of_bag() + "'," + "no_of_box='" + pb.getNo_of_box() + "' where id='" + pb.getId() + "'";
            PreparedStatement ps = conn.prepareStatement(q1);
            System.out.println("SQL:" + ps);
            ps.executeUpdate();
        }
        catch (Exception exception) {
            // empty catch block
        }
        DBConnection.closeConnection();
        return clist;
    }

    public static String deleteVehicleTypeMaster(TransportBean pb, userinfo bean, String id) throws Exception {
        Connection conn = connection.getConnection();
        try {
            PreparedStatement pst4 = conn.prepareStatement("delete from vehicle_type_master where id='" + id + "' ");
            pst4.executeUpdate();
        }
        catch (Exception exception) {
            // empty catch block
        }
        DBConnection.closeConnection();
        return "success";
    }
}

