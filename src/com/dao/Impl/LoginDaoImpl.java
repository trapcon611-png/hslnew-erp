package com.dao.Impl;

import com.DB.DBConnection;
import com.dao.LoginDao;
import com.login.loginModel.userinfo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDaoImpl implements LoginDao {

    public userinfo loginDao(String username, String password) {
        userinfo loginbean = null;
        PreparedStatement pstz = null;
        ResultSet rsz = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            DBConnection conn = new DBConnection();
            Connection con = conn.getConnection();

            pstz = con.prepareStatement("select * from userinfo where username=?");
            pstz.setString(1, username);
            rsz = pstz.executeQuery();

            if (rsz.next()) {
                pst = con.prepareStatement("select * from userinfo where username=? and password=?");
                pst.setString(1, username);
                pst.setString(2, password);
                rs = pst.executeQuery();

                if (rs.next()) {
                    loginbean = new userinfo();
                    loginbean.setUsername(username);
                    loginbean.setPassword(password);
                    loginbean.setType(rs.getString("type"));
                    loginbean.setInvaliduser("1");
                } else {
                    loginbean = new userinfo();
                    loginbean.setInvaliduser("invaliduser");
                }
            } else {
                loginbean = new userinfo();
                loginbean.setInvaliduser("invalidusername");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ignored) {}
            try { if (pst != null) pst.close(); } catch (Exception ignored) {}
            try { if (rsz != null) rsz.close(); } catch (Exception ignored) {}
            try { if (pstz != null) pstz.close(); } catch (Exception ignored) {}
            DBConnection.closeConnection();
        }

        return loginbean;
    }

    public userinfo loginDao1(String username, String password) throws SQLException {
        return null;
    }
}