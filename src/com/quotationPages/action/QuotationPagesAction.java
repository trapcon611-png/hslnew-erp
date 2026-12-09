/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.quotationPages.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotationPages.dao.QuotationPagesDAO;
import com.quotationPages.modal.QuotationPagesModal;
import java.util.List;

public class QuotationPagesAction
extends ActionSupport
implements ModelDriven {
    private QuotationPagesModal quotationPages = new QuotationPagesModal();
    private List<QuotationPagesModal> listOfPages;

    public QuotationPagesModal getQuotationPages() {
        return this.quotationPages;
    }

    public void setQuotationPages(QuotationPagesModal quotationPages) {
        this.quotationPages = quotationPages;
    }

    public List<QuotationPagesModal> getListOfPages() {
        return this.listOfPages;
    }

    public void setListOfPages(List<QuotationPagesModal> listOfPages) {
        this.listOfPages = listOfPages;
    }

    public String fetchQuotationPages() {
        String response;
        this.listOfPages = new QuotationPagesDAO().fetchQuotationPages(this.quotationPages);
        System.out.println("list:" + this.listOfPages.size());
        if (this.listOfPages != null) {
            System.out.println("in success action");
            response = "success";
        } else {
            response = "fail";
        }
        return response;
    }

    public String execute() {
        return "success";
    }

    public Object getModel() {
        return this.quotationPages;
    }
}

