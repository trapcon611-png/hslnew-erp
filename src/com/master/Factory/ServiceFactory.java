/*
 * Decompiled with CFR 0.152.
 */
package com.master.Factory;

import com.Service.Impl.LoginServiceImpl;
import com.Service.Impl.NewUserServiceImpl;
import com.Service.Impl.RoleServiceImpl;
import com.Service.LoginService;
import com.Service.NewUserService;
import com.Service.RoleService;

public class ServiceFactory {
    private ServiceFactory() {
    }

    public static ServiceFactory getInstance() {
        return new ServiceFactory();
    }

    public LoginService getLoginService() {
        return new LoginServiceImpl();
    }

    public RoleService getRoleService() {
        return new RoleServiceImpl();
    }

    public NewUserService getNewUserService() {
        return new NewUserServiceImpl();
    }
}

