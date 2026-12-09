/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionContext
 *  com.opensymphony.xwork2.ActionSupport
 *  com.opensymphony.xwork2.ModelDriven
 *  javax.servlet.http.HttpServletRequest
 *  org.apache.struts2.ServletActionContext
 */
package com.master.action;

import com.login.loginModel.userinfo;
import com.master.dao.EmployeeMasterDAO;
import com.master.model.DriverModel;
import com.master.model.EmployeeMasterModel;
import com.master.model.VehicleModel;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class EmployeeMasterAction
extends ActionSupport
implements ModelDriven {
    private EmployeeMasterModel employeeModel = new EmployeeMasterModel();
    private DriverModel drivermodel = new DriverModel();
    private VehicleModel vehiclemodel = new VehicleModel();
    private List<EmployeeMasterModel> fetchEmployeeDetails;

    public VehicleModel getVehiclemodel() {
        return this.vehiclemodel;
    }

    public void setVehiclemodel(VehicleModel vehiclemodel) {
        this.vehiclemodel = vehiclemodel;
    }

    public DriverModel getDrivermodel() {
        return this.drivermodel;
    }

    public void setDrivermodel(DriverModel drivermodel) {
        this.drivermodel = drivermodel;
    }

    public EmployeeMasterModel getEmployeeModel() {
        return this.employeeModel;
    }

    public void setEmployeeModel(EmployeeMasterModel employeeModel) {
        this.employeeModel = employeeModel;
    }

    public List<EmployeeMasterModel> getFetchEmployeeDetails() {
        return this.fetchEmployeeDetails;
    }

    public void setFetchEmployeeDetails(List<EmployeeMasterModel> fetchEmployeeDetails) {
        this.fetchEmployeeDetails = fetchEmployeeDetails;
    }

    public String insert_employee_details() {
        int i = 0;
        try {
            i = new EmployeeMasterDAO().insert_employee_Details(this.employeeModel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        if (i == -1) {
            return "already";
        }
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String insert_driver_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        System.out.println(this.drivermodel.getDriver_name());
        int i = 0;
        try {
            i = new EmployeeMasterDAO().insert_driver_Details(this.drivermodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String insert_vehicle_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = 0;
        try {
            i = new EmployeeMasterDAO().insert_vehicle_Details(this.vehiclemodel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String insert_route_details() {
        int i = 0;
        try {
            i = new EmployeeMasterDAO().insert_employee_Details(this.employeeModel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String insert_product_details() {
        int i = 0;
        try {
            i = new EmployeeMasterDAO().insert_employee_Details(this.employeeModel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String insert_transport_details() {
        int i = 0;
        try {
            i = new EmployeeMasterDAO().insert_employee_Details(this.employeeModel);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("i in action :" + i);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchEmployeeDetails() {
        this.fetchEmployeeDetails = new EmployeeMasterDAO().fetchEmployeeDetails(this.employeeModel);
        System.out.println("fetchEmployeeDetails:" + this.fetchEmployeeDetails.size());
        String response = this.fetchEmployeeDetails != null ? "success" : "fail";
        return response;
    }

    public String execute() {
        return "success";
    }

    public String driverMaster() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        System.out.println("Username::" + bean.getUsername());
        return "success";
    }

    public String vehicleMaster() {
        return "success";
    }

    public String cityMaster() {
        return "success";
    }

    public String routeMaster() {
        return "success";
    }

    public String productMaster() {
        return "success";
    }

    public String transportMaster() {
        return "success";
    }

    public String expenseMaster() {
        return "success";
    }

    public String update_employee_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_employee = request.getParameter("employee_id");
        System.out.println("update:" + update_employee);
        System.out.println("employee name : " + this.employeeModel.getEmployee_name());
        int i = new EmployeeMasterDAO().update_employee_details(this.employeeModel, update_employee);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.employeeModel;
    }
}

