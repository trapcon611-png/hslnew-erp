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

import com.master.dao.ProductMasterDao;
import com.master.model.ProductModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class ProductMasterAction
extends ActionSupport
implements ModelDriven {
    private ProductModel productmodel = new ProductModel();

    public String insert_product_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = 0;
        try {
            i = new ProductMasterDao().insert_product_Details(this.productmodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : (i == -1 ? "already" : "fail");
        return response;
    }

    public String update_product_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_product = request.getParameter("product_id");
        System.out.println("update:" + update_product);
        System.out.println("product model name : " + this.productmodel.getProduct_name());
        int i = new ProductMasterDao().update_product_details(this.productmodel, update_product);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String update_expense_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_expense = request.getParameter("expense_id");
        System.out.println("update:" + update_expense);
        System.out.println("expence parti name : " + this.productmodel.getExp_parti());
        int i = new ProductMasterDao().update_expense_details(this.productmodel, update_expense);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public ProductModel getProductmodel() {
        return this.productmodel;
    }

    public void setProductmodel(ProductModel productmodel) {
        this.productmodel = productmodel;
    }

    public Object getModel() {
        return this.productmodel;
    }
}

