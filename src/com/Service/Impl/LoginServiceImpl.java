/*
 * Decompiled with CFR 0.152.
 */
package com.Service.Impl;

import com.Factory.DAOFactory;
import com.Service.LoginService;
import com.dao.LoginDao;
import com.login.loginModel.userinfo;
import java.sql.SQLException;

public class LoginServiceImpl
implements LoginService {
    @Override
    public userinfo loginService(String username, String password) throws SQLException {
        DAOFactory factory = DAOFactory.getInstance();
        LoginDao logindao = factory.getLoginDao();
        return logindao.loginDao(username, password);
    }

    @Override
    public userinfo loginService1(String username, String password) throws SQLException {
        DAOFactory factory = DAOFactory.getInstance();
        LoginDao logindao = factory.getLoginDao();
        return logindao.loginDao1(username, password);
    }
}

