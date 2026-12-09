/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.opensymphony.xwork2.ActionSupport
 *  org.apache.struts2.interceptor.SessionAware
 */
package com.accessibility.action;

import com.Factory.ServiceFactory;
import com.Service.RoleService;
import com.ValuesToBean.RoleActionToRoleBean;
import com.login.loginModel.userinfo;
import com.opensymphony.xwork2.ActionSupport;
import java.sql.SQLException;
import java.util.Map;
import org.apache.struts2.interceptor.SessionAware;

public class RoleAction
extends ActionSupport
implements SessionAware {
    private static final long serialVersionUID = 2725869288211208449L;
    private Map session;
    private String zones;
    private String offices;
    private String departments;
    private String users;
    private String city_name;
    private String role_name;
    private boolean new_role_action;
    private boolean role;
    private boolean Newuser;
    private boolean ChangePass;
    private boolean Role_Action;
    private boolean dashboard;
    private boolean CreateRole;
    private boolean report1;
    private boolean report2;
    private boolean report3;
    private boolean report4;
    private boolean report5;
    private boolean report6;
    private boolean report7;
    private boolean report8;
    private boolean report9;
    private boolean report10;
    private boolean graph_report1;
    private boolean graph_report2;
    private boolean graph_report3;
    private boolean graph_report4;
    private boolean graph_report5;
    private boolean graph_report6;
    private boolean graph_report7;
    private boolean graph_report8;
    private boolean graph_report9;
    private boolean graph_report10;
    private boolean ProductMasterReport;
    private boolean PacketConfigMasterReport;
    private boolean BagConfigMasterReport;
    private boolean SchemeMasterReport;
    private boolean CityMasterReport;
    private boolean RouteMasterReport;
    private boolean VehicleTypeMasterReport;
    private boolean TransportMasterReport;
    private boolean VehicleMasterReport;
    private boolean DriverMasterReport;
    private boolean DestributorMasterReport;
    private boolean EmployeeMasterReport;
    private boolean TaxMasterReport;
    private boolean HsnMasterReport;
    private boolean Inward;
    private boolean Warehouse_Ledger;
    private boolean Despatch_Ledger;
    private boolean RequisitionReport;
    private boolean PktToBag;
    private boolean BagToParcel;
    private boolean StockTransferReport;
    private boolean Scrap;
    private boolean ScrapReport;
    private boolean ClosingForm;
    private boolean StockReport;
    private boolean Order;
    private boolean OrderReport;
    private boolean OrderApproveReport;
    private boolean OrderLoadDoneReport;
    private boolean DeliveryReport;
    private boolean PaymentDoneReport;
    private boolean OrderDespatchReport;
    private boolean Requisition;
    private boolean RequisitionReceiveReport;
    private boolean DespatchClosingForm;
    private boolean MaterialReturn;
    private boolean PriceLevel;
    private boolean PriceLevelReport;
    private boolean RateHistoryReport;
    private boolean OrderReportAccount;
    private boolean BillReport;
    private boolean BillApproveReport;
    private boolean DeliveryDoneReport;
    private boolean cup;
    private boolean Customer_Os;
    private boolean CpReport;
    private boolean custcreditnote;
    private boolean custcdreport;
    private boolean Customer_Credit_Advance_Reportv;
    private boolean Transport_Credit_Advance_Reportv;
    private boolean ExpiryReport;
    private boolean RequisitionCancelReport;
    private boolean OrderCancelReport;
    private boolean ClosingAnalysis;
    private boolean ClosingReport;
    private boolean ClosingRequestReport;
    private boolean ClosingDifferenceReport;
    private boolean DistrictMasterReport;
    private boolean TahsilMasterReport;
    private boolean SpecialOrderReport;
    private boolean OrderSpecialHistory;
    private boolean RequisitionHistory;
    private boolean Stocktronfreport;
    private boolean whstocktransfor;
    private boolean orderplanningform;
    private boolean productionplanningreport;
    private boolean orderplanningreport;
    private boolean dispatchstocktransferform;
    private boolean requisitionreport;
    private boolean dcReport;
    private boolean RoleMasterReport;
    private boolean RoleReport;
    private boolean adduserProductMasterReport;
    private boolean Enquiry;
    private boolean EnquiryReport;
    private boolean PricingReport;
    private boolean QuotationReport;
    private boolean ReviseQuotationReport;
    private boolean PricingReport1;
    private boolean lr_Reports;
    private boolean delivery_done_Reports1;
    private boolean InvoiceReport;
    private boolean PI_done_Reports1;
    private boolean pi_InvoiceReport;
    private boolean newlr_Reports;
    private boolean customer_master_Reports;
    private boolean city_master_Reports;
    private boolean route_master_Reports;
    private boolean product_master_Reports;
    private boolean driver_master_Reports;
    private boolean vehicle_master_Reports;
    private boolean transport_master_Reports;
    private boolean expense_master_Reports;
    private boolean EmployeeReports;
    private boolean designation_master_Reports;
    private boolean ResourceTypeMasterReport;
    private boolean ReasonTypeMasterReport;
    private boolean expense_form;
    private boolean Amount_issue;
    private boolean Amount_issue_Reports;
    private boolean expense_Reports1;
    private boolean Transporter_Credit_Advance_Reportv;
    private boolean Supervisor_Credit_Advance_Reportv;
    private boolean Daily_Cash_Advance_Reportv;
    private boolean Escalation_Advance_Reportv;
    private boolean Customer_Credit_Advance_Reportv123;
    private boolean creditdebitnote_Credit_Advance_Reportv;
    private boolean supcdreport;
    private boolean transporter_payment;
    private boolean customer_payment;
    private boolean transporter_payment_report;
    private boolean customer_payment_report;
    private boolean transporter_outstanding_report;
    private boolean customer_outstanding_report;
    private boolean resource_enquiry_graph;
    private boolean resource_enquiry_graph1;
    private boolean order_lost_graph;
    private boolean monthly_business_graph;
    private boolean business_graph;
    private boolean exim_graph;
    private boolean exim_graph1;
    private boolean exim_graph123;
    private boolean AlertForm;
    private boolean AlertReport;
    private boolean AlertDoneReport;
    private boolean AlertExpectedReport;
    private boolean PriceCheckForm123;
    private boolean PriceCheckReport123;
    private boolean VendorBillReport;
    private boolean DeliveryAlertReport;
    private boolean PriceCheckForm;
    private boolean PriceCheckReport;
    private boolean CompanyContactReport;
    private boolean Production;
    private boolean ProductionReport;
    private boolean VehicleAssignReport;
    private boolean RequisitionHistoryDespatch;
    private boolean DestributorBillWiseOs;
    private boolean DestributorSalesItemWise;
    private boolean AllorderReport;
    private boolean OrderAlertReport;
    private boolean OrderStatusReport;
    private boolean OrderCountReport;
    private boolean DistributorHistory;
    private boolean OrderProductReport;
    private boolean SalesRegister;
    private boolean DayReport;
    private boolean EscalationReport;
    private boolean ReqHistory;
    private boolean Graph1;
    private boolean Graph2;
    private boolean Graph3;
    private boolean Graph4;
    private boolean Graph5;
    private boolean Graph6;
    private boolean Graph7;
    private boolean Graph8;
    private boolean Graph9;
    private boolean Graph10;
    private boolean Graph11;
    private boolean Graph12;

    public boolean isWarehouse_Ledger() {
        return this.Warehouse_Ledger;
    }

    public boolean isDespatch_Ledger() {
        return this.Despatch_Ledger;
    }

    public void setDespatch_Ledger(boolean despatch_Ledger) {
        this.Despatch_Ledger = despatch_Ledger;
    }

    public void setWarehouse_Ledger(boolean warehouse_Ledger) {
        this.Warehouse_Ledger = warehouse_Ledger;
    }

    public boolean isRoleMasterReport() {
        return this.RoleMasterReport;
    }

    public void setRoleMasterReport(boolean roleMasterReport) {
        this.RoleMasterReport = roleMasterReport;
    }

    public boolean isRoleReport() {
        return this.RoleReport;
    }

    public void setRoleReport(boolean roleReport) {
        this.RoleReport = roleReport;
    }

    public boolean isAdduserProductMasterReport() {
        return this.adduserProductMasterReport;
    }

    public void setAdduserProductMasterReport(boolean adduserProductMasterReport) {
        this.adduserProductMasterReport = adduserProductMasterReport;
    }

    public boolean isEnquiry() {
        return this.Enquiry;
    }

    public void setEnquiry(boolean enquiry) {
        this.Enquiry = enquiry;
    }

    public boolean isEnquiryReport() {
        return this.EnquiryReport;
    }

    public void setEnquiryReport(boolean enquiryReport) {
        this.EnquiryReport = enquiryReport;
    }

    public boolean isPricingReport() {
        return this.PricingReport;
    }

    public void setPricingReport(boolean pricingReport) {
        this.PricingReport = pricingReport;
    }

    public boolean isQuotationReport() {
        return this.QuotationReport;
    }

    public void setQuotationReport(boolean quotationReport) {
        this.QuotationReport = quotationReport;
    }

    public boolean isReviseQuotationReport() {
        return this.ReviseQuotationReport;
    }

    public void setReviseQuotationReport(boolean reviseQuotationReport) {
        this.ReviseQuotationReport = reviseQuotationReport;
    }

    public boolean isPricingReport1() {
        return this.PricingReport1;
    }

    public void setPricingReport1(boolean pricingReport1) {
        this.PricingReport1 = pricingReport1;
    }

    public boolean isLr_Reports() {
        return this.lr_Reports;
    }

    public void setLr_Reports(boolean lr_Reports) {
        this.lr_Reports = lr_Reports;
    }

    public boolean isDelivery_done_Reports1() {
        return this.delivery_done_Reports1;
    }

    public void setDelivery_done_Reports1(boolean delivery_done_Reports1) {
        this.delivery_done_Reports1 = delivery_done_Reports1;
    }

    public boolean isInvoiceReport() {
        return this.InvoiceReport;
    }

    public void setInvoiceReport(boolean invoiceReport) {
        this.InvoiceReport = invoiceReport;
    }

    public boolean isPI_done_Reports1() {
        return this.PI_done_Reports1;
    }

    public void setPI_done_Reports1(boolean pI_done_Reports1) {
        this.PI_done_Reports1 = pI_done_Reports1;
    }

    public boolean isPi_InvoiceReport() {
        return this.pi_InvoiceReport;
    }

    public void setPi_InvoiceReport(boolean pi_InvoiceReport) {
        this.pi_InvoiceReport = pi_InvoiceReport;
    }

    public boolean isNewlr_Reports() {
        return this.newlr_Reports;
    }

    public void setNewlr_Reports(boolean newlr_Reports) {
        this.newlr_Reports = newlr_Reports;
    }

    public boolean isCustomer_master_Reports() {
        return this.customer_master_Reports;
    }

    public void setCustomer_master_Reports(boolean customer_master_Reports) {
        this.customer_master_Reports = customer_master_Reports;
    }

    public boolean isCity_master_Reports() {
        return this.city_master_Reports;
    }

    public void setCity_master_Reports(boolean city_master_Reports) {
        this.city_master_Reports = city_master_Reports;
    }

    public boolean isRoute_master_Reports() {
        return this.route_master_Reports;
    }

    public void setRoute_master_Reports(boolean route_master_Reports) {
        this.route_master_Reports = route_master_Reports;
    }

    public boolean isProduct_master_Reports() {
        return this.product_master_Reports;
    }

    public void setProduct_master_Reports(boolean product_master_Reports) {
        this.product_master_Reports = product_master_Reports;
    }

    public boolean isDriver_master_Reports() {
        return this.driver_master_Reports;
    }

    public void setDriver_master_Reports(boolean driver_master_Reports) {
        this.driver_master_Reports = driver_master_Reports;
    }

    public boolean isVehicle_master_Reports() {
        return this.vehicle_master_Reports;
    }

    public void setVehicle_master_Reports(boolean vehicle_master_Reports) {
        this.vehicle_master_Reports = vehicle_master_Reports;
    }

    public boolean isTransport_master_Reports() {
        return this.transport_master_Reports;
    }

    public void setTransport_master_Reports(boolean transport_master_Reports) {
        this.transport_master_Reports = transport_master_Reports;
    }

    public boolean isExpense_master_Reports() {
        return this.expense_master_Reports;
    }

    public void setExpense_master_Reports(boolean expense_master_Reports) {
        this.expense_master_Reports = expense_master_Reports;
    }

    public boolean isEmployeeReports() {
        return this.EmployeeReports;
    }

    public void setEmployeeReports(boolean employeeReports) {
        this.EmployeeReports = employeeReports;
    }

    public boolean isDesignation_master_Reports() {
        return this.designation_master_Reports;
    }

    public void setDesignation_master_Reports(boolean designation_master_Reports) {
        this.designation_master_Reports = designation_master_Reports;
    }

    public boolean isResourceTypeMasterReport() {
        return this.ResourceTypeMasterReport;
    }

    public void setResourceTypeMasterReport(boolean resourceTypeMasterReport) {
        this.ResourceTypeMasterReport = resourceTypeMasterReport;
    }

    public boolean isReasonTypeMasterReport() {
        return this.ReasonTypeMasterReport;
    }

    public void setReasonTypeMasterReport(boolean reasonTypeMasterReport) {
        this.ReasonTypeMasterReport = reasonTypeMasterReport;
    }

    public boolean isExpense_form() {
        return this.expense_form;
    }

    public void setExpense_form(boolean expense_form) {
        this.expense_form = expense_form;
    }

    public boolean isAmount_issue() {
        return this.Amount_issue;
    }

    public void setAmount_issue(boolean amount_issue) {
        this.Amount_issue = amount_issue;
    }

    public boolean isAmount_issue_Reports() {
        return this.Amount_issue_Reports;
    }

    public void setAmount_issue_Reports(boolean amount_issue_Reports) {
        this.Amount_issue_Reports = amount_issue_Reports;
    }

    public boolean isExpense_Reports1() {
        return this.expense_Reports1;
    }

    public void setExpense_Reports1(boolean expense_Reports1) {
        this.expense_Reports1 = expense_Reports1;
    }

    public boolean isTransporter_Credit_Advance_Reportv() {
        return this.Transporter_Credit_Advance_Reportv;
    }

    public void setTransporter_Credit_Advance_Reportv(boolean transporter_Credit_Advance_Reportv) {
        this.Transporter_Credit_Advance_Reportv = transporter_Credit_Advance_Reportv;
    }

    public boolean isSupervisor_Credit_Advance_Reportv() {
        return this.Supervisor_Credit_Advance_Reportv;
    }

    public void setSupervisor_Credit_Advance_Reportv(boolean supervisor_Credit_Advance_Reportv) {
        this.Supervisor_Credit_Advance_Reportv = supervisor_Credit_Advance_Reportv;
    }

    public boolean isDaily_Cash_Advance_Reportv() {
        return this.Daily_Cash_Advance_Reportv;
    }

    public void setDaily_Cash_Advance_Reportv(boolean daily_Cash_Advance_Reportv) {
        this.Daily_Cash_Advance_Reportv = daily_Cash_Advance_Reportv;
    }

    public boolean isEscalation_Advance_Reportv() {
        return this.Escalation_Advance_Reportv;
    }

    public void setEscalation_Advance_Reportv(boolean escalation_Advance_Reportv) {
        this.Escalation_Advance_Reportv = escalation_Advance_Reportv;
    }

    public boolean isCustomer_Credit_Advance_Reportv123() {
        return this.Customer_Credit_Advance_Reportv123;
    }

    public void setCustomer_Credit_Advance_Reportv123(boolean customer_Credit_Advance_Reportv123) {
        this.Customer_Credit_Advance_Reportv123 = customer_Credit_Advance_Reportv123;
    }

    public boolean isCreditdebitnote_Credit_Advance_Reportv() {
        return this.creditdebitnote_Credit_Advance_Reportv;
    }

    public void setCreditdebitnote_Credit_Advance_Reportv(boolean creditdebitnote_Credit_Advance_Reportv) {
        this.creditdebitnote_Credit_Advance_Reportv = creditdebitnote_Credit_Advance_Reportv;
    }

    public boolean isSupcdreport() {
        return this.supcdreport;
    }

    public void setSupcdreport(boolean supcdreport) {
        this.supcdreport = supcdreport;
    }

    public boolean isTransporter_payment() {
        return this.transporter_payment;
    }

    public void setTransporter_payment(boolean transporter_payment) {
        this.transporter_payment = transporter_payment;
    }

    public boolean isCustomer_payment() {
        return this.customer_payment;
    }

    public void setCustomer_payment(boolean customer_payment) {
        this.customer_payment = customer_payment;
    }

    public boolean isTransporter_payment_report() {
        return this.transporter_payment_report;
    }

    public void setTransporter_payment_report(boolean transporter_payment_report) {
        this.transporter_payment_report = transporter_payment_report;
    }

    public boolean isCustomer_payment_report() {
        return this.customer_payment_report;
    }

    public void setCustomer_payment_report(boolean customer_payment_report) {
        this.customer_payment_report = customer_payment_report;
    }

    public boolean isTransporter_outstanding_report() {
        return this.transporter_outstanding_report;
    }

    public void setTransporter_outstanding_report(boolean transporter_outstanding_report) {
        this.transporter_outstanding_report = transporter_outstanding_report;
    }

    public boolean isCustomer_outstanding_report() {
        return this.customer_outstanding_report;
    }

    public void setCustomer_outstanding_report(boolean customer_outstanding_report) {
        this.customer_outstanding_report = customer_outstanding_report;
    }

    public boolean isResource_enquiry_graph() {
        return this.resource_enquiry_graph;
    }

    public void setResource_enquiry_graph(boolean resource_enquiry_graph) {
        this.resource_enquiry_graph = resource_enquiry_graph;
    }

    public boolean isResource_enquiry_graph1() {
        return this.resource_enquiry_graph1;
    }

    public void setResource_enquiry_graph1(boolean resource_enquiry_graph1) {
        this.resource_enquiry_graph1 = resource_enquiry_graph1;
    }

    public boolean isOrder_lost_graph() {
        return this.order_lost_graph;
    }

    public void setOrder_lost_graph(boolean order_lost_graph) {
        this.order_lost_graph = order_lost_graph;
    }

    public boolean isMonthly_business_graph() {
        return this.monthly_business_graph;
    }

    public void setMonthly_business_graph(boolean monthly_business_graph) {
        this.monthly_business_graph = monthly_business_graph;
    }

    public boolean isBusiness_graph() {
        return this.business_graph;
    }

    public void setBusiness_graph(boolean business_graph) {
        this.business_graph = business_graph;
    }

    public boolean isExim_graph() {
        return this.exim_graph;
    }

    public void setExim_graph(boolean exim_graph) {
        this.exim_graph = exim_graph;
    }

    public boolean isExim_graph1() {
        return this.exim_graph1;
    }

    public void setExim_graph1(boolean exim_graph1) {
        this.exim_graph1 = exim_graph1;
    }

    public boolean isExim_graph123() {
        return this.exim_graph123;
    }

    public void setExim_graph123(boolean exim_graph123) {
        this.exim_graph123 = exim_graph123;
    }

    public boolean isAlertForm() {
        return this.AlertForm;
    }

    public void setAlertForm(boolean alertForm) {
        this.AlertForm = alertForm;
    }

    public boolean isAlertReport() {
        return this.AlertReport;
    }

    public void setAlertReport(boolean alertReport) {
        this.AlertReport = alertReport;
    }

    public boolean isAlertDoneReport() {
        return this.AlertDoneReport;
    }

    public void setAlertDoneReport(boolean alertDoneReport) {
        this.AlertDoneReport = alertDoneReport;
    }

    public boolean isAlertExpectedReport() {
        return this.AlertExpectedReport;
    }

    public void setAlertExpectedReport(boolean alertExpectedReport) {
        this.AlertExpectedReport = alertExpectedReport;
    }

    public boolean isPriceCheckForm123() {
        return this.PriceCheckForm123;
    }

    public void setPriceCheckForm123(boolean priceCheckForm123) {
        this.PriceCheckForm123 = priceCheckForm123;
    }

    public boolean isPriceCheckReport123() {
        return this.PriceCheckReport123;
    }

    public void setPriceCheckReport123(boolean priceCheckReport123) {
        this.PriceCheckReport123 = priceCheckReport123;
    }

    public boolean isVendorBillReport() {
        return this.VendorBillReport;
    }

    public void setVendorBillReport(boolean vendorBillReport) {
        this.VendorBillReport = vendorBillReport;
    }

    public boolean isDeliveryAlertReport() {
        return this.DeliveryAlertReport;
    }

    public void setDeliveryAlertReport(boolean deliveryAlertReport) {
        this.DeliveryAlertReport = deliveryAlertReport;
    }

    public boolean isPriceCheckForm() {
        return this.PriceCheckForm;
    }

    public void setPriceCheckForm(boolean priceCheckForm) {
        this.PriceCheckForm = priceCheckForm;
    }

    public boolean isPriceCheckReport() {
        return this.PriceCheckReport;
    }

    public void setPriceCheckReport(boolean priceCheckReport) {
        this.PriceCheckReport = priceCheckReport;
    }

    public boolean isCompanyContactReport() {
        return this.CompanyContactReport;
    }

    public void setCompanyContactReport(boolean companyContactReport) {
        this.CompanyContactReport = companyContactReport;
    }

    public boolean isDcReport() {
        return this.dcReport;
    }

    public void setDcReport(boolean dcReport) {
        this.dcReport = dcReport;
    }

    public boolean isStocktronfreport() {
        return this.Stocktronfreport;
    }

    public void setStocktronfreport(boolean stocktronfreport) {
        this.Stocktronfreport = stocktronfreport;
    }

    public boolean isWhstocktransfor() {
        return this.whstocktransfor;
    }

    public void setWhstocktransfor(boolean whstocktransfor) {
        this.whstocktransfor = whstocktransfor;
    }

    public boolean isOrderplanningform() {
        return this.orderplanningform;
    }

    public void setOrderplanningform(boolean orderplanningform) {
        this.orderplanningform = orderplanningform;
    }

    public boolean isProductionplanningreport() {
        return this.productionplanningreport;
    }

    public void setProductionplanningreport(boolean productionplanningreport) {
        this.productionplanningreport = productionplanningreport;
    }

    public boolean isOrderplanningreport() {
        return this.orderplanningreport;
    }

    public void setOrderplanningreport(boolean orderplanningreport) {
        this.orderplanningreport = orderplanningreport;
    }

    public boolean isDispatchstocktransferform() {
        return this.dispatchstocktransferform;
    }

    public void setDispatchstocktransferform(boolean dispatchstocktransferform) {
        this.dispatchstocktransferform = dispatchstocktransferform;
    }

    public boolean isRequisitionreport() {
        return this.requisitionreport;
    }

    public void setRequisitionreport(boolean requisitionreport) {
        this.requisitionreport = requisitionreport;
    }

    public Map getSession() {
        return this.session;
    }

    public void setSession(Map session) {
        this.session = session;
    }

    public String execute() throws SQLException {
        ServiceFactory factory = ServiceFactory.getInstance();
        RoleService roleservice = factory.getRoleService();
        new RoleActionToRoleBean().setvalues(this);
        userinfo lb = (userinfo)this.session.get("USER_PROFILE");
        int status = roleservice.roleService(this, lb);
        if (status == 1) {
            return "success";
        }
        return "error";
    }

    public void setCity_name(String city_name) {
        this.city_name = city_name;
    }

    public String getCity_name() {
        return this.city_name;
    }

    public String getZones() {
        return this.zones;
    }

    public void setZones(String zones) {
        this.zones = zones;
    }

    public String getOffices() {
        return this.offices;
    }

    public void setOffices(String offices) {
        this.offices = offices;
    }

    public String getDepartments() {
        return this.departments;
    }

    public void setDepartments(String departments) {
        this.departments = departments;
    }

    public String getUsers() {
        return this.users;
    }

    public void setUsers(String users) {
        this.users = users;
    }

    public String getRole_name() {
        return this.role_name;
    }

    public void setRole_name(String role_name) {
        this.role_name = role_name;
    }

    public boolean isNew_role_action() {
        return this.new_role_action;
    }

    public void setNew_role_action(boolean new_role_action) {
        this.new_role_action = new_role_action;
    }

    public boolean isRole() {
        return this.role;
    }

    public void setRole(boolean role) {
        this.role = role;
    }

    public boolean isNewuser() {
        return this.Newuser;
    }

    public void setNewuser(boolean newuser) {
        this.Newuser = newuser;
    }

    public boolean isChangePass() {
        return this.ChangePass;
    }

    public void setChangePass(boolean changePass) {
        this.ChangePass = changePass;
    }

    public boolean isReport1() {
        return this.report1;
    }

    public void setReport1(boolean report1) {
        this.report1 = report1;
    }

    public boolean isReport2() {
        return this.report2;
    }

    public void setReport2(boolean report2) {
        this.report2 = report2;
    }

    public boolean isReport3() {
        return this.report3;
    }

    public void setReport3(boolean report3) {
        this.report3 = report3;
    }

    public boolean isReport4() {
        return this.report4;
    }

    public void setReport4(boolean report4) {
        this.report4 = report4;
    }

    public boolean isReport5() {
        return this.report5;
    }

    public void setReport5(boolean report5) {
        this.report5 = report5;
    }

    public boolean isReport6() {
        return this.report6;
    }

    public void setReport6(boolean report6) {
        this.report6 = report6;
    }

    public boolean isReport7() {
        return this.report7;
    }

    public void setReport7(boolean report7) {
        this.report7 = report7;
    }

    public boolean isReport8() {
        return this.report8;
    }

    public void setReport8(boolean report8) {
        this.report8 = report8;
    }

    public boolean isReport9() {
        return this.report9;
    }

    public void setReport9(boolean report9) {
        this.report9 = report9;
    }

    public boolean isReport10() {
        return this.report10;
    }

    public void setReport10(boolean report10) {
        this.report10 = report10;
    }

    public boolean isGraph_report1() {
        return this.graph_report1;
    }

    public void setGraph_report1(boolean graph_report1) {
        this.graph_report1 = graph_report1;
    }

    public boolean isGraph_report2() {
        return this.graph_report2;
    }

    public void setGraph_report2(boolean graph_report2) {
        this.graph_report2 = graph_report2;
    }

    public boolean isGraph_report3() {
        return this.graph_report3;
    }

    public void setGraph_report3(boolean graph_report3) {
        this.graph_report3 = graph_report3;
    }

    public boolean isGraph_report4() {
        return this.graph_report4;
    }

    public void setGraph_report4(boolean graph_report4) {
        this.graph_report4 = graph_report4;
    }

    public boolean isGraph_report5() {
        return this.graph_report5;
    }

    public void setGraph_report5(boolean graph_report5) {
        this.graph_report5 = graph_report5;
    }

    public boolean isGraph_report6() {
        return this.graph_report6;
    }

    public void setGraph_report6(boolean graph_report6) {
        this.graph_report6 = graph_report6;
    }

    public boolean isGraph_report7() {
        return this.graph_report7;
    }

    public void setGraph_report7(boolean graph_report7) {
        this.graph_report7 = graph_report7;
    }

    public boolean isGraph_report8() {
        return this.graph_report8;
    }

    public void setGraph_report8(boolean graph_report8) {
        this.graph_report8 = graph_report8;
    }

    public boolean isGraph_report9() {
        return this.graph_report9;
    }

    public void setGraph_report9(boolean graph_report9) {
        this.graph_report9 = graph_report9;
    }

    public boolean isGraph_report10() {
        return this.graph_report10;
    }

    public void setGraph_report10(boolean graph_report10) {
        this.graph_report10 = graph_report10;
    }

    public boolean isRole_Action() {
        return this.Role_Action;
    }

    public void setRole_Action(boolean role_Action) {
        this.Role_Action = role_Action;
    }

    public boolean isDashboard() {
        return this.dashboard;
    }

    public void setDashboard(boolean dashboard) {
        this.dashboard = dashboard;
    }

    public boolean isCreateRole() {
        return this.CreateRole;
    }

    public void setCreateRole(boolean createRole) {
        this.CreateRole = createRole;
    }

    public boolean isProductMasterReport() {
        return this.ProductMasterReport;
    }

    public void setProductMasterReport(boolean productMasterReport) {
        this.ProductMasterReport = productMasterReport;
    }

    public boolean isPacketConfigMasterReport() {
        return this.PacketConfigMasterReport;
    }

    public void setPacketConfigMasterReport(boolean packetConfigMasterReport) {
        this.PacketConfigMasterReport = packetConfigMasterReport;
    }

    public boolean isBagConfigMasterReport() {
        return this.BagConfigMasterReport;
    }

    public void setBagConfigMasterReport(boolean bagConfigMasterReport) {
        this.BagConfigMasterReport = bagConfigMasterReport;
    }

    public boolean isSchemeMasterReport() {
        return this.SchemeMasterReport;
    }

    public void setSchemeMasterReport(boolean schemeMasterReport) {
        this.SchemeMasterReport = schemeMasterReport;
    }

    public boolean isCityMasterReport() {
        return this.CityMasterReport;
    }

    public void setCityMasterReport(boolean cityMasterReport) {
        this.CityMasterReport = cityMasterReport;
    }

    public boolean isRouteMasterReport() {
        return this.RouteMasterReport;
    }

    public void setRouteMasterReport(boolean routeMasterReport) {
        this.RouteMasterReport = routeMasterReport;
    }

    public boolean isVehicleTypeMasterReport() {
        return this.VehicleTypeMasterReport;
    }

    public void setVehicleTypeMasterReport(boolean vehicleTypeMasterReport) {
        this.VehicleTypeMasterReport = vehicleTypeMasterReport;
    }

    public boolean isTransportMasterReport() {
        return this.TransportMasterReport;
    }

    public void setTransportMasterReport(boolean transportMasterReport) {
        this.TransportMasterReport = transportMasterReport;
    }

    public boolean isVehicleMasterReport() {
        return this.VehicleMasterReport;
    }

    public void setVehicleMasterReport(boolean vehicleMasterReport) {
        this.VehicleMasterReport = vehicleMasterReport;
    }

    public boolean isDriverMasterReport() {
        return this.DriverMasterReport;
    }

    public void setDriverMasterReport(boolean driverMasterReport) {
        this.DriverMasterReport = driverMasterReport;
    }

    public boolean isDestributorMasterReport() {
        return this.DestributorMasterReport;
    }

    public void setDestributorMasterReport(boolean destributorMasterReport) {
        this.DestributorMasterReport = destributorMasterReport;
    }

    public boolean isEmployeeMasterReport() {
        return this.EmployeeMasterReport;
    }

    public void setEmployeeMasterReport(boolean employeeMasterReport) {
        this.EmployeeMasterReport = employeeMasterReport;
    }

    public boolean isTaxMasterReport() {
        return this.TaxMasterReport;
    }

    public void setTaxMasterReport(boolean taxMasterReport) {
        this.TaxMasterReport = taxMasterReport;
    }

    public boolean isHsnMasterReport() {
        return this.HsnMasterReport;
    }

    public void setHsnMasterReport(boolean hsnMasterReport) {
        this.HsnMasterReport = hsnMasterReport;
    }

    public boolean isInward() {
        return this.Inward;
    }

    public void setInward(boolean inward) {
        this.Inward = inward;
    }

    public boolean isRequisitionReport() {
        return this.RequisitionReport;
    }

    public void setRequisitionReport(boolean requisitionReport) {
        this.RequisitionReport = requisitionReport;
    }

    public boolean isPktToBag() {
        return this.PktToBag;
    }

    public void setPktToBag(boolean pktToBag) {
        this.PktToBag = pktToBag;
    }

    public boolean isBagToParcel() {
        return this.BagToParcel;
    }

    public void setBagToParcel(boolean bagToParcel) {
        this.BagToParcel = bagToParcel;
    }

    public boolean isStockTransferReport() {
        return this.StockTransferReport;
    }

    public void setStockTransferReport(boolean stockTransferReport) {
        this.StockTransferReport = stockTransferReport;
    }

    public boolean isScrap() {
        return this.Scrap;
    }

    public void setScrap(boolean scrap) {
        this.Scrap = scrap;
    }

    public boolean isScrapReport() {
        return this.ScrapReport;
    }

    public void setScrapReport(boolean scrapReport) {
        this.ScrapReport = scrapReport;
    }

    public boolean isClosingForm() {
        return this.ClosingForm;
    }

    public void setClosingForm(boolean closingForm) {
        this.ClosingForm = closingForm;
    }

    public boolean isStockReport() {
        return this.StockReport;
    }

    public void setStockReport(boolean stockReport) {
        this.StockReport = stockReport;
    }

    public boolean isOrder() {
        return this.Order;
    }

    public void setOrder(boolean order) {
        this.Order = order;
    }

    public boolean isOrderReport() {
        return this.OrderReport;
    }

    public void setOrderReport(boolean orderReport) {
        this.OrderReport = orderReport;
    }

    public boolean isOrderApproveReport() {
        return this.OrderApproveReport;
    }

    public void setOrderApproveReport(boolean orderApproveReport) {
        this.OrderApproveReport = orderApproveReport;
    }

    public boolean isOrderLoadDoneReport() {
        return this.OrderLoadDoneReport;
    }

    public void setOrderLoadDoneReport(boolean orderLoadDoneReport) {
        this.OrderLoadDoneReport = orderLoadDoneReport;
    }

    public boolean isDeliveryReport() {
        return this.DeliveryReport;
    }

    public void setDeliveryReport(boolean deliveryReport) {
        this.DeliveryReport = deliveryReport;
    }

    public boolean isPaymentDoneReport() {
        return this.PaymentDoneReport;
    }

    public void setPaymentDoneReport(boolean paymentDoneReport) {
        this.PaymentDoneReport = paymentDoneReport;
    }

    public boolean isOrderDespatchReport() {
        return this.OrderDespatchReport;
    }

    public void setOrderDespatchReport(boolean orderDespatchReport) {
        this.OrderDespatchReport = orderDespatchReport;
    }

    public boolean isRequisition() {
        return this.Requisition;
    }

    public void setRequisition(boolean requisition) {
        this.Requisition = requisition;
    }

    public boolean isRequisitionReceiveReport() {
        return this.RequisitionReceiveReport;
    }

    public void setRequisitionReceiveReport(boolean requisitionReceiveReport) {
        this.RequisitionReceiveReport = requisitionReceiveReport;
    }

    public boolean isDespatchClosingForm() {
        return this.DespatchClosingForm;
    }

    public void setDespatchClosingForm(boolean despatchClosingForm) {
        this.DespatchClosingForm = despatchClosingForm;
    }

    public boolean isMaterialReturn() {
        return this.MaterialReturn;
    }

    public void setMaterialReturn(boolean materialReturn) {
        this.MaterialReturn = materialReturn;
    }

    public boolean isPriceLevel() {
        return this.PriceLevel;
    }

    public void setPriceLevel(boolean priceLevel) {
        this.PriceLevel = priceLevel;
    }

    public boolean isPriceLevelReport() {
        return this.PriceLevelReport;
    }

    public void setPriceLevelReport(boolean priceLevelReport) {
        this.PriceLevelReport = priceLevelReport;
    }

    public boolean isRateHistoryReport() {
        return this.RateHistoryReport;
    }

    public void setRateHistoryReport(boolean rateHistoryReport) {
        this.RateHistoryReport = rateHistoryReport;
    }

    public boolean isOrderReportAccount() {
        return this.OrderReportAccount;
    }

    public void setOrderReportAccount(boolean orderReportAccount) {
        this.OrderReportAccount = orderReportAccount;
    }

    public boolean isBillReport() {
        return this.BillReport;
    }

    public void setBillReport(boolean billReport) {
        this.BillReport = billReport;
    }

    public boolean isBillApproveReport() {
        return this.BillApproveReport;
    }

    public void setBillApproveReport(boolean billApproveReport) {
        this.BillApproveReport = billApproveReport;
    }

    public boolean isDeliveryDoneReport() {
        return this.DeliveryDoneReport;
    }

    public void setDeliveryDoneReport(boolean deliveryDoneReport) {
        this.DeliveryDoneReport = deliveryDoneReport;
    }

    public boolean isCup() {
        return this.cup;
    }

    public void setCup(boolean cup) {
        this.cup = cup;
    }

    public boolean isCustomer_Os() {
        return this.Customer_Os;
    }

    public void setCustomer_Os(boolean customer_Os) {
        this.Customer_Os = customer_Os;
    }

    public boolean isCpReport() {
        return this.CpReport;
    }

    public void setCpReport(boolean cpReport) {
        this.CpReport = cpReport;
    }

    public boolean isCustcreditnote() {
        return this.custcreditnote;
    }

    public void setCustcreditnote(boolean custcreditnote) {
        this.custcreditnote = custcreditnote;
    }

    public boolean isCustcdreport() {
        return this.custcdreport;
    }

    public void setCustcdreport(boolean custcdreport) {
        this.custcdreport = custcdreport;
    }

    public boolean isCustomer_Credit_Advance_Reportv() {
        return this.Customer_Credit_Advance_Reportv;
    }

    public void setCustomer_Credit_Advance_Reportv(boolean customer_Credit_Advance_Reportv) {
        this.Customer_Credit_Advance_Reportv = customer_Credit_Advance_Reportv;
    }

    public boolean isTransport_Credit_Advance_Reportv() {
        return this.Transport_Credit_Advance_Reportv;
    }

    public void setTransport_Credit_Advance_Reportv(boolean transport_Credit_Advance_Reportv) {
        this.Transport_Credit_Advance_Reportv = transport_Credit_Advance_Reportv;
    }

    public boolean isExpiryReport() {
        return this.ExpiryReport;
    }

    public void setExpiryReport(boolean expiryReport) {
        this.ExpiryReport = expiryReport;
    }

    public boolean isRequisitionCancelReport() {
        return this.RequisitionCancelReport;
    }

    public void setRequisitionCancelReport(boolean requisitionCancelReport) {
        this.RequisitionCancelReport = requisitionCancelReport;
    }

    public boolean isOrderCancelReport() {
        return this.OrderCancelReport;
    }

    public void setOrderCancelReport(boolean orderCancelReport) {
        this.OrderCancelReport = orderCancelReport;
    }

    public boolean isClosingAnalysis() {
        return this.ClosingAnalysis;
    }

    public void setClosingAnalysis(boolean closingAnalysis) {
        this.ClosingAnalysis = closingAnalysis;
    }

    public boolean isClosingReport() {
        return this.ClosingReport;
    }

    public void setClosingReport(boolean closingReport) {
        this.ClosingReport = closingReport;
    }

    public boolean isClosingRequestReport() {
        return this.ClosingRequestReport;
    }

    public void setClosingRequestReport(boolean closingRequestReport) {
        this.ClosingRequestReport = closingRequestReport;
    }

    public boolean isClosingDifferenceReport() {
        return this.ClosingDifferenceReport;
    }

    public void setClosingDifferenceReport(boolean closingDifferenceReport) {
        this.ClosingDifferenceReport = closingDifferenceReport;
    }

    public boolean isDistrictMasterReport() {
        return this.DistrictMasterReport;
    }

    public void setDistrictMasterReport(boolean districtMasterReport) {
        this.DistrictMasterReport = districtMasterReport;
    }

    public boolean isTahsilMasterReport() {
        return this.TahsilMasterReport;
    }

    public void setTahsilMasterReport(boolean tahsilMasterReport) {
        this.TahsilMasterReport = tahsilMasterReport;
    }

    public boolean isSpecialOrderReport() {
        return this.SpecialOrderReport;
    }

    public void setSpecialOrderReport(boolean specialOrderReport) {
        this.SpecialOrderReport = specialOrderReport;
    }

    public boolean isOrderSpecialHistory() {
        return this.OrderSpecialHistory;
    }

    public void setOrderSpecialHistory(boolean orderSpecialHistory) {
        this.OrderSpecialHistory = orderSpecialHistory;
    }

    public boolean isRequisitionHistory() {
        return this.RequisitionHistory;
    }

    public void setRequisitionHistory(boolean requisitionHistory) {
        this.RequisitionHistory = requisitionHistory;
    }

    public boolean isProduction() {
        return this.Production;
    }

    public void setProduction(boolean production) {
        this.Production = production;
    }

    public boolean isProductionReport() {
        return this.ProductionReport;
    }

    public void setProductionReport(boolean productionReport) {
        this.ProductionReport = productionReport;
    }

    public boolean isVehicleAssignReport() {
        return this.VehicleAssignReport;
    }

    public void setVehicleAssignReport(boolean vehicleAssignReport) {
        this.VehicleAssignReport = vehicleAssignReport;
    }

    public boolean isRequisitionHistoryDespatch() {
        return this.RequisitionHistoryDespatch;
    }

    public void setRequisitionHistoryDespatch(boolean requisitionHistoryDespatch) {
        this.RequisitionHistoryDespatch = requisitionHistoryDespatch;
    }

    public boolean isDestributorBillWiseOs() {
        return this.DestributorBillWiseOs;
    }

    public void setDestributorBillWiseOs(boolean destributorBillWiseOs) {
        this.DestributorBillWiseOs = destributorBillWiseOs;
    }

    public boolean isDestributorSalesItemWise() {
        return this.DestributorSalesItemWise;
    }

    public void setDestributorSalesItemWise(boolean destributorSalesItemWise) {
        this.DestributorSalesItemWise = destributorSalesItemWise;
    }

    public boolean isAllorderReport() {
        return this.AllorderReport;
    }

    public void setAllorderReport(boolean allorderReport) {
        this.AllorderReport = allorderReport;
    }

    public boolean isOrderAlertReport() {
        return this.OrderAlertReport;
    }

    public void setOrderAlertReport(boolean orderAlertReport) {
        this.OrderAlertReport = orderAlertReport;
    }

    public boolean isOrderStatusReport() {
        return this.OrderStatusReport;
    }

    public void setOrderStatusReport(boolean orderStatusReport) {
        this.OrderStatusReport = orderStatusReport;
    }

    public boolean isOrderCountReport() {
        return this.OrderCountReport;
    }

    public void setOrderCountReport(boolean orderCountReport) {
        this.OrderCountReport = orderCountReport;
    }

    public boolean isDistributorHistory() {
        return this.DistributorHistory;
    }

    public void setDistributorHistory(boolean distributorHistory) {
        this.DistributorHistory = distributorHistory;
    }

    public boolean isOrderProductReport() {
        return this.OrderProductReport;
    }

    public void setOrderProductReport(boolean orderProductReport) {
        this.OrderProductReport = orderProductReport;
    }

    public boolean isSalesRegister() {
        return this.SalesRegister;
    }

    public void setSalesRegister(boolean salesRegister) {
        this.SalesRegister = salesRegister;
    }

    public boolean isDayReport() {
        return this.DayReport;
    }

    public void setDayReport(boolean dayReport) {
        this.DayReport = dayReport;
    }

    public boolean isEscalationReport() {
        return this.EscalationReport;
    }

    public void setEscalationReport(boolean escalationReport) {
        this.EscalationReport = escalationReport;
    }

    public boolean isReqHistory() {
        return this.ReqHistory;
    }

    public void setReqHistory(boolean reqHistory) {
        this.ReqHistory = reqHistory;
    }

    public boolean isGraph1() {
        return this.Graph1;
    }

    public void setGraph1(boolean graph1) {
        this.Graph1 = graph1;
    }

    public boolean isGraph2() {
        return this.Graph2;
    }

    public void setGraph2(boolean graph2) {
        this.Graph2 = graph2;
    }

    public boolean isGraph3() {
        return this.Graph3;
    }

    public void setGraph3(boolean graph3) {
        this.Graph3 = graph3;
    }

    public boolean isGraph4() {
        return this.Graph4;
    }

    public void setGraph4(boolean graph4) {
        this.Graph4 = graph4;
    }

    public boolean isGraph5() {
        return this.Graph5;
    }

    public void setGraph5(boolean graph5) {
        this.Graph5 = graph5;
    }

    public boolean isGraph6() {
        return this.Graph6;
    }

    public void setGraph6(boolean graph6) {
        this.Graph6 = graph6;
    }

    public boolean isGraph7() {
        return this.Graph7;
    }

    public void setGraph7(boolean graph7) {
        this.Graph7 = graph7;
    }

    public boolean isGraph8() {
        return this.Graph8;
    }

    public void setGraph8(boolean graph8) {
        this.Graph8 = graph8;
    }

    public boolean isGraph9() {
        return this.Graph9;
    }

    public void setGraph9(boolean graph9) {
        this.Graph9 = graph9;
    }

    public boolean isGraph10() {
        return this.Graph10;
    }

    public void setGraph10(boolean graph10) {
        this.Graph10 = graph10;
    }

    public boolean isGraph11() {
        return this.Graph11;
    }

    public void setGraph11(boolean graph11) {
        this.Graph11 = graph11;
    }

    public boolean isGraph12() {
        return this.Graph12;
    }

    public void setGraph12(boolean graph12) {
        this.Graph12 = graph12;
    }
}

