/*
 * Decompiled with CFR 0.152.
 */
package com.Service;

import com.login.loginModel.userinfo;
import java.sql.SQLException;

public interface LoginService {
    public userinfo loginService(String var1, String var2) throws SQLException;

    public userinfo loginService1(String var1, String var2) throws SQLException;
}

