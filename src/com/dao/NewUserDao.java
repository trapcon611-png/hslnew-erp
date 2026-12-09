/*
 * Decompiled with CFR 0.152.
 */
package com.dao;

import com.login.loginModel.NewUserBean;
import com.login.loginModel.userinfo;
import java.sql.SQLException;

public interface NewUserDao {
    public int newUserDao(NewUserBean var1, userinfo var2) throws SQLException;
}

