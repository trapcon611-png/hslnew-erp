/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.master.action;

import com.master.dao.StockDAO;
import com.master.model.StockModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.ArrayList;
import java.util.List;

public class StockAction
extends ActionSupport
implements ModelDriven {
    List<StockModel> stockReport = new ArrayList<StockModel>();
    List<StockModel> stockmodel = new ArrayList<StockModel>();

    public List<StockModel> getStockReport() {
        return this.stockReport;
    }

    public void setStockReport(List<StockModel> stockReport) {
        this.stockReport = stockReport;
    }

    public Object getModel() {
        return null;
    }

    public String stock_report() {
        String response = "";
        this.stockReport = new StockDAO().stock_report(this.stockmodel);
        response = this.stockReport.size() > 0 ? "success" : "fail";
        return response;
    }
}

