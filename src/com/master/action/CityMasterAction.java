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

import com.master.dao.CityMasterDao;
import com.master.model.CityModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class CityMasterAction
extends ActionSupport
implements ModelDriven {
    private CityModel citymodel = new CityModel();
    private CityModel city_modal = new CityModel();

    public CityModel getCity_modal() {
        return this.city_modal;
    }

    public void setCity_modal(CityModel city_modal) {
        this.city_modal = city_modal;
    }

    public String insert_city_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = 0;
        try {
            i = new CityMasterDao().insert_city_Details(this.citymodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : (i == -1 ? "already" : "fail");
        return response;
    }

    public String update_city_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_city = request.getParameter("city_id");
        System.out.println("update:" + update_city);
        System.out.println("city modal city_name : " + this.citymodel.getCity_name());
        int i = new CityMasterDao().update_city_details(this.citymodel, update_city);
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

