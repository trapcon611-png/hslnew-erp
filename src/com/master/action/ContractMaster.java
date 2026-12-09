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

import com.master.dao.ContractDAO;
import com.master.model.ContractModel;
import com.master.model.LeadFormModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.QuotationIndexDAO;
import com.quotation.model.QuotationIndexModel;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class ContractMaster
extends ActionSupport
implements ModelDriven {
    private ContractModel customer = new ContractModel();
    private List<ContractModel> contractor;
    private List<ContractModel> contractDetails;
    private List<ContractModel> coverDetails;
    private List<LeadFormModel> fetchCustomerDetailstocontractor;
    private String ref_no;
    private String ref_no1;
    private QuotationIndexModel quotationIndex = new QuotationIndexModel();
    private LeadFormModel leadForm = new LeadFormModel();
    private List<QuotationIndexModel> q1;
    private List<QuotationIndexModel> q2;

    public String getRef_no() {
        return this.ref_no;
    }

    public void setRef_no(String ref_no) {
        this.ref_no = ref_no;
    }

    public List<LeadFormModel> getFetchCustomerDetailstocontractor() {
        return this.fetchCustomerDetailstocontractor;
    }

    public void setFetchCustomerDetailstocontractor(List<LeadFormModel> fetchCustomerDetailstocontractor) {
        this.fetchCustomerDetailstocontractor = fetchCustomerDetailstocontractor;
    }

    public LeadFormModel getLeadForm() {
        return this.leadForm;
    }

    public void setLeadForm(LeadFormModel leadForm) {
        this.leadForm = leadForm;
    }

    public QuotationIndexModel getQuotationIndex() {
        return this.quotationIndex;
    }

    public void setQuotationIndex(QuotationIndexModel quotationIndex) {
        this.quotationIndex = quotationIndex;
    }

    public List<QuotationIndexModel> getQ1() {
        return this.q1;
    }

    public void setQ1(List<QuotationIndexModel> q1) {
        this.q1 = q1;
    }

    public List<QuotationIndexModel> getQ2() {
        return this.q2;
    }

    public void setQ2(List<QuotationIndexModel> q2) {
        this.q2 = q2;
    }

    public List<ContractModel> getContractDetails() {
        return this.contractDetails;
    }

    public List<ContractModel> getCoverDetails() {
        return this.coverDetails;
    }

    public void setCoverDetails(List<ContractModel> coverDetails) {
        this.coverDetails = coverDetails;
    }

    public void setContractDetails(List<ContractModel> contractDetails) {
        this.contractDetails = contractDetails;
    }

    public List<ContractModel> getContractor() {
        return this.contractor;
    }

    public void setContractor(List<ContractModel> contractor) {
        this.contractor = contractor;
    }

    public ContractModel getCustomer() {
        return this.customer;
    }

    public void setCustomer(ContractModel customer) {
        this.customer = customer;
    }

    public String execute() {
        return "success";
    }

    public String fetchReferance_no() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String quotation_name = request.getParameter("quotation_name");
        this.ref_no1 = new ContractDAO().fetchRefNo(quotation_name);
        System.out.println("ref:" + this.ref_no1);
        return "success";
    }

    public String fetchCustomerDetailsToContractor() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lead_no = request.getParameter("lead_no");
        String ref_no = request.getParameter("ref_no");
        System.out.println("lead_no:" + lead_no);
        this.fetchCustomerDetailstocontractor = new ContractDAO().fetchCustomerDetailsToContractor(this.leadForm, lead_no, ref_no);
        String response = this.fetchCustomerDetailstocontractor.size() > 0 ? "success" : "fail";
        return response;
    }

    public String insert_customer_details() {
        String response = "";
        HttpServletRequest request = ServletActionContext.getRequest();
        String lead_no = request.getParameter("lead_no");
        int status = new ContractDAO().insert_customer_details(this.customer, lead_no);
        this.q1 = new QuotationIndexDAO().fetchQ1(this.quotationIndex);
        this.q2 = new QuotationIndexDAO().fetchQ2(this.quotationIndex);
        response = this.q2.size() > 0 ? "success1" : "fail";
        return response;
    }

    public String fetchContractDetails() {
        System.out.println("in fecth report");
        String response = "";
        HttpServletRequest request = ServletActionContext.getRequest();
        this.contractor = new ContractDAO().fetchContractDetails(this.customer);
        System.out.println(this.contractor.size());
        response = this.contractor.size() > 0 ? "success" : "fail";
        return response;
    }

    public String deleteContractor() {
        String response = "";
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_contractor_id = request.getParameter("customer_id");
        int delete_status = new ContractDAO().deleteContractor(this.customer, delete_contractor_id);
        response = delete_status > 0 ? "success" : "fail";
        return response;
    }

    public String contract_edit_Master() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String lead_no = request.getParameter("lead_no");
        this.contractor = new ContractDAO().update_contractor_Details(this.customer, lead_no);
        String response = this.contractor != null ? "success" : "fail";
        return response;
    }

    public String getContractor_details() {
        System.out.println("in action qq");
        HttpServletRequest request = ServletActionContext.getRequest();
        String contractor_id = request.getParameter("contractor_id");
        this.contractor = new ContractDAO().getContractor_details(this.customer, contractor_id);
        return "success";
    }

    public Object getModel() {
        return this.customer;
    }

    public String getRef_no1() {
        return this.ref_no1;
    }

    public void setRef_no1(String ref_no1) {
        this.ref_no1 = ref_no1;
    }
}

