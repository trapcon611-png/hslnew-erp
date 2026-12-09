/*
 * Decompiled with CFR 0.152.
 */
package com.Service.Impl;

import com.Factory.DAOFactory;
import com.Service.NewUserService;
import com.dao.Impl.NewUserDaoImpl;
import com.login.loginModel.NewUserBean;
import com.login.loginModel.userinfo;
import java.sql.SQLException;

public class NewUserServiceImpl
implements NewUserService {
    @Override
    public int newUserService(NewUserBean rb, userinfo lb) throws SQLException {
        DAOFactory factory = DAOFactory.getInstance();
        NewUserDaoImpl newUserDao = factory.getNewUserDao();
        return newUserDao.newUserDao(rb, lb);
    }
}

