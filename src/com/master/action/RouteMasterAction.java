/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.action;

import com.master.dao.RouteMasterDao;
import com.master.model.CityModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class RouteMasterAction
extends ActionSupport
implements ModelDriven {
    private CityModel citymodel = new CityModel();

    public String insert_route_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = 0;
        try {
            i = new RouteMasterDao().insert_route_Details(this.citymodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : (i == -1 ? "already" : "fail");
        return response;
    }

    public String update_route_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_route = request.getParameter("route_id");
        System.out.println("update:" + update_route);
        System.out.println("city model route : " + this.citymodel.getRoute());
        int i = new RouteMasterDao().update_route_details(this.citymodel, update_route);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.citymodel;
    }

    public CityModel getCitymodel() {
        return this.citymodel;
    }

    public void setCitymodel(CityModel citymodel) {
        this.citymodel = citymodel;
    }
}

