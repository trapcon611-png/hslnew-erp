/*
 * Decompiled with CFR 0.152.
 */
package com.dao;

import com.login.loginModel.userinfo;
import java.sql.SQLException;

public interface LoginDao {
    public userinfo loginDao(String var1, String var2) throws SQLException;

    public userinfo loginDao1(String var1, String var2) throws SQLException;
}

