/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.CustomerPaymentDAO;
import com.master.model.CustomerPaymentModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;

public class CustomerPaymentAction
extends ActionSupport
implements ModelDriven {
    private CustomerPaymentModel paymentModel = new CustomerPaymentModel();

    public CustomerPaymentModel getPaymentModel() {
        return this.paymentModel;
    }

    public void setPaymentModel(CustomerPaymentModel paymentModel) {
        this.paymentModel = paymentModel;
    }

    public String execute() {
        return "success";
    }

    public String insert_customer_payment_details() {
        int i = new CustomerPaymentDAO().insert_payment_details(this.paymentModel);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.paymentModel;
    }
}

