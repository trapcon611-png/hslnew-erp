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
import com.quotation.dao.TermsAndConditionsDAO;
import com.quotation.model.TermsAndConditionsModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class TermsAndConditionsAction
extends ActionSupport
implements ModelDriven {
    private static final long serialVersionUID = 2130654250550250258L;
    private TermsAndConditionsModel termsConditions = new TermsAndConditionsModel();
    private List<TermsAndConditionsModel> terms_conditions;
    private List<TermsAndConditionsModel> terms_conditions1;
    private List<TermsAndConditionsModel> terms_conditions2;
    private List<TermsAndConditionsModel> terms_conditions3;
    private List<TermsAndConditionsModel> terms_conditions4;
    private List<TermsAndConditionsModel> terms_conditions5;

    public List<TermsAndConditionsModel> getTerms_conditions3() {
        return this.terms_conditions3;
    }

    public void setTerms_conditions3(List<TermsAndConditionsModel> terms_conditions3) {
        this.terms_conditions3 = terms_conditions3;
    }

    public List<TermsAndConditionsModel> getTerms_conditions4() {
        return this.terms_conditions4;
    }

    public void setTerms_conditions4(List<TermsAndConditionsModel> terms_conditions4) {
        this.terms_conditions4 = terms_conditions4;
    }

    public List<TermsAndConditionsModel> getTerms_conditions5() {
        return this.terms_conditions5;
    }

    public void setTerms_conditions5(List<TermsAndConditionsModel> terms_conditions5) {
        this.terms_conditions5 = terms_conditions5;
    }

    public static long getSerialversionuid() {
        return 2130654250550250258L;
    }

    public List<TermsAndConditionsModel> getTerms_conditions() {
        return this.terms_conditions;
    }

    public void setTerms_conditions(List<TermsAndConditionsModel> terms_conditions) {
        this.terms_conditions = terms_conditions;
    }

    public List<TermsAndConditionsModel> getTerms_conditions1() {
        return this.terms_conditions1;
    }

    public void setTerms_conditions1(List<TermsAndConditionsModel> terms_conditions1) {
        this.terms_conditions1 = terms_conditions1;
    }

    public List<TermsAndConditionsModel> getTerms_conditions2() {
        return this.terms_conditions2;
    }

    public void setTerms_conditions2(List<TermsAndConditionsModel> terms_conditions2) {
        this.terms_conditions2 = terms_conditions2;
    }

    public TermsAndConditionsModel getTermsConditions() {
        return this.termsConditions;
    }

    public void setTermsConditions(TermsAndConditionsModel termsConditions) {
        this.termsConditions = termsConditions;
    }

    public String execute() {
        return "success";
    }

    public String insert_terms_conditions() {
        int i = new TermsAndConditionsDAO().insert_terms_conditions(this.termsConditions);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetch_terms_conditions_details() {
        this.terms_conditions2 = new TermsAndConditionsDAO().fetch_terms_conditions_details2(this.termsConditions);
        this.terms_conditions1 = new TermsAndConditionsDAO().fetch_terms_conditions_details1(this.termsConditions);
        this.terms_conditions = new TermsAndConditionsDAO().fetch_terms_conditions_details(this.termsConditions);
        String response = this.terms_conditions.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String termsConditionsId = request.getParameter("termsConditionsId");
        this.terms_conditions3 = new TermsAndConditionsDAO().fetch_terms_conditions_details3(this.termsConditions, termsConditionsId);
        this.terms_conditions4 = new TermsAndConditionsDAO().fetch_terms_conditions_details4(this.termsConditions, termsConditionsId);
        this.terms_conditions5 = new TermsAndConditionsDAO().fetch_terms_conditions_details5(this.termsConditions, termsConditionsId);
        String response = this.terms_conditions3.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateTermsConditions() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String termsConditionsId = request.getParameter("terms_condition_id");
        int i = new TermsAndConditionsDAO().updateTermsConditions(this.termsConditions, termsConditionsId);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteTermsConditions() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String termsConditionsId = request.getParameter("termsConditionsId");
        int i = new TermsAndConditionsDAO().deleteTermsConditions(this.termsConditions, termsConditionsId);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.termsConditions;
    }
}

