/*
 * Decompiled with CFR 0.152.
 */
package com.master.dao;

import com.DB.DBConnection;
import com.master.model.MaintenanceModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MaintenanceDao {
    DBConnection connection = new DBConnection();
    Connection conn = this.connection.getConnection();

    public String insertMaintenanceDetails(MaintenanceModel maintenanceModel) {
        String response = "";
        String stringValue2 = "";
        String stringValue3 = "";
        int len1 = 0;
        try {
            PreparedStatement preparedStatement3 = this.conn.prepareStatement("select  max(SUBSTRING(maintenance_id,-4)) as myval1 from maintenance");
            String mystr2 = "";
            int myval2 = 0;
            ResultSet resultSet2 = preparedStatement3.executeQuery();
            if (resultSet2.next()) {
                try {
                    mystr2 = resultSet2.getString("myval1");
                    myval2 = Integer.parseInt(mystr2);
                    ++myval2;
                }
                catch (Exception e) {
                    myval2 = 1;
                    mystr2 = "";
                }
            }
            int size2 = len1 + 1;
            stringValue3 = String.valueOf(myval2);
            stringValue3 = stringValue3.length() == 1 ? "MNT/000" + stringValue3 : (stringValue3.length() == 2 ? "MNT/00" + stringValue3 : (stringValue3.length() == 3 ? "MNT/0" + stringValue3 : "MNT/" + stringValue3));
            maintenanceModel.setMaintenance_id(stringValue3);
            String stringValue5 = "";
            int len2 = 0;
            PreparedStatement preparedStatement4 = this.conn.prepareStatement("select  max(SUBSTRING(billno,-4)) as myval1 from vehiclecreditdebit");
            String mystr3 = "";
            int myval3 = 0;
            ResultSet resultSet3 = preparedStatement4.executeQuery();
            if (resultSet3.next()) {
                try {
                    mystr3 = resultSet3.getString("myval1");
                    myval3 = Integer.parseInt(mystr3);
                    ++myval3;
                }
                catch (Exception e) {
                    myval3 = 1;
                    mystr3 = "";
                }
            }
            int size3 = len2 + 1;
            stringValue5 = String.valueOf(myval3);
            stringValue5 = stringValue5.length() == 1 ? "BILL/000" + stringValue5 : (stringValue5.length() == 2 ? "BILL/00" + stringValue5 : (stringValue5.length() == 3 ? "BILL/0" + stringValue5 : "BILL/" + stringValue5));
            maintenanceModel.setBill_no(stringValue5);
            PreparedStatement pst2 = this.conn.prepareStatement("insert into maintenance(maintenance_id, vehicle_no, servicing_company, km, total_amount, date) values(?,?,?,?,?,?)");
            pst2.setString(1, maintenanceModel.getMaintenance_id());
            pst2.setString(2, maintenanceModel.getVehicle_no());
            pst2.setString(3, maintenanceModel.getServicing_company());
            pst2.setString(4, maintenanceModel.getKm());
            pst2.setString(5, maintenanceModel.getTotal_amount());
            pst2.setString(6, maintenanceModel.getDate());
            int c2 = pst2.executeUpdate();
            PreparedStatement pst3 = this.conn.prepareStatement("insert into vehiclecreditdebit(Vehicle_no, date, Amount, Name, Documentsno, Typecode, type, billno, remark) values(?,?,?,?,?,?,?,?,?)");
            pst3.setString(1, maintenanceModel.getVehicle_no());
            pst3.setString(2, maintenanceModel.getDate());
            pst3.setString(3, maintenanceModel.getTotal_amount());
            pst3.setString(4, "");
            pst3.setString(5, maintenanceModel.getMaintenance_id());
            pst3.setString(6, "101");
            pst3.setString(7, "Debit");
            pst3.setString(8, maintenanceModel.getBill_no());
            pst3.setString(9, "Maintenance");
            int c1 = pst3.executeUpdate();
            System.out.println("pst2 .... " + pst2);
            PreparedStatement pstd = this.conn.prepareStatement("insert into maintenance_details(maintenance_id, description, amount) values(?, ?, ?)");
            int k = 0;
            try {
                int l = 0;
                while (l < maintenanceModel.getDescription().length) {
                    if (maintenanceModel.getDescription()[l] != "") {
                        pstd.setString(1, maintenanceModel.getMaintenance_id());
                        pstd.setString(2, maintenanceModel.getDescription()[l]);
                        pstd.setString(3, maintenanceModel.getAmount()[l]);
                        k = pstd.executeUpdate();
                    }
                    ++l;
                }
                System.out.println("size k = " + k);
                response = "success";
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return response;
    }

    public List<MaintenanceModel> fetchMaintenanceDetails(String vehicle_no) {
        ArrayList<MaintenanceModel> list = new ArrayList<MaintenanceModel>();
        try {
            PreparedStatement pst = this.conn.prepareStatement("select * from maintenance where vehicle_no = '" + vehicle_no + "'");
            ResultSet rs = pst.executeQuery();
            System.out.println("pst  --- " + pst);
            while (rs.next()) {
                MaintenanceModel model = new MaintenanceModel();
                model.setMaintenance_id(rs.getString("maintenance_id"));
                model.setVehicle_no(rs.getString("vehicle_no"));
                model.setDate(rs.getString("date"));
                model.setServicing_company(rs.getString("servicing_company"));
                model.setKm(rs.getString("km"));
                model.setTotal_amount(rs.getString("total_amount"));
                PreparedStatement pst1 = this.conn.prepareStatement("select description, amount from maintenance_details where maintenance_id='" + model.getMaintenance_id() + "'");
                ResultSet rs1 = pst1.executeQuery();
                ArrayList<String> des = new ArrayList<String>();
                ArrayList<String> amount = new ArrayList<String>();
                while (rs1.next()) {
                    des.add(rs1.getString(1));
                    amount.add(rs1.getString(2));
                }
                String[] desc = new String[des.size()];
                String[] amt = new String[amount.size()];
                int i = 0;
                while (i < des.size()) {
                    desc[i] = (String)des.get(i);
                    amt[i] = (String)amount.get(i);
                    ++i;
                }
                model.setDescription(desc);
                model.setAmount(amt);
                list.add(model);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
}

