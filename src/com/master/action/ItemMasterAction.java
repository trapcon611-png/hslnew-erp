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

import com.master.dao.ItemMasterDAO;
import com.master.model.ItemMasterModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class ItemMasterAction
extends ActionSupport
implements ModelDriven {
    private ItemMasterModel itemmaster = new ItemMasterModel();
    private String tax_percentages;
    private List<ItemMasterModel> fetchfetchitemReports;
    private String fetchItemDetails;

    public String getFetchItemDetails() {
        return this.fetchItemDetails;
    }

    public void setFetchItemDetails(String fetchItemDetails) {
        this.fetchItemDetails = fetchItemDetails;
    }

    public List<ItemMasterModel> getFetchfetchitemReports() {
        return this.fetchfetchitemReports;
    }

    public void setFetchfetchitemReports(List<ItemMasterModel> fetchfetchitemReports) {
        this.fetchfetchitemReports = fetchfetchitemReports;
    }

    public String getTax_percentages() {
        return this.tax_percentages;
    }

    public void setTax_percentages(String tax_percentages) {
        this.tax_percentages = tax_percentages;
    }

    public ItemMasterModel getItemmaster() {
        return this.itemmaster;
    }

    public void setItemmaster(ItemMasterModel itemmaster) {
        this.itemmaster = itemmaster;
    }

    public String execute() {
        return "success";
    }

    public String insert_item_master() {
        int i = new ItemMasterDAO().insert_item_master(this.itemmaster);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchTaxPercentage() {
        System.out.println("hiiii");
        HttpServletRequest request = ServletActionContext.getRequest();
        String hsncode = request.getParameter("hsncode");
        System.out.println("hsnCode:" + hsncode);
        this.tax_percentages = new ItemMasterDAO().fetchTaxPercentage(this.itemmaster, hsncode);
        System.out.println("tax in action:" + this.tax_percentages);
        return "success";
    }

    public String fetchItemReports() {
        this.fetchfetchitemReports = new ItemMasterDAO().fetchReports(this.itemmaster);
        String response = this.fetchfetchitemReports.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchItemDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String item_name = request.getParameter("item_name");
        this.fetchItemDetails = new ItemMasterDAO().fetchItemDetails(this.itemmaster, item_name);
        return "success";
    }

    public Object getModel() {
        return this.itemmaster;
    }
}

