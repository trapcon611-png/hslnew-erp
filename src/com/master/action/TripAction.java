/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  freemarker.core.ParseException
 *  javax.servlet.ServletContext
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.commons.io.FileUtils
 *  org.apache.struts2.ServletActionContext
 *  org.apache.struts2.interceptor.ServletRequestAware
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.master.action;

import com.login.loginModel.userinfo;
import com.master.dao.TripDao;
import com.master.model.TripModel;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import freemarker.core.ParseException;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.io.FileUtils;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.interceptor.ServletRequestAware;
import org.apache.struts2.interceptor.SessionAware;

public class TripAction
extends ActionSupport
implements ServletRequestAware,
SessionAware,
ModelDriven<TripModel> {
    private TripModel tripModel = new TripModel();
    private List<TripModel> tripDetails;
    private TripModel tripModel1 = new TripModel();
    private String from_date;
    private String to_date;
    private String finalbalancecredit;
    private String finalbalancedebit;
    private String initialbalstore;
    private String initialbalaccounts;
    private String finalbalanccecredit;
    private String finalbalanccedebit;
    private String initialbalance;
    private String finalbalance;
    private String readyos;
    private String taxos;
    private String update_product;
    private File[] photo;
    private String[] photoFileName;
    private String[] photoContentType;
    private String imageFileName;
    private File image;
    private String totaldebit;
    private String totalcredit;
    private String dealer_id;
    private String dealerid1;
    private String dealerid2;
    private String fromdate;
    private String todate;
    private String companyname;
    private String storecredit;
    private String storedebit;
    private String accountscredit;
    private String accountsdebit;
    private String accountsbalance;
    private String storebalance;
    private String storetransfer;
    private String accountstransfer;
    private String cashgiventosir;
    private String cashgiventosir2;
    private String path1;
    HttpServletRequest request = ServletActionContext.getRequest();
    HttpServletRequest request2;

    public String getUpdate_product() {
        return this.update_product;
    }

    public void setUpdate_product(String update_product) {
        this.update_product = update_product;
    }

    public String getImageFileName() {
        return this.imageFileName;
    }

    public void setImageFileName(String imageFileName) {
        this.imageFileName = imageFileName;
    }

    public File getImage() {
        return this.image;
    }

    public void setImage(File image) {
        this.image = image;
    }

    public String[] getPhotoFileName() {
        return this.photoFileName;
    }

    public void setPhotoFileName(String[] photoFileName) {
        this.photoFileName = photoFileName;
    }

    public String[] getPhotoContentType() {
        return this.photoContentType;
    }

    public void setPhotoContentType(String[] photoContentType) {
        this.photoContentType = photoContentType;
    }

    public File[] getPhoto() {
        return this.photo;
    }

    public void setPhoto(File[] photo) {
        this.photo = photo;
    }

    public String getPath1() {
        return this.path1;
    }

    public void setPath1(String path1) {
        this.path1 = path1;
    }

    public HttpServletRequest getRequest2() {
        return this.request2;
    }

    public void setRequest2(HttpServletRequest request2) {
        this.request2 = request2;
    }

    public String execute() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String add_emp() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        System.out.println("11hiiii....");
        return "success";
    }

    public String insert_trip_details() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = 0;
        try {
            i = new TripDao().insert_trip_Details(this.tripModel, bean);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteissueamount() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_product_id = request.getParameter("product_id");
        int i = new TripDao().deleteissueamount(this.tripModel, delete_product_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String update_amount_issue_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = new TripDao().update_amount_issue_details(this.tripModel);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchTripDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().fetchTripDetails(this.tripModel, bean);
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String amount_issueProductMasterDetails() {
        this.tripDetails = new TripDao().amountDetails();
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateamountissue() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String product_id = request.getParameter("product_id");
        System.out.println("update--------" + product_id);
        this.tripDetails = new TripDao().updateamountissue(this.tripModel, product_id);
        System.out.println(this.tripDetails.size());
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchAmountIssueDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().fetchAmountIssueDetails(this.tripModel, this.from_date, this.to_date, bean);
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchAmountIssueDetails1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String fetchExpenseDetails1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String fetchExpenseDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        this.tripDetails = new TripDao().fetchExpenseDetails(from_date, to_date, this.tripModel, bean);
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String lrForm() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String lrForm1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String amtIssueForm() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String tripIssueForm() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String tripIssueForm1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String tripIssueForm11() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String inv = request.getParameter("inv");
        request.setAttribute("inv", (Object)inv);
        return "success";
    }

    public String tripIssueForm2() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String expenseForm() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripModel = new TripDao().getVoucherNo();
        System.out.println(this.tripModel.getVoucher_no());
        if (this.tripModel.getVoucher_no() != null) {
            return "success";
        }
        return "fail";
    }

    public String updowninsert() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String status = new TripDao().insertUpdownDetails(this.tripModel, bean);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String fetchUpDownDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().fetchUpDownDetails(this.tripModel, bean);
        System.out.println("Size -- -- - " + this.tripDetails.size());
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String lrinsert() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String rep = new TripDao().insertLRDetails(this.tripModel, bean);
        if (rep.equals("success")) {
            return "success";
        }
        return "error";
    }

    public String getno() {
        int size = 3;
        StringBuilder generatedToken = new StringBuilder();
        try {
            SecureRandom number = SecureRandom.getInstance("SHA1PRNG");
            int i = 0;
            while (i < size) {
                generatedToken.append(number.nextInt(9));
                ++i;
            }
        }
        catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        }
        String s1 = generatedToken.toString();
        return s1;
    }

    public String deliveryinsert() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        try {
            this.request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
            ServletContext context = ServletActionContext.getServletContext();
            System.out.println("11123");
            String d = context.getRealPath("/").concat("PathologyReport");
            System.out.println("11134>:" + d);
            System.out.println("111355>:");
            System.out.println("1113477:" + this.imageFileName);
            String ss = this.getno().concat(this.imageFileName);
            File dfile = new File(d, ss);
            System.out.println("111366:" + ss);
            try {
                FileUtils.copyFile((File)this.image, (File)dfile);
                System.out.println("111388:");
            }
            catch (IOException e) {
                System.out.println("error:");
                e.printStackTrace();
            }
            this.path1 = "PathologyReport\\" + ss;
            System.out.println("Action Path 1:" + this.path1);
            this.tripModel.setPath2(this.path1);
            System.out.println("Action Path 222:" + this.path1);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        String rep = new TripDao().deliveryinsert(this.tripModel, bean);
        if (rep.equals("success")) {
            return "success";
        }
        return "error";
    }

    public String piinsert() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        try {
            this.request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
            ServletContext context = ServletActionContext.getServletContext();
            System.out.println("11123");
            String d = context.getRealPath("/").concat("PathologyReport");
            System.out.println("11134>:" + d);
            System.out.println("111355>:");
            System.out.println("1113477:" + this.imageFileName);
            String ss = this.getno().concat(this.imageFileName);
            File dfile = new File(d, ss);
            System.out.println("111366:" + ss);
            try {
                FileUtils.copyFile((File)this.image, (File)dfile);
                System.out.println("111388:");
            }
            catch (IOException e) {
                System.out.println("error:");
                e.printStackTrace();
            }
            this.path1 = "PathologyReport\\" + ss;
            System.out.println("Action Path 1:" + this.path1);
            this.tripModel.setPath2(this.path1);
            System.out.println("Action Path 222:" + this.path1);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        String rep = new TripDao().pininsert(this.tripModel, bean);
        if (rep.equals("success")) {
            return "success";
        }
        return "error";
    }

    public String amtissueinsert() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String status = new TripDao().insertAmtIssueDetails(this.tripModel, bean);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String tripissueinsert() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String status = new TripDao().insertTripIssueDetails(this.tripModel, bean);
        System.out.println("status: " + status);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("insufficient")) {
            return "insufficient";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String tripissueinsert1() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String status = new TripDao().insertTripIssueDetails1(this.tripModel, bean);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("insufficient")) {
            return "insufficient";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String tripissueinsert11() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String status = new TripDao().insertTripIssueDetails11(this.tripModel, bean);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("insufficient")) {
            return "insufficient";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String tripissueinsert2() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String status = new TripDao().insertTripIssueDetails2(this.tripModel, bean);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("insufficient")) {
            return "insufficient";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String expenseinsert() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String status = new TripDao().insertExpenseDetails(this.tripModel, bean);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String fetchLRDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().fetchLRDetails(this.tripModel, bean);
        System.out.println("Size -- -- - " + this.tripDetails.size());
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String newfetchLRDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().newfetchLRDetails(this.tripModel, bean);
        System.out.println("Size -- -- - " + this.tripDetails.size());
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchTripExpensesDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        System.out.println("from date ---  " + this.from_date);
        this.tripDetails = new TripDao().fetchTripExpensesDetails(this.tripModel, this.from_date, this.to_date, bean);
        System.out.println("Size -- -- - " + this.tripDetails.size());
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchTripIssueDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().fetchTripIssueDetails(this.tripModel, this.from_date, this.to_date, bean);
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchUpdownIssueDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        System.out.println("from date ---  " + this.from_date);
        this.tripDetails = new TripDao().fetchUpdownIssueDetails(this.tripModel, this.from_date, this.to_date, bean);
        System.out.println("Size -- -- - " + this.tripDetails.size());
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String printLR() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String lr = request.getParameter("lr_number");
        this.tripModel1 = new TripDao().fetchorderLrView(this.tripModel1, bean, lr);
        this.tripDetails = new TripDao().fetchorderLrView1(this.tripModel, lr, bean);
        System.out.println("Count:" + this.tripModel1.getSn());
        return "success";
    }

    public String printInvoice() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String printID() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        return "success";
    }

    public String fetchTripExpensesDetails1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String fetchTripIssueDetails1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String fetchUpdownIssueDetails1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String managerLedgerReport() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String emp_name = request.getParameter("emp_name");
        String from_date = request.getParameter("from_date");
        String to_date = request.getParameter("to_date");
        this.tripDetails = new TripDao().fetchManagerLedger(emp_name, from_date, to_date, bean);
        System.out.println("Size -- -- - " + this.tripDetails.size());
        String response = this.tripDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String managerLedgerReport1() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String Transporter_Credit_Advance_Reportv() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String supervisor_Credit_Advance_Reportv() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String daily_Cash_Advance_Reportv() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String escalation_Advance_Reportv() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String Transporter_Credit_Advance_Report_Submitv() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().Transporter_Credit_Advance_Report_submitv(this.tripModel, bean);
        System.out.println("ddddd------" + this.tripDetails.size());
        int i = 0;
        while (i < this.tripDetails.size()) {
            this.finalbalancedebit = this.tripDetails.get(i).getFinalbalancedebit();
            this.finalbalancecredit = this.tripDetails.get(i).getFinalbalancecredit();
            this.initialbalance = this.tripDetails.get(i).getInitialbalance();
            this.finalbalance = this.tripDetails.get(i).getFinalbalance();
            String s = "";
            try {
                s = this.tripModel.getDealer_id();
            }
            catch (Exception e) {
                s = "";
            }
            ++i;
        }
        System.out.println("aaaaaa----" + this.finalbalancedebit);
        System.out.println("bbbbbb----" + this.finalbalancecredit);
        this.request2.setAttribute("finalbalancedebit", (Object)this.finalbalancedebit);
        this.request2.setAttribute("finalbalancecredit", (Object)this.finalbalancecredit);
        this.request2.setAttribute("initialbalance", (Object)this.initialbalance);
        this.request2.setAttribute("finalbalance", (Object)this.finalbalance);
        this.request2.setAttribute("dealerid1", (Object)this.dealerid1);
        if (this.tripDetails != null) {
            return "success";
        }
        return "error";
    }

    public String supervisor_Credit_Advance_Report_Submitv() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().supervisor_Credit_Advance_Report_submitv(this.tripModel, bean);
        int i = 0;
        while (i < this.tripDetails.size()) {
            this.finalbalancedebit = this.tripDetails.get(i).getFinalbalancedebit();
            this.finalbalancecredit = this.tripDetails.get(i).getFinalbalancecredit();
            this.initialbalance = this.tripDetails.get(i).getInitialbalance();
            this.finalbalance = this.tripDetails.get(i).getFinalbalance();
            String s = "";
            try {
                s = this.tripModel.getDealer_id();
                s = s.substring(s.indexOf("(") + 1);
                s = s.substring(0, s.indexOf(")"));
            }
            catch (Exception e) {
                s = "";
            }
            this.dealerid1 = this.tripDetails.get(i).getDelader();
            this.fromdate = this.tripDetails.get(i).getFrom_date();
            this.todate = this.tripDetails.get(i).getTo_date();
            ++i;
        }
        if (this.finalbalancecredit != null) {
            this.request.setAttribute("finalbalancecredit", (Object)this.finalbalancecredit);
        }
        if (this.finalbalancedebit != null) {
            this.request.setAttribute("finalbalancedebit", (Object)this.finalbalancedebit);
        }
        try {
            if (this.initialbalance != null) {
                this.request.setAttribute("initialbalance", (Object)this.initialbalance);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (this.finalbalance != null) {
                this.request.setAttribute("finalbalance", (Object)this.finalbalance);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (this.readyos != null) {
            this.request.setAttribute("readyos", (Object)this.readyos);
        }
        if (this.taxos != null) {
            this.request.setAttribute("taxos", (Object)this.taxos);
        }
        if (this.totaldebit != null) {
            this.request.setAttribute("totaldebit", (Object)this.totaldebit);
        }
        if (this.totalcredit != null) {
            this.request.setAttribute("totalcredit", (Object)this.totalcredit);
        }
        if (this.dealerid1 != null) {
            this.request.setAttribute("dealerid1", (Object)this.dealerid1);
        }
        if (this.from_date != null) {
            this.request.setAttribute("fromdate", (Object)this.from_date);
        }
        if (this.to_date != null) {
            this.request.setAttribute("todate", (Object)this.to_date);
        }
        if (this.tripDetails != null) {
            return "success";
        }
        return "error";
    }

    public String daily_Cash_Credit_Advance_Report_Submitv() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().daily_Cash_Credit_Advance_Report_submitv(this.tripModel, bean);
        if (this.tripDetails != null) {
            return "success";
        }
        return "error";
    }

    public String escalation_Report_Submitv() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().escalation_Report_Submitv(this.tripModel, bean);
        if (this.tripDetails != null) {
            return "success";
        }
        return "error";
    }

    public String Driver_Credit_Advance_Reportv() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String Driver_Credit_Advance_Report_Submitv() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().Driver_Credit_Advance_Report_submitv(this.tripModel, bean);
        int i = 0;
        while (i < this.tripDetails.size()) {
            this.finalbalancedebit = this.tripDetails.get(i).getFinalbalancedebit();
            this.finalbalancecredit = this.tripDetails.get(i).getFinalbalancecredit();
            this.initialbalance = this.tripDetails.get(i).getInitialbalance();
            this.finalbalance = this.tripDetails.get(i).getFinalbalance();
            System.out.println("finalbalancedebit: " + this.finalbalancedebit);
            System.out.println("finalbalance: " + this.finalbalance);
            System.out.println("initialbalance: " + this.initialbalance);
            String s = "";
            try {
                s = this.tripModel.getDealer_id();
                s = s.substring(s.indexOf("(") + 1);
                s = s.substring(0, s.indexOf(")"));
            }
            catch (Exception e) {
                s = "";
            }
            this.dealerid1 = this.tripDetails.get(i).getDelader();
            this.fromdate = this.tripDetails.get(i).getFrom_date();
            this.todate = this.tripDetails.get(i).getTo_date();
            ++i;
        }
        if (this.finalbalancecredit != null) {
            this.request.setAttribute("finalbalancecredit", (Object)this.finalbalancecredit);
        }
        if (this.finalbalancedebit != null) {
            this.request.setAttribute("finalbalancedebit", (Object)this.finalbalancedebit);
        }
        try {
            if (this.initialbalance != null) {
                this.request.setAttribute("initialbalance", (Object)this.initialbalance);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (this.finalbalance != null) {
                this.request.setAttribute("finalbalance", (Object)this.finalbalance);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (this.readyos != null) {
            this.request.setAttribute("readyos", (Object)this.readyos);
        }
        if (this.taxos != null) {
            this.request.setAttribute("taxos", (Object)this.taxos);
        }
        if (this.totaldebit != null) {
            this.request.setAttribute("totaldebit", (Object)this.totaldebit);
        }
        if (this.totalcredit != null) {
            this.request.setAttribute("totalcredit", (Object)this.totalcredit);
        }
        if (this.dealerid1 != null) {
            this.request.setAttribute("dealerid1", (Object)this.dealerid1);
        }
        if (this.from_date != null) {
            this.request.setAttribute("fromdate", (Object)this.from_date);
        }
        if (this.to_date != null) {
            this.request.setAttribute("todate", (Object)this.to_date);
        }
        if (this.tripDetails != null) {
            return "success";
        }
        return "error";
    }

    public String Customer_Credit_Advance_Reportv() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String Customer_Credit_Advance_Reportv123() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String Customer_Credit_Advance_Report_Submitv() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().Customer_Credit_Advance_Report_submitv(this.tripModel, bean);
        int i = 0;
        while (i < this.tripDetails.size()) {
            this.finalbalancedebit = this.tripDetails.get(i).getFinalbalancedebit();
            this.finalbalancecredit = this.tripDetails.get(i).getFinalbalancecredit();
            this.initialbalance = this.tripDetails.get(i).getInitialbalance();
            this.finalbalance = this.tripDetails.get(i).getFinalbalance();
            String s = "";
            try {
                s = this.tripModel.getDealer_id();
            }
            catch (Exception e) {
                s = "";
            }
            ++i;
        }
        System.out.println("aaaaaa----" + this.finalbalancedebit);
        System.out.println("bbbbbb----" + this.finalbalancecredit);
        this.request2.setAttribute("finalbalancedebit", (Object)this.finalbalancedebit);
        this.request2.setAttribute("finalbalancecredit", (Object)this.finalbalancecredit);
        this.request2.setAttribute("initialbalance", (Object)this.initialbalance);
        this.request2.setAttribute("finalbalance", (Object)this.finalbalance);
        this.request2.setAttribute("dealerid1", (Object)this.dealerid1);
        if (this.tripDetails != null) {
            return "success";
        }
        return "error";
    }

    public String Customer_Credit_Advance_Report_Submitv123() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        System.out.println("aaaaaaaaaaaaaaaa");
        this.tripDetails = new TripDao().Customer_Credit_Advance_Report_submitv123(this.tripModel, bean);
        System.out.println("sssssssssssssss---" + this.tripDetails.size());
        if (this.tripDetails != null) {
            return "success";
        }
        return "error";
    }

    public String Manager_Credit_Advance_Reportv() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String Manager_Credit_Advance_Report_Submitv() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().Manager_Credit_Advance_Report_submitv(this.tripModel, bean);
        int i = 0;
        while (i < this.tripDetails.size()) {
            this.finalbalancedebit = this.tripDetails.get(i).getFinalbalancedebit();
            this.finalbalancecredit = this.tripDetails.get(i).getFinalbalancecredit();
            this.initialbalance = this.tripDetails.get(i).getInitialbalance();
            this.finalbalance = this.tripDetails.get(i).getFinalbalance();
            System.out.println("finalbalancedebit: " + this.finalbalancedebit);
            System.out.println("finalbalance: " + this.finalbalance);
            System.out.println("initialbalance: " + this.initialbalance);
            String s = "";
            try {
                s = this.tripModel.getDealer_id();
                s = s.substring(s.indexOf("(") + 1);
                s = s.substring(0, s.indexOf(")"));
            }
            catch (Exception e) {
                s = "";
            }
            this.dealerid1 = this.tripDetails.get(i).getDelader();
            this.fromdate = this.tripDetails.get(i).getFrom_date();
            this.todate = this.tripDetails.get(i).getTo_date();
            ++i;
        }
        if (this.finalbalancecredit != null) {
            this.request.setAttribute("finalbalancecredit", (Object)this.finalbalancecredit);
        }
        if (this.finalbalancedebit != null) {
            this.request.setAttribute("finalbalancedebit", (Object)this.finalbalancedebit);
        }
        try {
            if (this.initialbalance != null) {
                this.request.setAttribute("initialbalance", (Object)this.initialbalance);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            if (this.finalbalance != null) {
                this.request.setAttribute("finalbalance", (Object)this.finalbalance);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (this.readyos != null) {
            this.request.setAttribute("readyos", (Object)this.readyos);
        }
        if (this.taxos != null) {
            this.request.setAttribute("taxos", (Object)this.taxos);
        }
        if (this.totaldebit != null) {
            this.request.setAttribute("totaldebit", (Object)this.totaldebit);
        }
        if (this.totalcredit != null) {
            this.request.setAttribute("totalcredit", (Object)this.totalcredit);
        }
        if (this.dealerid1 != null) {
            this.request.setAttribute("dealerid1", (Object)this.dealerid1);
        }
        if (this.from_date != null) {
            this.request.setAttribute("fromdate", (Object)this.from_date);
        }
        if (this.to_date != null) {
            this.request.setAttribute("todate", (Object)this.to_date);
        }
        if (this.tripDetails != null) {
            return "success";
        }
        return "error";
    }

    public String aa() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String orderLrView() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String lr = request.getParameter("lr_number");
        this.tripModel1 = new TripDao().fetchorderLrView(this.tripModel1, bean, lr);
        this.tripDetails = new TripDao().fetchorderLrView1(this.tripModel, lr, bean);
        System.out.println("Count:" + this.tripModel1.getSn());
        return "success";
    }

    public String orderLrViewaabb() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String lr = request.getParameter("lr_number");
        this.tripDetails = new TripDao().fetchorderLrView1ccdd(this.tripModel1, lr, bean);
        return "success";
    }

    public String delivery_done() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String lr = request.getParameter("lr_number");
        this.tripModel1 = new TripDao().delivery_done(this.tripModel1, bean, lr);
        this.tripDetails = new TripDao().delivery_done1(this.tripModel, lr, bean);
        return "success";
    }

    public String lrupdate() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String rep = new TripDao().updateLRDetails(this.tripModel, bean);
        if (rep.equals("success")) {
            return "success";
        }
        return "error";
    }

    public String lrCancel() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String lr_number = request.getParameter("lr_number");
        String ss = new TripDao().lrCancel(this.tripModel, lr_number, bean);
        if (ss.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String insert_status() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String ss = new TripDao().insert_status(this.tripModel, bean);
        this.tripDetails = new TripDao().fetchLRDetails(this.tripModel, bean);
        if (ss.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String insert_chitchat() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String ss = new TripDao().insert_chitchat(this.tripModel, bean);
        this.tripDetails = new TripDao().fetchLRDetails(this.tripModel, bean);
        if (ss.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String insert_amt() throws SQLException, ParseException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String response = new TripDao().insert_amt(this.tripModel, bean);
        System.out.println("response" + response);
        response = response.equals("Already") ? "Already" : (response.equals("success") ? "success" : "fail");
        return response;
    }

    public String InsertCustCreditDebit() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        String status = new TripDao().insertcustcreditdebitnote(this.tripModel, bean);
        String recpco = this.tripModel.getVoucher_no();
        System.out.println(recpco);
        if (status.equals("success")) {
            return "success";
        }
        return "fail";
    }

    public String CustCreditNoteReport() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        new TripDao();
        this.tripDetails = TripDao.fetchCreditDebitNoteCust(this.tripModel);
        return "success";
    }

    public String SupCreditNoteReport() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        new TripDao();
        this.tripDetails = TripDao.fetchCreditDebitNoteSup(this.tripModel);
        return "success";
    }

    public String insertlradvanceform() throws SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String status = new TripDao().insertLrAdvanceform(this.tripModel, bean);
        System.out.println("status: " + status);
        if (status.equals("success")) {
            return "success";
        }
        if (status.equals("insufficient")) {
            return "insufficient";
        }
        if (status.equals("Already")) {
            return "Already";
        }
        return "error";
    }

    public String vendor_Credit_Advance_Reportv() throws IOException, SQLException {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        return "success";
    }

    public String vendor_Credit_Advance_Report_Submitv() throws Exception {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        this.tripDetails = new TripDao().vendor_Credit_Advance_Report_submitv(this.tripModel, bean);
        int i = 0;
        while (i < this.tripDetails.size()) {
            this.finalbalancedebit = this.tripDetails.get(i).getFinalbalancedebit();
            this.finalbalancecredit = this.tripDetails.get(i).getFinalbalancecredit();
            this.initialbalance = this.tripDetails.get(i).getInitialbalance();
            this.finalbalance = this.tripDetails.get(i).getFinalbalance();
            String s = "";
            try {
                s = this.tripModel.getDealer_id();
            }
            catch (Exception e) {
                s = "";
            }
            ++i;
        }
        System.out.println("aaaaaa----" + this.finalbalancedebit);
        System.out.println("bbbbbb----" + this.finalbalancecredit);
        this.request2.setAttribute("finalbalancedebit", (Object)this.finalbalancedebit);
        this.request2.setAttribute("finalbalancecredit", (Object)this.finalbalancecredit);
        this.request2.setAttribute("initialbalance", (Object)this.initialbalance);
        this.request2.setAttribute("finalbalance", (Object)this.finalbalance);
        this.request2.setAttribute("dealerid1", (Object)this.dealerid1);
        if (this.tripDetails != null) {
            return "success";
        }
        return "error";
    }

    public TripModel getModel() {
        return this.tripModel;
    }

    public String getFinalbalancecredit() {
        return this.finalbalancecredit;
    }

    public void setFinalbalancecredit(String finalbalancecredit) {
        this.finalbalancecredit = finalbalancecredit;
    }

    public String getFinalbalancedebit() {
        return this.finalbalancedebit;
    }

    public void setFinalbalancedebit(String finalbalancedebit) {
        this.finalbalancedebit = finalbalancedebit;
    }

    public String getInitialbalstore() {
        return this.initialbalstore;
    }

    public void setInitialbalstore(String initialbalstore) {
        this.initialbalstore = initialbalstore;
    }

    public String getInitialbalaccounts() {
        return this.initialbalaccounts;
    }

    public void setInitialbalaccounts(String initialbalaccounts) {
        this.initialbalaccounts = initialbalaccounts;
    }

    public String getFinalbalanccecredit() {
        return this.finalbalanccecredit;
    }

    public void setFinalbalanccecredit(String finalbalanccecredit) {
        this.finalbalanccecredit = finalbalanccecredit;
    }

    public String getFinalbalanccedebit() {
        return this.finalbalanccedebit;
    }

    public void setFinalbalanccedebit(String finalbalanccedebit) {
        this.finalbalanccedebit = finalbalanccedebit;
    }

    public String getInitialbalance() {
        return this.initialbalance;
    }

    public void setInitialbalance(String initialbalance) {
        this.initialbalance = initialbalance;
    }

    public String getFinalbalance() {
        return this.finalbalance;
    }

    public void setFinalbalance(String finalbalance) {
        this.finalbalance = finalbalance;
    }

    public String getReadyos() {
        return this.readyos;
    }

    public void setReadyos(String readyos) {
        this.readyos = readyos;
    }

    public String getTaxos() {
        return this.taxos;
    }

    public void setTaxos(String taxos) {
        this.taxos = taxos;
    }

    public String getTotaldebit() {
        return this.totaldebit;
    }

    public void setTotaldebit(String totaldebit) {
        this.totaldebit = totaldebit;
    }

    public String getTotalcredit() {
        return this.totalcredit;
    }

    public void setTotalcredit(String totalcredit) {
        this.totalcredit = totalcredit;
    }

    public String getDealer_id() {
        return this.dealer_id;
    }

    public void setDealer_id(String dealer_id) {
        this.dealer_id = dealer_id;
    }

    public String getDealerid1() {
        return this.dealerid1;
    }

    public void setDealerid1(String dealerid1) {
        this.dealerid1 = dealerid1;
    }

    public String getDealerid2() {
        return this.dealerid2;
    }

    public void setDealerid2(String dealerid2) {
        this.dealerid2 = dealerid2;
    }

    public String getFromdate() {
        return this.fromdate;
    }

    public void setFromdate(String fromdate) {
        this.fromdate = fromdate;
    }

    public String getTodate() {
        return this.todate;
    }

    public void setTodate(String todate) {
        this.todate = todate;
    }

    public String getCompanyname() {
        return this.companyname;
    }

    public void setCompanyname(String companyname) {
        this.companyname = companyname;
    }

    public String getStorecredit() {
        return this.storecredit;
    }

    public void setStorecredit(String storecredit) {
        this.storecredit = storecredit;
    }

    public String getStoredebit() {
        return this.storedebit;
    }

    public void setStoredebit(String storedebit) {
        this.storedebit = storedebit;
    }

    public String getAccountscredit() {
        return this.accountscredit;
    }

    public void setAccountscredit(String accountscredit) {
        this.accountscredit = accountscredit;
    }

    public String getAccountsdebit() {
        return this.accountsdebit;
    }

    public void setAccountsdebit(String accountsdebit) {
        this.accountsdebit = accountsdebit;
    }

    public String getAccountsbalance() {
        return this.accountsbalance;
    }

    public void setAccountsbalance(String accountsbalance) {
        this.accountsbalance = accountsbalance;
    }

    public String getStorebalance() {
        return this.storebalance;
    }

    public void setStorebalance(String storebalance) {
        this.storebalance = storebalance;
    }

    public String getStoretransfer() {
        return this.storetransfer;
    }

    public void setStoretransfer(String storetransfer) {
        this.storetransfer = storetransfer;
    }

    public String getAccountstransfer() {
        return this.accountstransfer;
    }

    public void setAccountstransfer(String accountstransfer) {
        this.accountstransfer = accountstransfer;
    }

    public String getCashgiventosir() {
        return this.cashgiventosir;
    }

    public void setCashgiventosir(String cashgiventosir) {
        this.cashgiventosir = cashgiventosir;
    }

    public String getCashgiventosir2() {
        return this.cashgiventosir2;
    }

    public void setCashgiventosir2(String cashgiventosir2) {
        this.cashgiventosir2 = cashgiventosir2;
    }

    public String getFrom_date() {
        return this.from_date;
    }

    public void setFrom_date(String from_date) {
        this.from_date = from_date;
    }

    public String getTo_date() {
        return this.to_date;
    }

    public void setTo_date(String to_date) {
        this.to_date = to_date;
    }

    public TripModel getTripModel() {
        return this.tripModel;
    }

    public void setTripModel(TripModel tripModel) {
        this.tripModel = tripModel;
    }

    public TripModel getTripModel1() {
        return this.tripModel1;
    }

    public void setTripModel1(TripModel tripModel1) {
        this.tripModel1 = tripModel1;
    }

    public List<TripModel> getTripDetails() {
        return this.tripDetails;
    }

    public void setTripDetails(List<TripModel> tripDetails) {
        this.tripDetails = tripDetails;
    }

    public HttpServletRequest getRequest() {
        return this.request;
    }

    public void setRequest(HttpServletRequest request) {
        this.request = request;
    }

    public void setSession(Map<String, Object> arg0) {
    }

    public void setServletRequest(HttpServletRequest request2) {
        this.request2 = request2;
    }
}

