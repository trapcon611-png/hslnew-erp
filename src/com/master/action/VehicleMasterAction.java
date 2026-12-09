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

import com.master.dao.VehicleMasterDao;
import com.master.model.DriverModel;
import com.master.model.VehicleModel;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import org.apache.commons.io.FileUtils;
import org.apache.struts2.ServletActionContext;

public class VehicleMasterAction
extends ActionSupport
implements ModelDriven {
    private VehicleModel vehiclemodel = new VehicleModel();
    private List<VehicleModel> vehicleDetails = new ArrayList<VehicleModel>();
    private File road_tax_photo;
    private File fitness_tax_photo;
    private File permit_tax_photo;
    private File puc_photo;
    private File servicing_photo;
    private File insurance_photo;
    private File[] photo;
    private String[] photoFileName;
    private String[] photoContentType;

    public File[] getPhoto() {
        return this.photo;
    }

    public void setPhoto(File[] photo) {
        this.photo = photo;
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

    public File getRoad_tax_photo() {
        return this.road_tax_photo;
    }

    public void setRoad_tax_photo(File road_tax_photo) {
        this.road_tax_photo = road_tax_photo;
    }

    public File getFitness_tax_photo() {
        return this.fitness_tax_photo;
    }

    public void setFitness_tax_photo(File fitness_tax_photo) {
        this.fitness_tax_photo = fitness_tax_photo;
    }

    public File getPermit_tax_photo() {
        return this.permit_tax_photo;
    }

    public void setPermit_tax_photo(File permit_tax_photo) {
        this.permit_tax_photo = permit_tax_photo;
    }

    public File getPuc_photo() {
        return this.puc_photo;
    }

    public void setPuc_photo(File puc_photo) {
        this.puc_photo = puc_photo;
    }

    public File getServicing_photo() {
        return this.servicing_photo;
    }

    public void setServicing_photo(File servicing_photo) {
        this.servicing_photo = servicing_photo;
    }

    public File getInsurance_photo() {
        return this.insurance_photo;
    }

    public void setInsurance_photo(File insurance_photo) {
        this.insurance_photo = insurance_photo;
    }

    public List<VehicleModel> getVehicleDetails() {
        return this.vehicleDetails;
    }

    public void setVehicleDetails(List<VehicleModel> vehicleDetails) {
        this.vehicleDetails = vehicleDetails;
    }

    public void setVehiclemodel(VehicleModel vehiclemodel) {
        this.vehiclemodel = vehiclemodel;
    }

    public VehicleModel getVehiclemodel() {
        return this.vehiclemodel;
    }

    public void setVehiclemodel(DriverModel drivermodel) {
        this.vehiclemodel = this.vehiclemodel;
    }

    public String insert_vehicle_details() {
        int i = 0;
        try {
            i = new VehicleMasterDao().insert_vehicle_Details(this.vehiclemodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        if (i == -1) {
            return "already";
        }
        try {
            HttpServletRequest request = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
            ServletContext context = ServletActionContext.getServletContext();
            String filePath = ServletActionContext.getServletContext().getRealPath("/").concat("images");
            String ss = "";
            int i1 = 0;
            while (i1 < this.photo.length) {
                File uploadedFile = this.photo[i1];
                String fileName = this.photoFileName[i1];
                System.out.println("file name: " + fileName);
                try {
                    if (i1 == 0) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Road-Tax-Photo(1).png";
                    } else if (i1 == 1) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Fitness-Tax-Photo(1).png";
                    } else if (i1 == 2) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Permit-Tax-Photo(1).png";
                    } else if (i1 == 3) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "PUC-Photo(1).png";
                    } else if (i1 == 4) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Servicing-Photo(1).png";
                    } else if (i1 == 5) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Insurance-Photo(1).png";
                    }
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

    public String update_vehicle_details() {
        HttpServletRequest request1 = (HttpServletRequest)ActionContext.getContext().get("com.opensymphony.xwork2.dispatcher.HttpServletRequest");
        ServletContext context = ServletActionContext.getServletContext();
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_vehicle = request.getParameter("vehicle_id");
        System.out.println("update:" + update_vehicle);
        System.out.println("vehicle no is : " + this.vehiclemodel.getVehicle_no());
        int i = new VehicleMasterDao().update_vehicle_details(this.vehiclemodel, update_vehicle);
        try {
            String filePath = ServletActionContext.getServletContext().getRealPath("/").concat("images");
            String ss = "";
            int i1 = 0;
            while (i1 < this.photo.length) {
                File uploadedFile = this.photo[i1];
                String fileName = this.photoFileName[i1];
                System.out.println("file name: " + fileName);
                try {
                    if (i1 == 0) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Road-Tax-Photo(1).png";
                    } else if (i1 == 1) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Fitness-Tax-Photo(1).png";
                    } else if (i1 == 2) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Permit-Tax-Photo(1).png";
                    } else if (i1 == 3) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "PUC-Photo(1).png";
                    } else if (i1 == 4) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Servicing-Photo(1).png";
                    } else if (i1 == 5) {
                        ss = String.valueOf(this.vehiclemodel.getVehicle_no()) + "-" + "Insurance-Photo(1).png";
                    }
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

    public String fetchVehicleAlertDetails() {
        this.vehicleDetails = new VehicleMasterDao().fetchVehicleAlertDetails();
        System.out.println("size: " + this.vehicleDetails.size());
        if (this.vehicleDetails.size() > 0) {
            return "success";
        }
        return "fail";
    }

    public Object getModel() {
        return this.vehiclemodel;
    }
}

