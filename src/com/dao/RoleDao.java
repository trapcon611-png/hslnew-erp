/*
 * Decompiled with CFR 0.152.
 */
package com.dao;

import com.accessibility.action.RoleAction;
import com.login.loginModel.userinfo;
import java.sql.SQLException;

public interface RoleDao {
    public int roleDao(RoleAction var1, userinfo var2) throws SQLException;

    public int roleDao1(RoleAction var1, userinfo var2) throws SQLException;
}

