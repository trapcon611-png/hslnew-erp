/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.quotation.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.ProductWiseProductionCostDAO;
import com.quotation.model.ProductWiseProductionCostModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class ProductWiseProductionCostAction
extends ActionSupport
implements ModelDriven {
    private ProductWiseProductionCostModel productWiseProduction = new ProductWiseProductionCostModel();
    private List<ProductWiseProductionCostModel> pwpc;
    private List<ProductWiseProductionCostModel> pwpc1;
    private List<ProductWiseProductionCostModel> pwpc2;
    private List<ProductWiseProductionCostModel> pwpc3;
    private List<ProductWiseProductionCostModel> pwpc4;
    private List<ProductWiseProductionCostModel> pwpc5;

    public List<ProductWiseProductionCostModel> getPwpc3() {
        return this.pwpc3;
    }

    public void setPwpc3(List<ProductWiseProductionCostModel> pwpc3) {
        this.pwpc3 = pwpc3;
    }

    public List<ProductWiseProductionCostModel> getPwpc4() {
        return this.pwpc4;
    }

    public void setPwpc4(List<ProductWiseProductionCostModel> pwpc4) {
        this.pwpc4 = pwpc4;
    }

    public List<ProductWiseProductionCostModel> getPwpc5() {
        return this.pwpc5;
    }

    public void setPwpc5(List<ProductWiseProductionCostModel> pwpc5) {
        this.pwpc5 = pwpc5;
    }

    public List<ProductWiseProductionCostModel> getPwpc() {
        return this.pwpc;
    }

    public void setPwpc(List<ProductWiseProductionCostModel> pwpc) {
        this.pwpc = pwpc;
    }

    public List<ProductWiseProductionCostModel> getPwpc1() {
        return this.pwpc1;
    }

    public void setPwpc1(List<ProductWiseProductionCostModel> pwpc1) {
        this.pwpc1 = pwpc1;
    }

    public List<ProductWiseProductionCostModel> getPwpc2() {
        return this.pwpc2;
    }

    public void setPwpc2(List<ProductWiseProductionCostModel> pwpc2) {
        this.pwpc2 = pwpc2;
    }

    public String execute() {
        return "success";
    }

    public String insert_productWiseProductions() {
        int i = new ProductWiseProductionCostDAO().insert_productWiseProductions(this.productWiseProduction);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchProductWiseProductionCost() {
        this.pwpc2 = new ProductWiseProductionCostDAO().fetchProductWiseProductionCost2(this.productWiseProduction);
        this.pwpc1 = new ProductWiseProductionCostDAO().fetchProductWiseProductionCost1(this.productWiseProduction);
        this.pwpc = new ProductWiseProductionCostDAO().fetchProductWiseProductionCost(this.productWiseProduction);
        String response = this.pwpc.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdatePWPC() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String pwpc_id = request.getParameter("pwpc_id");
        this.pwpc3 = new ProductWiseProductionCostDAO().fetchProductWiseProductionCost3(this.productWiseProduction, pwpc_id);
        this.pwpc4 = new ProductWiseProductionCostDAO().fetchProductWiseProductionCost4(this.productWiseProduction, pwpc_id);
        this.pwpc5 = new ProductWiseProductionCostDAO().fetchProductWiseProductionCost5(this.productWiseProduction, pwpc_id);
        String response = this.pwpc3.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updatePWPC() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String pwpc_id = request.getParameter("update_PWPC");
        int i = new ProductWiseProductionCostDAO().updatePWPC(this.productWiseProduction, pwpc_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String DeletePWPC() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String pwpc_id = request.getParameter("pwpc_id");
        int i = new ProductWiseProductionCostDAO().DeletePWPC(this.productWiseProduction, pwpc_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.productWiseProduction;
    }

    public ProductWiseProductionCostModel getProductWiseProduction() {
        return this.productWiseProduction;
    }

    public void setProductWiseProduction(ProductWiseProductionCostModel productWiseProduction) {
        this.productWiseProduction = productWiseProduction;
    }
}

