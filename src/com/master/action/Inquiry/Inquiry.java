/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 *  org.apache.struts2.interceptor.ServletRequestAware
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.master.action.Inquiry;

import com.login.loginModel.userinfo;
import com.master.dao.Inquiry.InquiryDao;
import com.master.dao.job_card_dao;
import com.master.model.InquiryBean;
import com.master.model.TripModel;
import com.master.model.expenses_Bean;
import com.master.util.AmtInWord;
import com.master.util.EnglishNumberToWords;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.print.DocFlavor;
import javax.print.DocPrintJob;
import javax.print.PrintException;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import javax.print.SimpleDoc;
import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.standard.Destination;
import javax.print.event.PrintJobAdapter;
import javax.print.event.PrintJobEvent;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.interceptor.SessionAware;

public class Inquiry
extends ActionSupport
implements ServletRequestAware,
SessionAware,
ModelDriven<InquiryBean> {
    private List<InquiryBean> inquiryReport = new ArrayList<InquiryBean>();
    private List<InquiryBean> Report = new ArrayList<InquiryBean>();
    private List<InquiryBean> Report1 = new ArrayList<InquiryBean>();
    private expenses_Bean expenses = new expenses_Bean();
    private List<TripModel> Report2 = new ArrayList<TripModel>();
    private List<TripModel> Report3 = new ArrayList<TripModel>();
    private List<InquiryBean> invoicebean_1 = new ArrayList<InquiryBean>();
    private InquiryBean im = new InquiryBean();
    HttpServletRequest request;
    private String name;
    private String vendor;
    private String price_id;
    private String inq_id;
    private String total;
    private String remark;
    private String datee;
    private String lr_no;
    private String issueamount;
    private String expenceseamount;
    private String total12;
    String amt = "";
    private String pricing_id;
    private String date;
    private String src_contact_person;
    private String src_contact_no;
    private String customer_name;
    private String address;
    private String mobile_no;
    private String dest_contact_person;
    private String dest_contact_no;
    private String shipstate;
    private String shipgstn;
    private String shipadd;
    private String shipname;
    private String ebillno;
    private String invoiceno;
    private String route;
    private String delevery_date;
    private String delivery_time;
    private String vehicle_type;
    private String total_weight;
    private String inquiry_id;
    private String payterm;
    private String ref;
    private String kind;
    private String contact_person;
    private String contact_no;
    private String resource;
    private String transporter_name;
    private String response1 = "";
    private String source12;
    private String print_file;
    private String dest12;
    private static boolean jobRunning = true;

    public expenses_Bean getExpenses() {
        return this.expenses;
    }

    public void setExpenses(expenses_Bean expenses) {
        this.expenses = expenses;
    }

    public List<TripModel> getReport3() {
        return this.Report3;
    }

    public void setReport3(List<TripModel> report3) {
        this.Report3 = report3;
    }

    public List<TripModel> getReport2() {
        return this.Report2;
    }

    public void setReport2(List<TripModel> report2) {
        this.Report2 = report2;
    }

    public String getExpenceseamount() {
        return this.expenceseamount;
    }

    public void setExpenceseamount(String expenceseamount) {
        this.expenceseamount = expenceseamount;
    }

    public String getIssueamount() {
        return this.issueamount;
    }

    public void setIssueamount(String issueamount) {
        this.issueamount = issueamount;
    }

    public String getLr_no() {
        return this.lr_no;
    }

    public void setLr_no(String lr_no) {
        this.lr_no = lr_no;
    }

    public String getTotal12() {
        return this.total12;
    }

    public void setTotal12(String total12) {
        this.total12 = total12;
    }

    public String getRef() {
        return this.ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public String getKind() {
        return this.kind;
    }

    public void setKind(String kind) {
        this.kind = kind;
    }

    public String getResource() {
        return this.resource;
    }

    public void setResource(String resource) {
        this.resource = resource;
    }

    public String getContact_person() {
        return this.contact_person;
    }

    public void setContact_person(String contact_person) {
        this.contact_person = contact_person;
    }

    public String getContact_no() {
        return this.contact_no;
    }

    public void setContact_no(String contact_no) {
        this.contact_no = contact_no;
    }

    public String getTransporter_name() {
        return this.transporter_name;
    }

    public void setTransporter_name(String transporter_name) {
        this.transporter_name = transporter_name;
    }

    public String logout() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String execute() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String price_check() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String priceForm() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String alert() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String SessionOut() {
        return "success";
    }

    public String company() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String insert_inquiry() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().insert_inquiry(this.im, bean);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String insert_alert() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().insert_alert(this.im, bean);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String insert_company() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().insert_company(this.im, bean);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String alertEdit() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String id = request.getParameter("id");
        this.inquiryReport = new InquiryDao().alertEdit(this.im, bean, id);
        return "success";
    }

    public String companyEdit() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String id = request.getParameter("id");
        this.inquiryReport = new InquiryDao().companyEdit(this.im, bean, id);
        return "success";
    }

    public String alertUpdate() throws Exception {
        HttpServletRequest request;
        String id;
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String ss = new InquiryDao().alertUpdate(this.im, bean, id = (request = ServletActionContext.getRequest()).getParameter("id"));
        if (ss.equals("success")) {
            this.inquiryReport = new InquiryDao().alertReport(this.im, bean);
            return "success";
        }
        return "success";
    }

    public String companyUpdate() throws Exception {
        HttpServletRequest request;
        String id;
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String ss = new InquiryDao().companyUpdate(this.im, bean, id = (request = ServletActionContext.getRequest()).getParameter("id"));
        if (ss.equals("success")) {
            this.inquiryReport = new InquiryDao().companyReport(this.im, bean);
            return "success";
        }
        return "success";
    }

    public String alertDone() {
        HttpServletRequest request;
        String id;
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String ss = new InquiryDao().alertDone(this.im, bean, id = (request = ServletActionContext.getRequest()).getParameter("id"));
        if (ss.equals("success")) {
            this.inquiryReport = new InquiryDao().alertReport(this.im, bean);
            return "success";
        }
        return "success";
    }

    public String companyDelete() {
        HttpServletRequest request;
        String id;
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String ss = new InquiryDao().companyDelete(this.im, bean, id = (request = ServletActionContext.getRequest()).getParameter("id"));
        if (ss.equals("success")) {
            this.inquiryReport = new InquiryDao().companyReport(this.im, bean);
            return "success";
        }
        return "success";
    }

    public String alertReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().alertReport(this.im, bean);
        return "success";
    }

    public String companyReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().companyReport(this.im, bean);
        return "success";
    }

    public String alertDoneReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().alertDoneReport(this.im, bean);
        return "success";
    }

    public String alertExpectedReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().alertExpectedReport(this.im, bean);
        return "success";
    }

    public String alertEdit1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String id = request.getParameter("id");
        this.inquiryReport = new InquiryDao().alertEdit(this.im, bean, id);
        return "success";
    }

    public String alertUpdate1() throws Exception {
        HttpServletRequest request;
        String id;
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String ss = new InquiryDao().alertUpdate(this.im, bean, id = (request = ServletActionContext.getRequest()).getParameter("id"));
        if (ss.equals("success")) {
            this.inquiryReport = new InquiryDao().alertExpectedReport(this.im, bean);
            return "success";
        }
        return "success";
    }

    public String alertDone1() {
        HttpServletRequest request;
        String id;
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String ss = new InquiryDao().alertDone(this.im, bean, id = (request = ServletActionContext.getRequest()).getParameter("id"));
        if (ss.equals("success")) {
            this.inquiryReport = new InquiryDao().alertExpectedReport(this.im, bean);
            return "success";
        }
        return "success";
    }

    public String fetchInquiryReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().fetchInquiryReport(this.im, bean);
        return "success";
    }

    public String fetchPriceCheckReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String source = request.getParameter("source");
        String dest = request.getParameter("dest");
        this.inquiryReport = new InquiryDao().fetchPriceCheckReport(this.im, bean, source, dest);
        return "success";
    }

    public String fetchPriceCheckReport1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String source = request.getParameter("source");
        String dest = request.getParameter("dest");
        this.inquiryReport = new InquiryDao().fetchPriceCheckReport(this.im, bean, source, dest);
        return "success";
    }

    public String fetchPriceCheckReport123() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String source = request.getParameter("source");
        String dest = request.getParameter("dest");
        this.inquiryReport = new InquiryDao().fetchPriceCheckReport123(this.im, bean, source, dest);
        return "success";
    }

    public String enquiryCancel() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String inquiry_id = request.getParameter("inquiry_id");
        String status = new InquiryDao().enquiryCancel(this.im, bean, inquiry_id);
        return "success";
    }

    public static boolean isJobRunning() {
        return jobRunning;
    }

    public static void setJobRunning(boolean jobRunning) {
        Inquiry.jobRunning = jobRunning;
    }

    public String getSource12() {
        return this.source12;
    }

    public void setSource12(String source12) {
        this.source12 = source12;
    }

    public String getDest12() {
        return this.dest12;
    }

    public void setDest12(String dest12) {
        this.dest12 = dest12;
    }

    public String enquiryDone() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.source12 = request.getParameter("source");
        this.dest12 = request.getParameter("dest");
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String insert_pricing() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().insert_pricing(this.im, bean);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String insert_pricing_check() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().insert_pricing_check(this.im, bean);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String insert_pricing_check123() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().insert_pricing_check123(this.im, bean);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String fetchPricingReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().fetchPricingReport(this.im, bean);
        return "success";
    }

    public String fetchPricingReport1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().fetchPricingReport1(this.im, bean);
        return "success";
    }

    public String pricingCancel() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String pricing_id = request.getParameter("pricing_id");
        String status = new InquiryDao().pricingCancel(this.im, bean, pricing_id);
        return "success";
    }

    public String editPricing() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String pricing_id = request.getParameter("pricing_id");
        this.inquiryReport = new InquiryDao().editPricing(this.im, bean, pricing_id);
        int i = 0;
        while (i < this.inquiryReport.size()) {
            this.vendor = this.inquiryReport.get(i).getVendor();
            this.price_id = this.inquiryReport.get(i).getPricing_id();
            this.inq_id = this.inquiryReport.get(i).getInquiry_id();
            this.total = this.inquiryReport.get(i).getTotal();
            this.remark = this.inquiryReport.get(i).getRemark();
            this.datee = this.inquiryReport.get(i).getDate();
            ++i;
        }
        request.setAttribute("vendor", (Object)this.vendor);
        request.setAttribute("price_id", (Object)this.price_id);
        request.setAttribute("inq_id", (Object)this.inq_id);
        request.setAttribute("total", (Object)this.total);
        request.setAttribute("remark", (Object)this.remark);
        request.setAttribute("datee", (Object)this.datee);
        return "success";
    }

    public String update_pricing() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = null;
        try {
            status = new InquiryDao().update_pricing(this.im, bean);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String quotation() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.source12 = request.getParameter("pricing_id");
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.Report = new InquiryDao().Quotation_View_Print_griddeta(this.im, bean, this.source12);
        return "success";
    }

    public String quotation123() throws PrintException, InterruptedException, URISyntaxException, IOException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        this.print_file = request.getParameter("print_file");
        String skk = this.print_file.replace('\u0002', '/');
        skk = this.print_file.replace('?', '/');
        System.out.println("lllllllllllllllllllllll----------" + skk);
        System.out.println("ooooooooooooo----------   " + this.print_file);
        System.out.println("yyyyyyyyyyyyyyyyyyy--------" + this.im.getPrint_file12());
        BufferedInputStream is = new BufferedInputStream(new FileInputStream("D:/Naval/sample.pdf"));
        DocFlavor.INPUT_STREAM flavor = DocFlavor.INPUT_STREAM.PDF;
        PrintService service = PrintServiceLookup.lookupDefaultPrintService();
        DocPrintJob printJob = service.createPrintJob();
        printJob.addPrintJobListener(new JobCompleteMonitor());
        SimpleDoc doc = new SimpleDoc(is, flavor, null);
        HashPrintRequestAttributeSet attributes = new HashPrintRequestAttributeSet();
        attributes.add(new Destination(new URI("file:C:/aa/myfile.ps")));
        printJob.print(doc, attributes);
        while (jobRunning) {
            Thread.sleep(1000L);
        }
        ((InputStream)is).close();
        return "success";
    }

    public String insert_quotation() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().insert_quotation(this.im, bean);
        String qtno = this.im.getQuotation_no();
        System.out.println("Qu::" + qtno);
        this.Report = new InquiryDao().Quotation_View_Print(this.im, bean, qtno);
        this.Report1 = new InquiryDao().Quotation_View_Print1(this.im, bean, qtno);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String fetchQuotationReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().fetchQuotationReport(this.im, bean);
        return "success";
    }

    public String quotation_view() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String quotation_no = request.getParameter("quotation_no");
        this.inquiryReport = new InquiryDao().viewQuotation(this.im, bean, quotation_no);
        int i = 0;
        while (i < this.inquiryReport.size()) {
            this.vendor = this.inquiryReport.get(i).getName();
            this.price_id = this.inquiryReport.get(i).getAddress();
            this.inq_id = this.inquiryReport.get(i).getQuotation_no();
            this.total = this.inquiryReport.get(i).getTotal();
            this.remark = this.inquiryReport.get(i).getContact_no();
            this.datee = this.inquiryReport.get(i).getDate();
            this.payterm = this.inquiryReport.get(i).getPayterm();
            this.ref = this.inquiryReport.get(i).getReference();
            this.kind = this.inquiryReport.get(i).getKind_attn();
            ++i;
        }
        request.setAttribute("vendor", (Object)this.vendor);
        request.setAttribute("price_id", (Object)this.price_id);
        request.setAttribute("inq_id", (Object)this.inq_id);
        request.setAttribute("total", (Object)this.total);
        request.setAttribute("remark", (Object)this.remark);
        request.setAttribute("datee", (Object)this.datee);
        request.setAttribute("payterm", (Object)this.payterm);
        request.setAttribute("reference", (Object)this.ref);
        request.setAttribute("kind_attn", (Object)this.kind);
        return "success";
    }

    public String update_quotation() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = null;
        try {
            status = new InquiryDao().update_quotation(this.im, bean);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String quotation_print() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String qtno = request.getParameter("quotation_no");
        this.Report = new InquiryDao().Quotation_View_Print(this.im, bean, qtno);
        this.Report1 = new InquiryDao().Quotation_View_Print1(this.im, bean, qtno);
        return "success";
    }

    public String quotationCancel() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String quotation_no = request.getParameter("quotation_no");
        String status = new InquiryDao().quotationCancel(this.im, bean, quotation_no);
        return "success";
    }

    public String revise_Quotation() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String revise_Quotation1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().revise_Quotation1(this.im, bean);
        return "success";
    }

    public String quotation_print1() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String qtno = request.getParameter("quotation_no");
        String rno = request.getParameter("rno");
        this.Report = new InquiryDao().Re_Quotation_View_Print(this.im, bean, qtno, rno);
        this.Report1 = new InquiryDao().Re_Quotation_View_Print1(this.im, bean, qtno, rno);
        return "success";
    }

    public String quotationFinal() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String quotationFinal1() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().quotationFinal(this.im, bean);
        return "success";
    }

    public String order() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String p_id = request.getParameter("pricing_id");
        this.inquiryReport = new InquiryDao().fetchPricingDetails(this.im, bean, p_id);
        return "success";
    }

    public String Add_New_Rate() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().Add_New_Rate(this.im, bean);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("already")) {
            return "already";
        }
        return "fail";
    }

    public String insert_order() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().insert_order(this.im, bean);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String fetchOrderReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().fetchOrderReport(this.im, bean);
        return "success";
    }

    public String orderCancel() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String order_id = request.getParameter("order_id");
        String status = new InquiryDao().orderCancel(this.im, bean, order_id);
        return "success";
    }

    public String EditRateMaster() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String rateid = request.getParameter("rateid");
        this.im = new InquiryDao().EditRateMaster(this.im, bean, rateid);
        System.out.println("LR:" + this.im.getId());
        return "success";
    }

    public String orderEdit() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String order_id = request.getParameter("order_id");
        this.im = new InquiryDao().orderEdit(this.im, bean, order_id);
        System.out.println("LR:" + this.im.getLr_no());
        return "success";
    }

    public String orderUpdate() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().orderUpdate(this.im, bean);
        return "success";
    }

    public String vehicleChange() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String order_id = request.getParameter("order_id");
        this.im = new InquiryDao().vehicleChange(this.im, bean, order_id);
        return "success";
    }

    public String vehicleChangeSuccess() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().vehicleChangeSuccess(this.im, bean);
        return "success";
    }

    public String orderLr() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String order_id = request.getParameter("order_id");
        String lr_no = request.getParameter("lr_no");
        this.im = new InquiryDao().orderLr(this.im, bean, order_id, lr_no);
        return "success";
    }

    public String orderLrCommon() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String deliveryAlertReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.inquiryReport = new InquiryDao().deliveryAlertReport(this.im, bean);
        return "success";
    }

    public String Add_New_Location() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String loc = request.getParameter("name");
        this.response1 = new InquiryDao().insertLocationInfo(loc);
        System.out.println("<<<<" + this.response1);
        if (this.response1.equalsIgnoreCase("already")) {
            return "already";
        }
        if (this.response1.equalsIgnoreCase("success")) {
            return "success";
        }
        return "fail";
    }

    public String Add_New_Transporter() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String name = request.getParameter("name");
        String mobile = request.getParameter("mobile");
        this.response1 = new InquiryDao().Add_New_Transporter(name, mobile);
        System.out.println("<<<<" + this.response1);
        if (this.response1.equalsIgnoreCase("already")) {
            return "already";
        }
        if (this.response1.equalsIgnoreCase("success")) {
            return "success";
        }
        return "fail";
    }

    public String fetchSchemeDetails() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String autoinvoice = request.getParameter("lr");
        String msg = "";
        try {
            this.im = new InquiryDao().FetchSchemeDetails(autoinvoice);
            System.out.println("Size:" + this.im.getSchemeid1().size());
            msg = this.im.getSchemeid1().size() > 0 ? "success" : "nodata";
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return msg;
    }

    public String assignCommonInvoice() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String lr = request.getParameter("lr_no");
        System.out.println("LR:" + lr);
        this.response1 = new job_card_dao().getnvnumber(bean);
        this.im = new InquiryDao().assignCommonInvoice(this.im, lr, this.response1, bean);
        return "success";
    }

    public String assignPIInvoice() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String lr = request.getParameter("lr_no");
        System.out.println("LR:" + lr);
        this.response1 = new job_card_dao().getPInvnumber(bean);
        this.im = new InquiryDao().assignPIInvoice(this.im, lr, this.response1, bean);
        return "success";
    }

    public String commonInvoiceSubmit() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        double total = 0.0;
        total = new InquiryDao().commonInvoiceSubmit12312322(this.im, bean);
        String status = new InquiryDao().commonInvoiceSubmit(this.im, bean, total);
        double ssk = Double.parseDouble(request.getParameter("total12"));
        this.Report2 = new InquiryDao().commonInvoiceSubmit123(this.im, bean);
        this.Report3 = new InquiryDao().commonInvoiceSubmit123123(this.im, bean);
        this.expenceseamount = String.valueOf(total);
        this.issueamount = String.valueOf(total + ssk);
        if (status.equals("success")) {
            int j1 = 0;
            while (j1 < this.im.getAa().length) {
                InquiryBean ib1 = new InquiryBean();
                if (this.im.getHh()[j1].equals(this.im.getAa()[j1])) {
                    ib1.setAa1(this.im.getHh()[j1]);
                } else {
                    ib1.setAa1(String.valueOf(this.im.getAa()[j1]) + " (" + this.im.getHh()[j1] + ")");
                }
                ib1.setBb1(this.im.getBb()[j1]);
                ib1.setCc1(this.im.getCc()[j1]);
                ib1.setDd1(this.im.getDd()[j1]);
                ib1.setEe1(this.im.getEe()[j1]);
                ib1.setFf1(this.im.getFf()[j1]);
                ib1.setGg1(this.im.getGg()[j1]);
                ib1.setIi1(this.im.getIi()[j1]);
                this.invoicebean_1.add(ib1);
                ++j1;
            }
            try {
                String WholeNumber = "";
                String Decimal = "";
                String StringOfOne = this.issueamount;
                boolean isDecimal = false;
                int decimalIndex = StringOfOne.lastIndexOf(".");
                if (decimalIndex >= 0) {
                    WholeNumber = StringOfOne.substring(0, decimalIndex);
                    Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                    isDecimal = true;
                } else {
                    WholeNumber = this.issueamount;
                }
                if (isDecimal) {
                    String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                    this.im.setAmountinwords(this.captializeAllFirstLetter(temp));
                } else {
                    String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.issueamount)) + "  Only";
                    String kkk = this.captializeAllFirstLetter(temp);
                    System.out.println("jjjjjjj------" + kkk);
                    this.im.setAmountinwords(kkk);
                }
            }
            catch (Exception e) {
                System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
            }
            return "success";
        }
        return "fail";
    }

    String captializeAllFirstLetter(String name) {
        char[] array = name.toCharArray();
        array[0] = Character.toUpperCase(array[0]);
        int i = 1;
        while (i < array.length) {
            if (Character.isWhitespace(array[i - 1])) {
                array[i] = Character.toUpperCase(array[i]);
            }
            ++i;
        }
        return new String(array);
    }

    public String commonInvoiceUpdate() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        double total = 0.0;
        total = new InquiryDao().commonInvoiceSubmit12312322(this.im, bean);
        String status = new InquiryDao().commonInvoiceUpdate(this.im, bean, total);
        this.Report2 = new InquiryDao().commonInvoiceSubmit123(this.im, bean);
        this.Report3 = new InquiryDao().commonInvoiceSubmit123123(this.im, bean);
        total = new InquiryDao().commonInvoiceSubmit12312322(this.im, bean);
        total = (double)Math.round(total * 100.0) / 100.0;
        String ssk = new InquiryDao().commonInvoicelrno(this.im, bean);
        String[] kkk = ssk.split("~");
        double aa = Double.parseDouble(kkk[0]);
        double bb = Double.parseDouble(kkk[1]);
        this.im.setLr_amount(String.valueOf(aa));
        this.expenceseamount = String.valueOf(total);
        this.issueamount = String.valueOf(bb);
        if (status.equals("success")) {
            int j1 = 0;
            while (j1 < this.im.getAa().length) {
                InquiryBean ib1 = new InquiryBean();
                if (this.im.getHh()[j1].equals(this.im.getAa()[j1])) {
                    ib1.setAa1(this.im.getHh()[j1]);
                } else {
                    ib1.setAa1(String.valueOf(this.im.getAa()[j1]) + " (" + this.im.getHh()[j1] + ")");
                }
                ib1.setBb1(this.im.getBb()[j1]);
                ib1.setCc1(this.im.getCc()[j1]);
                ib1.setDd1(this.im.getDd()[j1]);
                ib1.setEe1(this.im.getEe()[j1]);
                ib1.setFf1(this.im.getFf()[j1]);
                ib1.setGg1(this.im.getGg()[j1]);
                ib1.setIi1(this.im.getIi()[j1]);
                this.invoicebean_1.add(ib1);
                ++j1;
            }
            try {
                String WholeNumber = "";
                String Decimal = "";
                String StringOfOne = this.issueamount;
                boolean isDecimal = false;
                int decimalIndex = StringOfOne.lastIndexOf(".");
                if (decimalIndex >= 0) {
                    WholeNumber = StringOfOne.substring(0, decimalIndex);
                    Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                    isDecimal = true;
                } else {
                    WholeNumber = this.issueamount;
                }
                if (isDecimal) {
                    String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                    this.im.setAmountinwords(temp.toUpperCase());
                } else {
                    String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.issueamount)) + "  only";
                    String kkkk = this.captializeAllFirstLetter(temp);
                    System.out.println("jjjjjjj------" + kkkk);
                    this.im.setAmountinwords(kkkk);
                }
            }
            catch (Exception e) {
                System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
            }
            return "success";
        }
        return "fail";
    }

    public String pi_commonInvoiceUpdate() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().pi_commonInvoiceUpdate(this.im, bean);
        this.Report2 = new InquiryDao().commonInvoiceSubmit123(this.im, bean);
        double total = 0.0;
        this.Report3 = new InquiryDao().commonInvoiceSubmit123123(this.im, bean);
        total = new InquiryDao().commonInvoiceSubmit12312322(this.im, bean);
        total = (double)Math.round(total * 100.0) / 100.0;
        String ssk = new InquiryDao().pi_commonInvoicelrno(this.im, bean);
        String[] kkk = ssk.split("~");
        double aa = Double.parseDouble(kkk[0]);
        double bb = Double.parseDouble(kkk[1]);
        this.im.setLr_amount(String.valueOf(aa));
        this.expenceseamount = String.valueOf(total);
        this.issueamount = String.valueOf(bb);
        if (status.equals("success")) {
            int j1 = 0;
            while (j1 < this.im.getAa().length) {
                InquiryBean ib1 = new InquiryBean();
                if (this.im.getHh()[j1].equals(this.im.getAa()[j1])) {
                    ib1.setAa1(this.im.getHh()[j1]);
                } else {
                    ib1.setAa1(String.valueOf(this.im.getAa()[j1]) + " (" + this.im.getHh()[j1] + ")");
                }
                ib1.setBb1(this.im.getBb()[j1]);
                ib1.setCc1(this.im.getCc()[j1]);
                ib1.setDd1(this.im.getDd()[j1]);
                ib1.setEe1(this.im.getEe()[j1]);
                ib1.setFf1(this.im.getFf()[j1]);
                ib1.setGg1(this.im.getGg()[j1]);
                ib1.setIi1(this.im.getIi()[j1]);
                this.invoicebean_1.add(ib1);
                ++j1;
            }
            try {
                String WholeNumber = "";
                String Decimal = "";
                String StringOfOne = this.issueamount;
                boolean isDecimal = false;
                int decimalIndex = StringOfOne.lastIndexOf(".");
                if (decimalIndex >= 0) {
                    WholeNumber = StringOfOne.substring(0, decimalIndex);
                    Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                    isDecimal = true;
                } else {
                    WholeNumber = this.issueamount;
                }
                if (isDecimal) {
                    String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                    this.im.setAmountinwords(temp.toUpperCase());
                } else {
                    String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.issueamount)) + "  only";
                    String kkkk = this.captializeAllFirstLetter(temp);
                    System.out.println("jjjjjjj------" + kkkk);
                    this.im.setAmountinwords(kkkk);
                }
            }
            catch (Exception e) {
                System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
            }
            return "success";
        }
        return "fail";
    }

    public String commonInvoiceUpdate12() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = "success";
        this.Report2 = new InquiryDao().commonInvoiceSubmit123(this.im, bean);
        double total = 0.0;
        this.Report3 = new InquiryDao().commonInvoiceSubmit123123(this.im, bean);
        total = new InquiryDao().commonInvoiceSubmit12312322(this.im, bean);
        total = (double)Math.round(total * 100.0) / 100.0;
        String ssk = new InquiryDao().commonInvoicelrno(this.im, bean);
        String[] kkk = ssk.split("~");
        double aa = Double.parseDouble(kkk[0]);
        double bb = Double.parseDouble(kkk[1]);
        this.im.setLr_amount(String.valueOf(aa));
        this.expenceseamount = String.valueOf(total);
        this.issueamount = String.valueOf(bb);
        if (status.equals("success")) {
            int j1 = 0;
            while (j1 < this.im.getAa().length) {
                InquiryBean ib1 = new InquiryBean();
                if (this.im.getHh()[j1].equals(this.im.getAa()[j1])) {
                    ib1.setAa1(this.im.getHh()[j1]);
                } else {
                    ib1.setAa1(String.valueOf(this.im.getAa()[j1]) + " (" + this.im.getHh()[j1] + ")");
                }
                ib1.setBb1(this.im.getBb()[j1]);
                ib1.setCc1(this.im.getCc()[j1]);
                ib1.setDd1(this.im.getDd()[j1]);
                ib1.setEe1(this.im.getEe()[j1]);
                ib1.setFf1(this.im.getFf()[j1]);
                ib1.setGg1(this.im.getGg()[j1]);
                ib1.setIi1(this.im.getIi()[j1]);
                this.invoicebean_1.add(ib1);
                ++j1;
            }
            try {
                String WholeNumber = "";
                String Decimal = "";
                String StringOfOne = this.issueamount;
                boolean isDecimal = false;
                int decimalIndex = StringOfOne.lastIndexOf(".");
                if (decimalIndex >= 0) {
                    WholeNumber = StringOfOne.substring(0, decimalIndex);
                    Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                    isDecimal = true;
                } else {
                    WholeNumber = this.issueamount;
                }
                if (isDecimal) {
                    String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                    this.im.setAmountinwords(temp.toUpperCase());
                } else {
                    String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.issueamount)) + "  only";
                    String kkkk = this.captializeAllFirstLetter(temp);
                    System.out.println("jjjjjjj------" + kkkk);
                    this.im.setAmountinwords(kkkk);
                }
            }
            catch (Exception e) {
                System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
            }
            return "success";
        }
        return "fail";
    }

    public String pi_commonInvoiceUpdate12() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = "success";
        this.Report2 = new InquiryDao().commonInvoiceSubmit123_pi(this.im, bean);
        double total = 0.0;
        this.Report3 = new InquiryDao().commonInvoiceSubmit123123(this.im, bean);
        total = new InquiryDao().commonInvoiceSubmit12312322(this.im, bean);
        total = (double)Math.round(total * 100.0) / 100.0;
        String ssk = new InquiryDao().pi_commonInvoicelrno(this.im, bean);
        String[] kkk = ssk.split("~");
        double aa = Double.parseDouble(kkk[0]);
        double bb = Double.parseDouble(kkk[1]);
        this.im.setLr_amount(String.valueOf(aa));
        this.expenceseamount = String.valueOf(total);
        this.issueamount = String.valueOf(bb);
        if (status.equals("success")) {
            int j1 = 0;
            while (j1 < this.im.getAa().length) {
                InquiryBean ib1 = new InquiryBean();
                if (this.im.getHh()[j1].equals(this.im.getAa()[j1])) {
                    ib1.setAa1(this.im.getHh()[j1]);
                } else {
                    ib1.setAa1(String.valueOf(this.im.getAa()[j1]) + " (" + this.im.getHh()[j1] + ")");
                }
                ib1.setBb1(this.im.getBb()[j1]);
                ib1.setCc1(this.im.getCc()[j1]);
                ib1.setDd1(this.im.getDd()[j1]);
                ib1.setEe1(this.im.getEe()[j1]);
                ib1.setFf1(this.im.getFf()[j1]);
                ib1.setGg1(this.im.getGg()[j1]);
                ib1.setIi1(this.im.getIi()[j1]);
                this.invoicebean_1.add(ib1);
                ++j1;
            }
            try {
                String WholeNumber = "";
                String Decimal = "";
                String StringOfOne = this.issueamount;
                boolean isDecimal = false;
                int decimalIndex = StringOfOne.lastIndexOf(".");
                if (decimalIndex >= 0) {
                    WholeNumber = StringOfOne.substring(0, decimalIndex);
                    Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                    isDecimal = true;
                } else {
                    WholeNumber = this.issueamount;
                }
                if (isDecimal) {
                    String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                    this.im.setAmountinwords(temp.toUpperCase());
                } else {
                    String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.issueamount)) + "  only";
                    String kkkk = this.captializeAllFirstLetter(temp);
                    System.out.println("jjjjjjj------" + kkkk);
                    this.im.setAmountinwords(kkkk);
                }
            }
            catch (Exception e) {
                System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
            }
            return "success";
        }
        return "fail";
    }

    public String manualsmssend() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new InquiryDao().manualsmssend_order(this.im, bean);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String commonInvoicePISubmit() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        String status = new InquiryDao().commonInvoicePISubmit(this.im, bean);
        double ssk = Double.parseDouble(request.getParameter("total12"));
        this.Report2 = new InquiryDao().commonInvoiceSubmit123(this.im, bean);
        double total = 0.0;
        this.Report3 = new InquiryDao().commonInvoiceSubmit123123(this.im, bean);
        total = new InquiryDao().commonInvoiceSubmit12312322(this.im, bean);
        this.expenceseamount = String.valueOf(total);
        this.issueamount = String.valueOf(total + ssk);
        if (status.equals("success")) {
            int j1 = 0;
            while (j1 < this.im.getAa().length) {
                InquiryBean ib1 = new InquiryBean();
                if (this.im.getHh()[j1].equals(this.im.getAa()[j1])) {
                    ib1.setAa1(this.im.getHh()[j1]);
                } else {
                    ib1.setAa1(String.valueOf(this.im.getAa()[j1]) + " (" + this.im.getHh()[j1] + ")");
                }
                ib1.setBb1(this.im.getBb()[j1]);
                ib1.setCc1(this.im.getCc()[j1]);
                ib1.setDd1(this.im.getDd()[j1]);
                ib1.setEe1(this.im.getEe()[j1]);
                ib1.setFf1(this.im.getFf()[j1]);
                ib1.setGg1(this.im.getGg()[j1]);
                ib1.setIi1(this.im.getIi()[j1]);
                this.invoicebean_1.add(ib1);
                ++j1;
            }
            try {
                String WholeNumber = "";
                String Decimal = "";
                String StringOfOne = this.issueamount;
                boolean isDecimal = false;
                int decimalIndex = StringOfOne.lastIndexOf(".");
                if (decimalIndex >= 0) {
                    WholeNumber = StringOfOne.substring(0, decimalIndex);
                    Decimal = String.valueOf(StringOfOne.substring(decimalIndex + 1, StringOfOne.length())) + StringOfOne.substring(StringOfOne.length());
                    isDecimal = true;
                } else {
                    WholeNumber = this.issueamount;
                }
                if (isDecimal) {
                    String temp = " " + AmtInWord.getAmtInWord(Integer.parseInt(WholeNumber));
                    this.im.setAmountinwords(this.captializeAllFirstLetter(temp));
                } else {
                    String temp = " " + EnglishNumberToWords.convert(Integer.parseInt(this.issueamount)) + "  Only";
                    String kkk = this.captializeAllFirstLetter(temp);
                    System.out.println("jjjjjjj------" + kkk);
                    this.im.setAmountinwords(kkk);
                }
            }
            catch (Exception e) {
                System.out.println("Error: IFC_P_Pedidos_Action  in Print3:" + e.getMessage());
            }
            return "success";
        }
        return "fail";
    }

    public void setSession(Map<String, Object> arg0) {
    }

    public List<InquiryBean> getInquiryReport() {
        return this.inquiryReport;
    }

    public void setInquiryReport(List<InquiryBean> inquiryReport) {
        this.inquiryReport = inquiryReport;
    }

    public InquiryBean getIm() {
        return this.im;
    }

    public void setIm(InquiryBean im) {
        this.im = im;
    }

    public void setServletRequest(HttpServletRequest arg0) {
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getVendor() {
        return this.vendor;
    }

    public void setVendor(String vendor) {
        this.vendor = vendor;
    }

    public String getPrice_id() {
        return this.price_id;
    }

    public void setPrice_id(String price_id) {
        this.price_id = price_id;
    }

    public String getInq_id() {
        return this.inq_id;
    }

    public void setInq_id(String inq_id) {
        this.inq_id = inq_id;
    }

    public String getTotal() {
        return this.total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getDatee() {
        return this.datee;
    }

    public void setDatee(String datee) {
        this.datee = datee;
    }

    public InquiryBean getModel() {
        return this.im;
    }

    public List<InquiryBean> getReport() {
        return this.Report;
    }

    public void setReport(List<InquiryBean> report) {
        this.Report = report;
    }

    public List<InquiryBean> getReport1() {
        return this.Report1;
    }

    public void setReport1(List<InquiryBean> report1) {
        this.Report1 = report1;
    }

    public String getAmt() {
        return this.amt;
    }

    public void setAmt(String amt) {
        this.amt = amt;
    }

    public HttpServletRequest getRequest() {
        return this.request;
    }

    public void setRequest(HttpServletRequest request) {
        this.request = request;
    }

    public String getPricing_id() {
        return this.pricing_id;
    }

    public void setPricing_id(String pricing_id) {
        this.pricing_id = pricing_id;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getSrc_contact_person() {
        return this.src_contact_person;
    }

    public void setSrc_contact_person(String src_contact_person) {
        this.src_contact_person = src_contact_person;
    }

    public String getSrc_contact_no() {
        return this.src_contact_no;
    }

    public void setSrc_contact_no(String src_contact_no) {
        this.src_contact_no = src_contact_no;
    }

    public String getCustomer_name() {
        return this.customer_name;
    }

    public void setCustomer_name(String customer_name) {
        this.customer_name = customer_name;
    }

    public String getAddress() {
        return this.address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMobile_no() {
        return this.mobile_no;
    }

    public void setMobile_no(String mobile_no) {
        this.mobile_no = mobile_no;
    }

    public String getDest_contact_person() {
        return this.dest_contact_person;
    }

    public void setDest_contact_person(String dest_contact_person) {
        this.dest_contact_person = dest_contact_person;
    }

    public String getDest_contact_no() {
        return this.dest_contact_no;
    }

    public void setDest_contact_no(String dest_contact_no) {
        this.dest_contact_no = dest_contact_no;
    }

    public String getShipstate() {
        return this.shipstate;
    }

    public void setShipstate(String shipstate) {
        this.shipstate = shipstate;
    }

    public String getShipgstn() {
        return this.shipgstn;
    }

    public void setShipgstn(String shipgstn) {
        this.shipgstn = shipgstn;
    }

    public String getShipadd() {
        return this.shipadd;
    }

    public void setShipadd(String shipadd) {
        this.shipadd = shipadd;
    }

    public String getShipname() {
        return this.shipname;
    }

    public void setShipname(String shipname) {
        this.shipname = shipname;
    }

    public String getEbillno() {
        return this.ebillno;
    }

    public void setEbillno(String ebillno) {
        this.ebillno = ebillno;
    }

    public String getInvoiceno() {
        return this.invoiceno;
    }

    public void setInvoiceno(String invoiceno) {
        this.invoiceno = invoiceno;
    }

    public String getRoute() {
        return this.route;
    }

    public void setRoute(String route) {
        this.route = route;
    }

    public String getDelevery_date() {
        return this.delevery_date;
    }

    public void setDelevery_date(String delevery_date) {
        this.delevery_date = delevery_date;
    }

    public String getDelivery_time() {
        return this.delivery_time;
    }

    public void setDelivery_time(String delivery_time) {
        this.delivery_time = delivery_time;
    }

    public String getVehicle_type() {
        return this.vehicle_type;
    }

    public void setVehicle_type(String vehicle_type) {
        this.vehicle_type = vehicle_type;
    }

    public String getTotal_weight() {
        return this.total_weight;
    }

    public void setTotal_weight(String total_weight) {
        this.total_weight = total_weight;
    }

    public String getInquiry_id() {
        return this.inquiry_id;
    }

    public void setInquiry_id(String inquiry_id) {
        this.inquiry_id = inquiry_id;
    }

    public String getResponse1() {
        return this.response1;
    }

    public void setResponse1(String response1) {
        this.response1 = response1;
    }

    public List<InquiryBean> getInvoicebean_1() {
        return this.invoicebean_1;
    }

    public void setInvoicebean_1(List<InquiryBean> invoicebean_1) {
        this.invoicebean_1 = invoicebean_1;
    }

    public String getPayterm() {
        return this.payterm;
    }

    public void setPayterm(String payterm) {
        this.payterm = payterm;
    }

    private static class JobCompleteMonitor
    extends PrintJobAdapter {
        private JobCompleteMonitor() {
        }

        @Override
        public void printJobCompleted(PrintJobEvent jobEvent) {
            System.out.println("Job completed");
            jobRunning = false;
        }
    }
}

