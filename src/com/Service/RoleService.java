/*
 * Decompiled with CFR 0.152.
 */
package com.Service;

import com.accessibility.action.RoleAction;
import com.login.loginModel.userinfo;
import java.sql.SQLException;

public interface RoleService {
    public int roleService(RoleAction var1, userinfo var2) throws SQLException;

    public int roleService1(RoleAction var1, userinfo var2) throws SQLException;
}

