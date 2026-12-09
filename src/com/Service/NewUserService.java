/*
 * Decompiled with CFR 0.152.
 */
package com.Service;

import com.login.loginModel.NewUserBean;
import com.login.loginModel.userinfo;
import java.sql.SQLException;

public interface NewUserService {
    public int newUserService(NewUserBean var1, userinfo var2) throws SQLException;
}

