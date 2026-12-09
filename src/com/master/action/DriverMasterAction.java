/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.ServletContext
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.commons.io.FileUtils
 *  org.apache.struts2.ServletActionContext
 */
package com.master.action;

import com.master.dao.DriverMasterDao;
import com.master.model.DriverModel;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.io.FileUtils;
import org.apache.struts2.ServletActionContext;

public class DriverMasterAction
extends ActionSupport
implements ModelDriven {
    private DriverModel drivermodel = new DriverModel();
    private File[] photo;
    private String[] photoFileName;
    private String[] photoContentType;
    private String tdays;
    private String tnet;
    private String gtded;
    private String gtgross = "";
    private String gtbonus = "";
    private String gtbbasic = "";
    private String gtptax = "";
    private String gtuniform = "";
    private String gtroom = "";
    private String gtadv = "";
    private String gfine = "";
    private String gother = "";
    List<DriverModel> drivermodeldetails = new ArrayList<DriverModel>();

    public String getTdays() {
        return this.tdays;
    }

    public void setTdays(String tdays) {
        this.tdays = tdays;
    }

    public String getTnet() {
        return this.tnet;
    }

    public void setTnet(String tnet) {
        this.tnet = tnet;
    }

    public String getGtded() {
        return this.gtded;
    }

    public void setGtded(String gtded) {
        this.gtded = gtded;
    }

    public String getGtgross() {
        return this.gtgross;
    }

    public void setGtgross(String gtgross) {
        this.gtgross = gtgross;
    }

    public String getGtbonus() {
        return this.gtbonus;
    }

    public void setGtbonus(String gtbonus) {
        this.gtbonus = gtbonus;
    }

    public String getGtbbasic() {
        return this.gtbbasic;
    }

    public void setGtbbasic(String gtbbasic) {
        this.gtbbasic = gtbbasic;
    }

    public String getGtptax() {
        return this.gtptax;
    }

    public void setGtptax(String gtptax) {
        this.gtptax = gtptax;
    }

    public String getGtuniform() {
        return this.gtuniform;
    }

    public void setGtuniform(String gtuniform) {
        this.gtuniform = gtuniform;
    }

    public String getGtroom() {
        return this.gtroom;
    }

    public void setGtroom(String gtroom) {
        this.gtroom = gtroom;
    }

    public String getGtadv() {
        return this.gtadv;
    }

    public void setGtadv(String gtadv) {
        this.gtadv = gtadv;
    }

    public String getGfine() {
        return this.gfine;
    }

    public void setGfine(String gfine) {
        this.gfine = gfine;
    }

    public String getGother() {
        return this.gother;
    }

    public void setGother(String gother) {
        this.gother = gother;
    }

    public List<DriverModel> getDrivermodeldetails() {
        return this.drivermodeldetails;
    }

    public void setDrivermodeldetails(List<DriverModel> drivermodeldetails) {
        this.drivermodeldetails = drivermodeldetails;
    }

    public DriverModel getDrivermodel() {
        return this.drivermodel;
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

    public void setDrivermodel(DriverModel drivermodel) {
        this.drivermodel = drivermodel;
    }

    public String insert_driver_details() {
        System.out.println(this.drivermodel.getDriver_name());
        int i = 0;
        try {
            i = new DriverMasterDao().insert_driver_Details(this.drivermodel, this.photo);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        if (i == -1) {
            return "already";
        }
        try {
            HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
            ServletContext context = ServletActionContext.getServletContext();
            String filePath = ServletActionContext.getServletContext().getRealPath("/").concat("images");
            System.out.println("Image Location:" + filePath);
            String ss = "";
            int i1 = 0;
            while (i1 < this.photo.length) {
                File uploadedFile = this.photo[i1];
                String fileName = this.photoFileName[i1];
                System.out.println("file name: " + fileName);
                try {
                    ss = i1 == 0 ? String.valueOf(this.drivermodel.getDriver_id()) + "Driver-Photo(1).png" : (i1 == 1 ? String.valueOf(this.drivermodel.getDriver_id()) + "Aadhar-Photo(1).png" : String.valueOf(this.drivermodel.getDriver_id()) + "License-Photo(1).png");
                    File fileToCreate = new File(filePath, ss);
                    FileUtils.copyFile((File)uploadedFile, (File)fileToCreate);
                }
                catch (IOException ex) {
                    System.out.println("Could not copy file " + fileName);
                    ex.printStackTrace();
                }
                ++i1;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public File[] getPhoto() {
        return this.photo;
    }

    public void setPhoto(File[] photo) {
        this.photo = photo;
    }

    public String update_driver_details() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        ServletContext context = ServletActionContext.getServletContext();
        String update_driver = request.getParameter("driver_id");
        System.out.println("update:" + update_driver);
        System.out.println("driver name is : " + this.drivermodel.getDriver_name());
        int i = new DriverMasterDao().update_driver_details(this.drivermodel, update_driver);
        try {
            String filePath = ServletActionContext.getServletContext().getRealPath("/").concat("images");
            System.out.println("Image Location:" + filePath);
            String ss = "";
            int i1 = 0;
            while (i1 < this.photo.length) {
                File uploadedFile = this.photo[i1];
                String fileName = this.photoFileName[i1];
                System.out.println("file name: " + fileName);
                try {
                    ss = i1 == 0 ? String.valueOf(this.drivermodel.getDriver_id()) + "Driver-Photo(1).png" : (i1 == 1 ? String.valueOf(this.drivermodel.getDriver_id()) + "Aadhar-Photo(1).png" : String.valueOf(this.drivermodel.getDriver_id()) + "License-Photo(1).png");
                    File fileToCreate = new File(filePath, ss);
                    FileUtils.copyFile((File)uploadedFile, (File)fileToCreate);
                }
                catch (IOException ex) {
                    System.out.println("Could not copy file " + fileName);
                    ex.printStackTrace();
                }
                ++i1;
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String salaryForm() {
        return "success";
    }

    public String driverSalaryInsert() {
        String response = "";
        int i = 0;
        try {
            i = new DriverMasterDao().insert_salary_Details(this.drivermodel);
            response = i > 0 ? "success" : "fail";
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return response;
    }

    public String salary_edit_delete_report() {
        this.drivermodeldetails = new DriverMasterDao().getSalaryReport();
        System.out.println("size: " + this.drivermodeldetails.size());
        return "success";
    }

    public String salary_report() {
        return "success";
    }

    public String salary_report1() {
        HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        ServletContext context = ServletActionContext.getServletContext();
        String month = request.getParameter("mnth");
        String year = request.getParameter("yr");
        System.out.println("month: " + month);
        System.out.println("year: " + year);
        this.drivermodeldetails = new DriverMasterDao().getSalaryDetails(month, year);
        System.out.println("size: " + this.drivermodeldetails.size());
        return "success";
    }

    public String submit_salary_report1() {
        String response = "";
        boolean i = false;
        try {
            response = new DriverMasterDao().submit_salary_Details(this.drivermodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return response;
    }

    public String fetchForSalaryUpdate() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String sal_id = request.getParameter("sal_id");
        this.drivermodeldetails = new DriverMasterDao().fetchForUpdateSalary(sal_id);
        System.out.println(this.drivermodeldetails.size());
        return "success";
    }

    public String updateSalaryDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        System.out.println("vehicle no is : " + this.drivermodel.getSal_id());
        int i = new DriverMasterDao().update_salary_details(this.drivermodel);
        if (i > 0) {
            return "success";
        }
        return "fail";
    }

    public String DeleteSalary() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String sal_id = request.getParameter("sal_id");
        int i = new DriverMasterDao().delete_salary_details(sal_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String edit_salary_generation() {
        this.drivermodeldetails = new DriverMasterDao().fetchSalaryGenerationEditDetails();
        System.out.println(this.drivermodeldetails.size());
        return "success";
    }

    public String edit_salary_generation1() {
        HttpServletRequest request = ServletActionContext.getRequest();
        Map session = ActionContext.getContext().getSession();
        String month = request.getParameter("mnth");
        String year = request.getParameter("yr");
        this.drivermodel.setMonth(month);
        this.drivermodel.setYear(year);
        this.drivermodeldetails = new DriverMasterDao().EditSalaryGenerate(this.drivermodel);
        System.out.println("Attendance Action........." + this.drivermodeldetails.size());
        try {
            if (this.drivermodeldetails.size() > 0) {
                this.tdays = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate11x();
                this.tnet = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getArea();
                this.gtded = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getAge();
                this.gtgross = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate12x();
                this.gtbonus = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate13x();
                this.gtbbasic = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate14x();
                this.gtptax = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate15x();
                this.gtuniform = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate16x();
                this.gtroom = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate17x();
                this.gtadv = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate18x();
                this.gfine = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate19x();
                this.gother = this.drivermodeldetails.get(this.drivermodeldetails.size() - 1).getDate20x();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        request.setAttribute("month", (Object)month);
        request.setAttribute("year", (Object)year);
        return "success";
    }

    public String submit_salary_report2() {
        System.out.println("Attendance Submit..........");
        System.out.println(">>>." + this.drivermodel.getDriver_id());
        String response = new DriverMasterDao().Salary_submit1(this.drivermodel);
        return response;
    }

    public String driverpayment() {
        return "success";
    }

    public String driverpayment1() {
        HttpServletRequest request = ServletActionContext.getRequest();
        Map session = ActionContext.getContext().getSession();
        String month = request.getParameter("mnth");
        String year = request.getParameter("yr");
        this.drivermodel.setMonth(month);
        this.drivermodel.setYear(year);
        System.out.println("month: " + month);
        System.out.println("year: " + year);
        this.drivermodeldetails = new DriverMasterDao().salary_payment_search(this.drivermodel);
        System.out.println("Attendance Action.........");
        System.out.println("SRSS_Bean: " + this.drivermodeldetails.size());
        request.setAttribute("month", (Object)month);
        request.setAttribute("year", (Object)year);
        return "success";
    }

    public String payment_submit() {
        Map session = ActionContext.getContext().getSession();
        System.out.println(">>>." + this.drivermodel.getDriver_id());
        String response = new DriverMasterDao().payment_submit(this.drivermodel);
        System.out.println("response" + response);
        return response;
    }

    public Object getModel() {
        return this.drivermodel;
    }
}

