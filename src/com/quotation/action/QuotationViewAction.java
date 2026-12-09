/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 */
package com.quotation.action;

import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.model.QuotationViewModel;
import java.util.List;

public class QuotationViewAction
extends ActionSupport
implements ModelDriven {
    private QuotationViewModel quotationViewModal = new QuotationViewModel();
    private List<QuotationViewModel> quotationList;

    public List<QuotationViewModel> getQuotationList() {
        return this.quotationList;
    }

    public void setQuotationList(List<QuotationViewModel> quotationList) {
        this.quotationList = quotationList;
    }

    public QuotationViewModel getQuotationViewModal() {
        return this.quotationViewModal;
    }

    public void setQuotationViewModal(QuotationViewModel quotationViewModal) {
        this.quotationViewModal = quotationViewModal;
    }

    public String execute() {
        return "success";
    }

    public Object getModel() {
        return this.quotationViewModal;
    }
}

