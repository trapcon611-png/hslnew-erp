/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.ResourceMasterDAO;
import com.master.model.ResourceMasterModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;

public class ResourceMasterAction
extends ActionSupport
implements ModelDriven {
    private ResourceMasterModel resource = new ResourceMasterModel();

    public ResourceMasterModel getResorce() {
        return this.resource;
    }

    public String execute() {
        return "success";
    }

    public String insert_resource_master() {
        int i = new ResourceMasterDAO().insert_resource_master(this.resource);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public void setResorce(ResourceMasterModel resorce) {
        this.resource = resorce;
    }

    public Object getModel() {
        return this.resource;
    }
}

