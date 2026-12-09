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
import com.master.dao.CityMasterDao;
import com.master.dao.CustomerMasterDAO;
import com.master.dao.DesignationMasterDao;
import com.master.dao.DriverMasterDao;
import com.master.dao.EmployeeMasterDAO;
import com.master.dao.ProductMasterDao;
import com.master.dao.TransporterMasterDao;
import com.master.dao.VehicleMasterDao;
import com.master.model.CityModel;
import com.master.model.CustomerMasterModel;
import com.master.model.DesignationModel;
import com.master.model.DriverModel;
import com.master.model.EmployeeMasterModel;
import com.master.model.ProductModel;
import com.master.model.TransporterModel;
import com.master.model.VehicleModel;
import com.opensymphony.xwork2.ActionContext;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class CustomerMasterAction
extends ActionSupport
implements ModelDriven {
    private CustomerMasterModel customer_modal = new CustomerMasterModel();
    private CityModel city_modal = new CityModel();
    private DriverModel driver_model = new DriverModel();
    private VehicleModel vehicle_model = new VehicleModel();
    private String price;
    private ProductModel product_model = new ProductModel();
    private List<CustomerMasterModel> customerMasterDetails;
    private List<ProductModel> productMasterDetails;
    private List<ProductModel> expenseMasterDetails;
    private List<DesignationModel> designationMasterDetails;
    private List<TransporterModel> transporterMasterDetails;
    private List<CustomerMasterModel> fetchCustomerDetails;
    private List<CityModel> fetchCityDetails;
    private List<DriverModel> fetchDriverDetails;
    private List<VehicleModel> fetchVehicleDetails;
    private List<ProductModel> fetchProductDetails;
    private List<DesignationModel> fetchDesignationDetails;
    private List<EmployeeMasterModel> fetchEmployeeDetails;
    private List<TransporterModel> fetchTransporterDetails;
    private List<ProductModel> fetchExpenseDetails;
    private List<CityModel> cityMasterDetails;
    private List<CityModel> routeMasterDetails;
    private List<DriverModel> driverMasterDetails;
    private List<VehicleModel> vehicleMasterDetails;
    private String customer;

    public VehicleModel getVehicle_model() {
        return this.vehicle_model;
    }

    public void setVehicle_model(VehicleModel vehicle_model) {
        this.vehicle_model = vehicle_model;
    }

    public DriverModel getDriver_model() {
        return this.driver_model;
    }

    public void setDriver_model(DriverModel driver_model) {
        this.driver_model = driver_model;
    }

    public ProductModel getProduct_model() {
        return this.product_model;
    }

    public void setProduct_model(ProductModel product_model) {
        this.product_model = product_model;
    }

    public List<CityModel> getFetchCityDetails() {
        return this.fetchCityDetails;
    }

    public void setFetchCityDetails(List<CityModel> fetchCityDetails) {
        this.fetchCityDetails = fetchCityDetails;
    }

    public List<ProductModel> getProductMasterDetails() {
        return this.productMasterDetails;
    }

    public void setProductMasterDetails(List<ProductModel> productMasterDetails) {
        this.productMasterDetails = productMasterDetails;
    }

    public List<TransporterModel> getTransporterMasterDetails() {
        return this.transporterMasterDetails;
    }

    public void setTransporterMasterDetails(List<TransporterModel> transporterMasterDetails) {
        this.transporterMasterDetails = transporterMasterDetails;
    }

    public List<DesignationModel> getDesignationMasterDetails() {
        return this.designationMasterDetails;
    }

    public void setDesignationMasterDetails(List<DesignationModel> designationMasterDetails) {
        this.designationMasterDetails = designationMasterDetails;
    }

    public List<ProductModel> getExpenseMasterDetails() {
        return this.expenseMasterDetails;
    }

    public void setExpenseMasterDetails(List<ProductModel> expenseMasterDetails) {
        this.expenseMasterDetails = expenseMasterDetails;
    }

    public List<VehicleModel> getFetchVehicleDetails() {
        return this.fetchVehicleDetails;
    }

    public void setFetchVehicleDetails(List<VehicleModel> fetchVehicleDetails) {
        this.fetchVehicleDetails = fetchVehicleDetails;
    }

    public List<DriverModel> getFetchDriverDetails() {
        return this.fetchDriverDetails;
    }

    public void setFetchDriverDetails(List<DriverModel> fetchDriverDetails) {
        this.fetchDriverDetails = fetchDriverDetails;
    }

    public List<TransporterModel> getFetchTransporterDetails() {
        return this.fetchTransporterDetails;
    }

    public void setFetchTransporterDetails(List<TransporterModel> fetchTransporterDetails) {
        this.fetchTransporterDetails = fetchTransporterDetails;
    }

    public List<EmployeeMasterModel> getFetchEmployeeDetails() {
        return this.fetchEmployeeDetails;
    }

    public void setFetchEmployeeDetails(List<EmployeeMasterModel> fetchEmployeeDetails) {
        this.fetchEmployeeDetails = fetchEmployeeDetails;
    }

    public List<ProductModel> getFetchExpenseDetails() {
        return this.fetchExpenseDetails;
    }

    public void setFetchExpenseDetails(List<ProductModel> fetchExpenseDetails) {
        this.fetchExpenseDetails = fetchExpenseDetails;
    }

    public List<DesignationModel> getFetchDesignationDetails() {
        return this.fetchDesignationDetails;
    }

    public void setFetchDesignationDetails(List<DesignationModel> fetchDesignationDetails) {
        this.fetchDesignationDetails = fetchDesignationDetails;
    }

    public List<ProductModel> getFetchProductDetails() {
        return this.fetchProductDetails;
    }

    public void setFetchProductDetails(List<ProductModel> fetchProductDetails) {
        this.fetchProductDetails = fetchProductDetails;
    }

    public List<DriverModel> getDriverMasterDetails() {
        return this.driverMasterDetails;
    }

    public void setDriverMasterDetails(List<DriverModel> driverMasterDetails) {
        this.driverMasterDetails = driverMasterDetails;
    }

    public List<VehicleModel> getVehicleMasterDetails() {
        return this.vehicleMasterDetails;
    }

    public void setVehicleMasterDetails(List<VehicleModel> vehicleMasterDetails) {
        this.vehicleMasterDetails = vehicleMasterDetails;
    }

    public CityModel getCity_modal() {
        return this.city_modal;
    }

    public void setCity_modal(CityModel city_modal) {
        this.city_modal = city_modal;
    }

    public List<CityModel> getRouteMasterDetails() {
        return this.routeMasterDetails;
    }

    public void setRouteMasterDetails(List<CityModel> routeMasterDetails) {
        this.routeMasterDetails = routeMasterDetails;
    }

    public List<CityModel> getCityMasterDetails() {
        return this.cityMasterDetails;
    }

    public void setCityMasterDetails(List<CityModel> cityMasterDetails) {
        this.cityMasterDetails = cityMasterDetails;
    }

    public String getCustomer() {
        return this.customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public List<CustomerMasterModel> getFetchCustomerDetails() {
        return this.fetchCustomerDetails;
    }

    public void setFetchCustomerDetails(List<CustomerMasterModel> fetchCustomerDetails) {
        this.fetchCustomerDetails = fetchCustomerDetails;
    }

    public CustomerMasterModel getCustomer_modal() {
        return this.customer_modal;
    }

    public void setCustomer_modal(CustomerMasterModel customer_modal) {
        this.customer_modal = customer_modal;
    }

    public String execute() {
        return "success";
    }

    public String fetchCustomerforautofilled() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String customer_no = request.getParameter("customer_no");
        this.customer = new CustomerMasterDAO().fetchCustomerforautofilled(this.customer_modal, customer_no);
        System.out.println("customer:" + this.customer);
        return "success";
    }

    public String insert_customer_master_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        int i = new CustomerMasterDAO().insert_customer_master_details(this.customer_modal);
        String response = i > 0 ? "success" : (i == -1 ? "already" : "fail");
        return response;
    }

    public String fetchCustomerMasterDetails() {
        this.customerMasterDetails = new CustomerMasterDAO().fetchCustomerMasterDetails(this.customer_modal);
        String response = this.customerMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchCustDetails() {
        Map session = ActionContext.getContext().getSession();
        userinfo bean = new userinfo();
        bean = (userinfo)session.get("USER_PROFILE");
        HttpServletRequest request = ServletActionContext.getRequest();
        String name = request.getParameter("name");
        this.price = new CustomerMasterDAO().fetchCustDetails(name);
        return "success";
    }

    public String fetchCityMasterDetails() {
        this.cityMasterDetails = new CityMasterDao().fetchCityMasterDetails(this.city_modal);
        String response = this.cityMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchRouteMasterDetails() {
        this.routeMasterDetails = new CityMasterDao().fetchRouteMasterDetails(this.city_modal);
        System.out.println("Size -- -- - " + this.routeMasterDetails.size());
        String response = this.routeMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchResourceMasterDetails() {
        this.routeMasterDetails = new CityMasterDao().fetchResourceMasterDetails(this.city_modal);
        System.out.println("Size -- -- - " + this.routeMasterDetails.size());
        String response = this.routeMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchDriverMasterDetails() {
        this.driverMasterDetails = new DriverMasterDao().fetchDriverMasterDetails();
        System.out.println("Size -- -- - " + this.driverMasterDetails.size());
        String response = this.driverMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchVehicleMasterDetails() {
        this.vehicleMasterDetails = new VehicleMasterDao().fetchVehicleMasterDetails();
        System.out.println("Size -- -- - " + this.vehicleMasterDetails.size());
        String response = this.vehicleMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchProductMasterDetails() {
        this.productMasterDetails = new ProductMasterDao().fetchProductMasterDetails();
        String response = this.productMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchExpenseMasterDetails() {
        this.expenseMasterDetails = new ProductMasterDao().fetchExpenseMasterDetails();
        String response = this.expenseMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchDesignationMasterDetails() {
        this.designationMasterDetails = new DesignationMasterDao().fetchDesigantionMasterDetails();
        String response = this.designationMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchTransporterMasterDetails() {
        this.transporterMasterDetails = new TransporterMasterDao().fetchTransporterMasterDetails();
        String response = this.transporterMasterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateCustomerDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String customer_id = request.getParameter("customer_id");
        this.fetchCustomerDetails = new CustomerMasterDAO().fetchForUpdateCustomerDetailss(this.customer_modal, customer_id);
        String response = this.fetchCustomerDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateDriverDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String driver_id = request.getParameter("driver_id");
        this.fetchDriverDetails = new DriverMasterDao().fetchForUpdateDriverDetailss(this.driver_model, driver_id);
        for (DriverModel d : this.fetchDriverDetails) {
            System.out.println("Driver Name ---" + d.getDriver_name());
            System.out.println("Aadhar photo ---" + d.getAadhar_photo());
            System.out.println("Aadhar No  ---" + d.getAadhar_no());
            System.out.println("License No  ---" + d.getLicense_no());
        }
        System.out.println(this.fetchDriverDetails.size());
        String response = this.fetchDriverDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateVehicleDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String vehicle_id = request.getParameter("vehicle_id");
        this.fetchVehicleDetails = new VehicleMasterDao().fetchForUpdateVehicleDetailss(this.vehicle_model, vehicle_id);
        System.out.println(this.fetchVehicleDetails.size());
        String response = this.fetchVehicleDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateCityDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String city_id = request.getParameter("city_id");
        this.fetchCityDetails = new CityMasterDao().fetchForUpdateCityDetailss(this.city_modal, city_id);
        System.out.println(this.fetchCityDetails.size());
        String response = this.fetchCityDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateRouteDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String route_id = request.getParameter("route_id");
        this.fetchCityDetails = new CityMasterDao().fetchForUpdateRouteDetailss(this.city_modal, route_id);
        System.out.println(this.fetchCityDetails.size());
        String response = this.fetchCityDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateProductDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String product_id = request.getParameter("product_id");
        this.fetchProductDetails = new ProductMasterDao().fetchForUpdateProductDetailss(this.product_model, product_id);
        System.out.println(this.fetchProductDetails.size());
        String response = this.fetchProductDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateDesignationDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String designation_id = request.getParameter("designation_id");
        this.fetchDesignationDetails = new DesignationMasterDao().fetchForUpdateDesignationDetailss(designation_id);
        System.out.println(this.fetchDesignationDetails.size());
        String response = this.fetchDesignationDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateExpenseDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String expense_id = request.getParameter("expense_id");
        this.fetchExpenseDetails = new ProductMasterDao().fetchForUpdateExpenseDetailss(expense_id);
        System.out.println(this.fetchExpenseDetails.size());
        String response = this.fetchExpenseDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateEmployeeDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String employee_id = request.getParameter("employee_id");
        this.fetchEmployeeDetails = new EmployeeMasterDAO().fetchForUpdateEmployeeDetailss(employee_id);
        System.out.println(this.fetchEmployeeDetails.size());
        String response = this.fetchEmployeeDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateTransporterDetailss() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String transporter_id = request.getParameter("transporter_id");
        this.fetchTransporterDetails = new TransporterMasterDao().fetchForUpdateTransporterDetailss(transporter_id);
        System.out.println(this.fetchTransporterDetails.size());
        String response = this.fetchTransporterDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public String update_customer_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_customer = request.getParameter("update_customer_id");
        System.out.println("update:" + update_customer);
        int i = new CustomerMasterDAO().update_customer_details(this.customer_modal, update_customer);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String update_route_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_customer = request.getParameter("update_customer_id");
        System.out.println("update:" + update_customer);
        int i = new CustomerMasterDAO().update_customer_details(this.customer_modal, update_customer);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String update_product_details() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String update_customer = request.getParameter("update_customer_id");
        System.out.println("update:" + update_customer);
        int i = new CustomerMasterDAO().update_customer_details(this.customer_modal, update_customer);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteCustomerMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_customer_id = request.getParameter("customer_id");
        int i = new CustomerMasterDAO().deleteCustomer_master(this.customer_modal, delete_customer_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteDriverMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_driver_id = request.getParameter("driver_id");
        System.out.println("Driver id : " + delete_driver_id);
        int i = new DriverMasterDao().deleteDriver_master(delete_driver_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteVehicleMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_vehicle_id = request.getParameter("vehicle_id");
        int i = new VehicleMasterDao().deleteVehicle_master(delete_vehicle_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteCityMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_city_id = request.getParameter("city_id");
        int i = new CityMasterDao().deleteCity_master(this.city_modal, delete_city_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteRouteMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_route_id = request.getParameter("route_id");
        int i = new CityMasterDao().deleteRoute_master(this.city_modal, delete_route_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteProductMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_product_id = request.getParameter("product_id");
        int i = new ProductMasterDao().deleteProduct_master(this.product_model, delete_product_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteDesignationMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_designation_id = request.getParameter("designation_id");
        int i = new DesignationMasterDao().deleteDesignation_master(delete_designation_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteExpenseMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_expense_id = request.getParameter("expense_id");
        int i = new ProductMasterDao().deleteExpense_master(this.product_model, delete_expense_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteEmployeeMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_employee_id = request.getParameter("employee_id");
        int i = new EmployeeMasterDAO().deleteEmployee_master(delete_employee_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteTransporterMasterDetails() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String delete_transporter_id = request.getParameter("transporter_id");
        int i = new TransporterMasterDao().deleteTransporter_master(delete_transporter_id);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.customer_modal;
    }

    public List<CustomerMasterModel> getCustomerMasterDetails() {
        return this.customerMasterDetails;
    }

    public void setCustomerMasterDetails(List<CustomerMasterModel> customerMasterDetails) {
        this.customerMasterDetails = customerMasterDetails;
    }

    public String getPrice() {
        return this.price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}

