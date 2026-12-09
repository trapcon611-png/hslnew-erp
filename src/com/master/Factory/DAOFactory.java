/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.dao.Impl.LoginDaoImpl
 */
package com.master.Factory;

import com.dao.Impl.LoginDaoImpl;
import com.dao.Impl.NewUserDaoImpl;
import com.dao.Impl.RoleDaoImpl;
import com.dao.LoginDao;
import com.dao.RoleDao;

public class DAOFactory {
    public static DAOFactory getInstance() {
        return new DAOFactory();
    }

    public LoginDao getLoginDao() {
        return new LoginDaoImpl();
    }

    public RoleDao getRoleDao() {
        return new RoleDaoImpl();
    }

    public RoleDao getRoleDao1() {
        return new RoleDaoImpl();
    }

    public NewUserDaoImpl getNewUserDao() {
        return new NewUserDaoImpl();
    }
}

