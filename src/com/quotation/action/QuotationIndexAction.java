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

import com.DB.DBConnection;
import com.master.dao.ContractDAO;
import com.master.model.ContractModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.QuotationIndexDAO;
import com.quotation.dao.QuotationViewDAO;
import com.quotation.dao.SubmitQuotationDAO;
import com.quotation.model.AutocasePackerModel;
import com.quotation.model.FABLabellingMachineModel;
import com.quotation.model.FABRFCModel;
import com.quotation.model.FlowChartModel;
import com.quotation.model.HighPressureCompressorModel;
import com.quotation.model.HotFABMoldingMachineModel;
import com.quotation.model.InvestmentAndExpencesModel;
import com.quotation.model.LabChemMicroBioModel;
import com.quotation.model.LowPressureCompressorModel;
import com.quotation.model.ProductWiseProductionCostModel;
import com.quotation.model.QuotationIndexModel;
import com.quotation.model.QuotationViewModel;
import com.quotation.model.ROWaterTPModel;
import com.quotation.model.ShrinkMachineModel;
import com.quotation.model.SubmitQuotationModel;
import com.quotation.model.TermsAndConditionsModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import org.apache.struts2.ServletActionContext;

public class QuotationIndexAction
extends ActionSupport
implements ModelDriven {
    DBConnection conn = new DBConnection();
    Connection connection = this.conn.getConnection();
    private String cust_name;
    private ContractModel customer = new ContractModel();
    private QuotationViewModel quotationViewModal = new QuotationViewModel();
    private QuotationIndexModel quotationIndex = new QuotationIndexModel();
    private List<QuotationIndexModel> index;
    private List<QuotationIndexModel> index1;
    private List<QuotationIndexModel> indexReports;
    private List<QuotationIndexModel> quoIndex;
    private List<QuotationIndexModel> quoIndex1;
    private List<QuotationIndexModel> quotationIndexList;
    private List<QuotationViewModel> quotationList;
    private List<QuotationIndexModel> viewQuotation;
    private SubmitQuotationModel submitQuotationName = new SubmitQuotationModel();
    private ContractModel contractmodel = new ContractModel();
    private QuotationIndexModel quotationIndex11 = new QuotationIndexModel();
    private FABRFCModel fabrfc = new FABRFCModel();
    private FABLabellingMachineModel fablabelingmc = new FABLabellingMachineModel();
    private HotFABMoldingMachineModel hotfabmoldingmc1 = new HotFABMoldingMachineModel();
    private HighPressureCompressorModel hpcmodel = new HighPressureCompressorModel();
    private LowPressureCompressorModel lpcmodel = new LowPressureCompressorModel();
    private ShrinkMachineModel shrinkmodal = new ShrinkMachineModel();
    private AutocasePackerModel autocasepacker1 = new AutocasePackerModel();
    private LabChemMicroBioModel labchemnio = new LabChemMicroBioModel();
    private InvestmentAndExpencesModel investandexp = new InvestmentAndExpencesModel();
    private TermsAndConditionsModel termsConditions1 = new TermsAndConditionsModel();
    private ProductWiseProductionCostModel pwpc1 = new ProductWiseProductionCostModel();
    private FlowChartModel flowchartmodal = new FlowChartModel();
    private List<QuotationIndexModel> finalizationList;
    private ROWaterTPModel rowater = new ROWaterTPModel();
    private List<ContractModel> coverDetails;
    private List<ContractModel> contractDetails;
    private List<QuotationIndexModel> quotationIndexList1;
    private List<QuotationIndexModel> quotationIndexSublist;
    private List<ROWaterTPModel> romaster;
    private List<ROWaterTPModel> roparts1;
    private List<ROWaterTPModel> rotechspecifications;
    private List<FABRFCModel> fabrfclist;
    private List<FABLabellingMachineModel> fablabelinglist;
    private List<HotFABMoldingMachineModel> hotfabmoldingmc;
    private List<HighPressureCompressorModel> hpc;
    private List<LowPressureCompressorModel> lpc;
    private List<LowPressureCompressorModel> lpcList;
    private List<ShrinkMachineModel> shrinkmodel;
    private List<AutocasePackerModel> autocasepacker;
    private List<LabChemMicroBioModel> labchembio;
    private List<LabChemMicroBioModel> labchemglass;
    private List<LabChemMicroBioModel> labchemchem;
    private List<LabChemMicroBioModel> labchemchem3;
    private List<LabChemMicroBioModel> labchemchem4;
    private List<InvestmentAndExpencesModel> investmentAndExp;
    private List<TermsAndConditionsModel> termsConditions11;
    private List<ProductWiseProductionCostModel> pwpc;
    private List<FlowChartModel> flowcharts;
    private List<QuotationIndexModel> q1;
    private List<QuotationIndexModel> q2;
    private List<QuotationIndexModel> fetchQuotationIndex;
    private List<QuotationIndexModel> quotationIndex1;

    public String getCust_name() {
        return this.cust_name;
    }

    public void setCust_name(String cust_name) {
        this.cust_name = cust_name;
    }

    public ContractModel getCustomer() {
        return this.customer;
    }

    public void setCustomer(ContractModel customer) {
        this.customer = customer;
    }

    public List<QuotationIndexModel> getFinalizationList() {
        return this.finalizationList;
    }

    public void setFinalizationList(List<QuotationIndexModel> finalizationList) {
        this.finalizationList = finalizationList;
    }

    public FlowChartModel getFlowchartmodal() {
        return this.flowchartmodal;
    }

    public void setFlowchartmodal(FlowChartModel flowchartmodal) {
        this.flowchartmodal = flowchartmodal;
    }

    public ProductWiseProductionCostModel getPwpc1() {
        return this.pwpc1;
    }

    public void setPwpc1(ProductWiseProductionCostModel pwpc1) {
        this.pwpc1 = pwpc1;
    }

    public TermsAndConditionsModel getTermsConditions1() {
        return this.termsConditions1;
    }

    public void setTermsConditions1(TermsAndConditionsModel termsConditions1) {
        this.termsConditions1 = termsConditions1;
    }

    public LabChemMicroBioModel getLabchemnio() {
        return this.labchemnio;
    }

    public void setLabchemnio(LabChemMicroBioModel labchemnio) {
        this.labchemnio = labchemnio;
    }

    public AutocasePackerModel getAutocasepacker1() {
        return this.autocasepacker1;
    }

    public void setAutocasepacker1(AutocasePackerModel autocasepacker1) {
        this.autocasepacker1 = autocasepacker1;
    }

    public ShrinkMachineModel getShrinkmodal() {
        return this.shrinkmodal;
    }

    public void setShrinkmodal(ShrinkMachineModel shrinkmodal) {
        this.shrinkmodal = shrinkmodal;
    }

    public List<ShrinkMachineModel> getShrinkmodel() {
        return this.shrinkmodel;
    }

    public void setShrinkmodel(List<ShrinkMachineModel> shrinkmodel) {
        this.shrinkmodel = shrinkmodel;
    }

    public HighPressureCompressorModel getHpcmodel() {
        return this.hpcmodel;
    }

    public void setHpcmodel(HighPressureCompressorModel hpcmodel) {
        this.hpcmodel = hpcmodel;
    }

    public HotFABMoldingMachineModel getHotfabmoldingmc1() {
        return this.hotfabmoldingmc1;
    }

    public void setHotfabmoldingmc1(HotFABMoldingMachineModel hotfabmoldingmc1) {
        this.hotfabmoldingmc1 = hotfabmoldingmc1;
    }

    public FABLabellingMachineModel getFablabelingmc() {
        return this.fablabelingmc;
    }

    public void setFablabelingmc(FABLabellingMachineModel fablabelingmc) {
        this.fablabelingmc = fablabelingmc;
    }

    public FABRFCModel getFabrfc() {
        return this.fabrfc;
    }

    public void setFabrfc(FABRFCModel fabrfc) {
        this.fabrfc = fabrfc;
    }

    public ROWaterTPModel getRowater() {
        return this.rowater;
    }

    public void setRowater(ROWaterTPModel rowater) {
        this.rowater = rowater;
    }

    public QuotationIndexModel getQuotationIndex11() {
        return this.quotationIndex;
    }

    public void setQuotationIndex1(QuotationIndexModel quotationIndex) {
        this.quotationIndex = quotationIndex;
    }

    public List<FlowChartModel> getFlowcharts() {
        return this.flowcharts;
    }

    public void setFlowcharts(List<FlowChartModel> flowcharts) {
        this.flowcharts = flowcharts;
    }

    public List<ProductWiseProductionCostModel> getPwpc() {
        return this.pwpc;
    }

    public void setPwpc(List<ProductWiseProductionCostModel> pwpc) {
        this.pwpc = pwpc;
    }

    public List<TermsAndConditionsModel> getTermsConditions11() {
        return this.termsConditions11;
    }

    public void setTermsConditions11(List<TermsAndConditionsModel> termsConditions11) {
        this.termsConditions11 = termsConditions11;
    }

    public InvestmentAndExpencesModel getInvestandexp() {
        return this.investandexp;
    }

    public void setInvestandexp(InvestmentAndExpencesModel investandexp) {
        this.investandexp = investandexp;
    }

    public List<FABRFCModel> getFabrfclist() {
        return this.fabrfclist;
    }

    public void setFabrfclist(List<FABRFCModel> fabrfclist) {
        this.fabrfclist = fabrfclist;
    }

    public List<LowPressureCompressorModel> getLpcList() {
        return this.lpcList;
    }

    public void setLpcList(List<LowPressureCompressorModel> lpcList) {
        this.lpcList = lpcList;
    }

    public List<InvestmentAndExpencesModel> getInvestmentAndExp() {
        return this.investmentAndExp;
    }

    public void setInvestmentAndExp(List<InvestmentAndExpencesModel> investmentAndExp) {
        this.investmentAndExp = investmentAndExp;
    }

    public List<LabChemMicroBioModel> getLabchemchem4() {
        return this.labchemchem4;
    }

    public void setLabchemchem4(List<LabChemMicroBioModel> labchemchem4) {
        this.labchemchem4 = labchemchem4;
    }

    public List<LabChemMicroBioModel> getLabchemchem3() {
        return this.labchemchem3;
    }

    public void setLabchemchem3(List<LabChemMicroBioModel> labchemchem3) {
        this.labchemchem3 = labchemchem3;
    }

    public List<LabChemMicroBioModel> getLabchemchem() {
        return this.labchemchem;
    }

    public void setLabchemchem(List<LabChemMicroBioModel> labchemchem) {
        this.labchemchem = labchemchem;
    }

    public List<LabChemMicroBioModel> getLabchemglass() {
        return this.labchemglass;
    }

    public void setLabchemglass(List<LabChemMicroBioModel> labchemglass) {
        this.labchemglass = labchemglass;
    }

    public List<LabChemMicroBioModel> getLabchembio() {
        return this.labchembio;
    }

    public void setLabchembio(List<LabChemMicroBioModel> labchembio) {
        this.labchembio = labchembio;
    }

    public List<AutocasePackerModel> getAutocasepacker() {
        return this.autocasepacker;
    }

    public void setAutocasepacker(List<AutocasePackerModel> autocasepacker) {
        this.autocasepacker = autocasepacker;
    }

    public LowPressureCompressorModel getLpcmodel() {
        return this.lpcmodel;
    }

    public void setLpcmodel(LowPressureCompressorModel lpcmodel) {
        this.lpcmodel = lpcmodel;
    }

    public List<LowPressureCompressorModel> getLpc() {
        return this.lpc;
    }

    public void setLpc(List<LowPressureCompressorModel> lpc) {
        this.lpc = lpc;
    }

    public List<HighPressureCompressorModel> getHpc() {
        return this.hpc;
    }

    public void setHpc(List<HighPressureCompressorModel> hpc) {
        this.hpc = hpc;
    }

    public List<HotFABMoldingMachineModel> getHotfabmoldingmc() {
        return this.hotfabmoldingmc;
    }

    public void setHotfabmoldingmc(List<HotFABMoldingMachineModel> hotfabmoldingmc) {
        this.hotfabmoldingmc = hotfabmoldingmc;
    }

    public List<FABLabellingMachineModel> getFablabelinglist() {
        return this.fablabelinglist;
    }

    public void setFablabelinglist(List<FABLabellingMachineModel> fablabelinglist) {
        this.fablabelinglist = fablabelinglist;
    }

    public List<ROWaterTPModel> getRotechspecifications() {
        return this.rotechspecifications;
    }

    public void setRotechspecifications(List<ROWaterTPModel> rotechspecifications) {
        this.rotechspecifications = rotechspecifications;
    }

    public List<ROWaterTPModel> getRoparts1() {
        return this.roparts1;
    }

    public void setRoparts1(List<ROWaterTPModel> roparts1) {
        this.roparts1 = roparts1;
    }

    public List<ROWaterTPModel> getRomaster() {
        return this.romaster;
    }

    public void setRomaster(List<ROWaterTPModel> romaster) {
        this.romaster = romaster;
    }

    public List<QuotationIndexModel> getQuotationIndexSublist() {
        return this.quotationIndexSublist;
    }

    public void setQuotationIndexSublist(List<QuotationIndexModel> quotationIndexSublist) {
        this.quotationIndexSublist = quotationIndexSublist;
    }

    public List<QuotationIndexModel> getQuotationIndexList11() {
        return this.quotationIndexList;
    }

    public void setQuotationIndexList11(List<QuotationIndexModel> quotationIndexList) {
        this.quotationIndexList = quotationIndexList;
    }

    public SubmitQuotationModel getSubmitQuotationName() {
        return this.submitQuotationName;
    }

    public void setSubmitQuotationName(SubmitQuotationModel submitQuotationName) {
        this.submitQuotationName = submitQuotationName;
    }

    public ContractModel getContractmodel() {
        return this.contractmodel;
    }

    public void setContractmodel(ContractModel contractmodel) {
        this.contractmodel = contractmodel;
    }

    public List<ContractModel> getCoverDetails() {
        return this.coverDetails;
    }

    public void setCoverDetails(List<ContractModel> coverDetails) {
        this.coverDetails = coverDetails;
    }

    public List<ContractModel> getContractDetails() {
        return this.contractDetails;
    }

    public void setContractDetails(List<ContractModel> contractDetails) {
        this.contractDetails = contractDetails;
    }

    public List<QuotationIndexModel> getViewQuotation() {
        return this.viewQuotation;
    }

    public void setViewQuotation(List<QuotationIndexModel> viewQuotation) {
        this.viewQuotation = viewQuotation;
    }

    public QuotationViewModel getQuotationViewModal() {
        return this.quotationViewModal;
    }

    public void setQuotationViewModal(QuotationViewModel quotationViewModal) {
        this.quotationViewModal = quotationViewModal;
    }

    public List<QuotationViewModel> getQuotationList() {
        return this.quotationList;
    }

    public void setQuotationList(List<QuotationViewModel> quotationList) {
        this.quotationList = quotationList;
    }

    public List<QuotationIndexModel> getFetchQuotationIndex() {
        return this.fetchQuotationIndex;
    }

    public void setFetchQuotationIndex(List<QuotationIndexModel> fetchQuotationIndex) {
        this.fetchQuotationIndex = fetchQuotationIndex;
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

    public void setQuotationIndexList(List<QuotationIndexModel> quotationIndexList) {
        this.quotationIndexList = quotationIndexList;
    }

    public List<QuotationIndexModel> getQuoIndex1() {
        return this.quoIndex1;
    }

    public void setQuoIndex1(List<QuotationIndexModel> quoIndex1) {
        this.quoIndex1 = quoIndex1;
    }

    public List<QuotationIndexModel> getQuoIndex() {
        return this.quoIndex;
    }

    public void setQuoIndex(List<QuotationIndexModel> quoIndex) {
        this.quoIndex = quoIndex;
    }

    public List<QuotationIndexModel> getIndexReports() {
        return this.indexReports;
    }

    public void setIndexReports(List<QuotationIndexModel> indexReports) {
        this.indexReports = indexReports;
    }

    public List<QuotationIndexModel> getIndex1() {
        return this.index1;
    }

    public void setIndex1(List<QuotationIndexModel> index1) {
        this.index1 = index1;
    }

    public List<QuotationIndexModel> getIndex() {
        return this.index;
    }

    public void setIndex(List<QuotationIndexModel> index) {
        this.index = index;
    }

    public QuotationIndexModel getQuotationIndex() {
        return this.quotationIndex;
    }

    public void setQuotationIndex(QuotationIndexModel quotationIndex) {
        this.quotationIndex = quotationIndex;
    }

    public List<QuotationIndexModel> getQuotationIndex1() {
        return this.quotationIndex1;
    }

    public void setQuotationIndex1(List<QuotationIndexModel> quotationIndex1) {
        this.quotationIndex1 = quotationIndex1;
    }

    public void setQuotationIndex11(QuotationIndexModel quotationIndex11) {
        this.quotationIndex11 = quotationIndex11;
    }

    public String finalizationReportsDetails() {
        try {
            this.finalizationList = new QuotationIndexDAO().fetchFinalizationReports(this.quotationIndex);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("finalizationList size::" + this.finalizationList);
        String response = this.finalizationList != null ? "success" : "fail";
        return response;
    }

    public String viewQuotationReports() {
        String response = null;
        HttpServletRequest request = ServletActionContext.getRequest();
        String quotation_id = request.getParameter("quotation_id");
        int quo_id = Integer.parseInt(quotation_id);
        boolean max_count = false;
        int i = 1;
        try {
            PreparedStatement pst = this.connection.prepareStatement("SELECT `id`, `name_of_index`, `select_quotation`, `quotation_id` FROM `edit_quotation_index` WHERE `quotation_id`=" + quotation_id);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                if (rs.getString(2).equals("")) continue;
                int id = rs.getInt(1);
                String name_of_index = rs.getString(2);
                String select_quotation = rs.getString(3);
                int quot_id = rs.getInt(4);
                System.out.println("select_quotation" + i + ":" + select_quotation);
                ++i;
                this.coverDetails = new SubmitQuotationDAO().fetchCoverDetails(this.contractmodel, quot_id);
                this.contractDetails = new SubmitQuotationDAO().getContractDetails(this.contractmodel, quot_id);
                this.quotationIndexList = new SubmitQuotationDAO().fetchQuotationIndexList(this.quotationIndex, "6000LPH");
                if (name_of_index.equals("RO WATER TREATMENT PLANT")) {
                    this.romaster = new SubmitQuotationDAO().fetchROMaster(this.rowater, select_quotation);
                    this.rotechspecifications = new SubmitQuotationDAO().fetchTechnicalSpecifications(this.romaster, select_quotation);
                }
                if (name_of_index.equals("FULLY AUTO RINSSING, FILLING AND CAPING MACHINE")) {
                    this.fabrfclist = new SubmitQuotationDAO().fetchFABRFCDetails(this.fabrfc, select_quotation);
                }
                if (name_of_index.equals("Fully Auto Bottle Labelling Machine")) {
                    this.fablabelinglist = new SubmitQuotationDAO().fetchFABLabelingDetails(this.fablabelingmc, select_quotation);
                }
                if (name_of_index.equals("Hot Fill Fully Auto Blow Molding Machine")) {
                    this.hotfabmoldingmc = new SubmitQuotationDAO().fetchhotfabmoldingmc(this.hotfabmoldingmc1, select_quotation);
                }
                if (name_of_index.equals("High Pressure Compressor")) {
                    this.hpc = new SubmitQuotationDAO().fetchHPCDetails(this.hpcmodel, select_quotation);
                }
                if (name_of_index.equals("Low Pressure Compressor")) {
                    this.lpc = new SubmitQuotationDAO().fetchlpcDetails(this.lpcmodel, select_quotation);
                    this.lpcList = new SubmitQuotationDAO().fetchLpcSpDetails(this.lpcmodel, select_quotation);
                }
                if (name_of_index.equals("SHRINK MACHINE")) {
                    this.shrinkmodel = new SubmitQuotationDAO().fetchShrinkMCDetails(this.shrinkmodal, select_quotation);
                }
                if (name_of_index.equals("Autocase Packer")) {
                    this.autocasepacker = new SubmitQuotationDAO().fetchAutocasePAcker(this.autocasepacker1, select_quotation);
                }
                if (name_of_index.equals("Laboratories : Chemical & Microbiology")) {
                    this.labchembio = new SubmitQuotationDAO().fetchlabchembioDetails(this.labchemnio, select_quotation);
                    this.labchemglass = new SubmitQuotationDAO().fetchlabchembioDetails1(this.labchemnio, select_quotation);
                    this.labchemchem = new SubmitQuotationDAO().fetchlabchembioDetails2(this.labchemnio, select_quotation);
                    this.labchemchem3 = new SubmitQuotationDAO().fetchlabchembioDetails3(this.labchemnio, select_quotation);
                    this.labchemchem4 = new SubmitQuotationDAO().fetchlabchembioDetails4(this.labchemnio, select_quotation);
                }
                this.investmentAndExp = new SubmitQuotationDAO().fetchInvestmentAndExp(this.investandexp, quo_id);
                if (name_of_index.equals("Commercial Terms And Conditions")) {
                    this.termsConditions11 = new SubmitQuotationDAO().fetchTermsConditionsDetails(this.termsConditions1, select_quotation);
                }
                if (name_of_index.equals("Product Wise Production Cost")) {
                    this.pwpc = new SubmitQuotationDAO().fetchPWPC(this.pwpc1, select_quotation);
                }
                if (name_of_index.equals("Manufacturing Process Flow Chart")) {
                    this.flowcharts = new SubmitQuotationDAO().fetchFlowChartsDetails(this.flowchartmodal, select_quotation);
                }
                response = this.coverDetails.size() > 0 ? "success" : "fail";
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        return response;
    }

    public String fetchCustomerDetails() {
        System.out.println("quotationViewModal:" + this.quotationViewModal.getLead_no());
        try {
            this.quotationList = new QuotationViewDAO().fetchCustomerDetails(this.quotationViewModal);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("quotationList.size():" + this.quotationList.size());
        String response = this.quotationList != null ? "success" : "fail";
        return response;
    }

    public String execute() {
        return "success";
    }

    public String insert_Quotation_Index() {
        int i = new QuotationIndexDAO().insert_Quotation_Index(this.quotationIndex);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchQuotationIndexDetails() {
        this.index = new QuotationIndexDAO().fetchQuotationIndex(this.quotationIndex);
        this.index1 = new QuotationIndexDAO().fetchQuotationIndex1(this.quotationIndex);
        String response = this.index1.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchQuotationIndexReportsDetails() {
        this.indexReports = new QuotationIndexDAO().fetchQuotationIndexReportsDetails(this.quotationIndex);
        String response = this.indexReports.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateQuoIndex() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String updateQuotationIndexId = request.getParameter("quotation_index_id");
        this.quoIndex = new QuotationIndexDAO().fetchForUpdateQuoIndex(this.quotationIndex, updateQuotationIndexId);
        this.quoIndex1 = new QuotationIndexDAO().fetchForUpdateQuoIndex1(this.quotationIndex, updateQuotationIndexId);
        String response = this.quoIndex.size() > 0 ? "success" : "success";
        return response;
    }

    public String updateQuotationIndex() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String updateQuotationIndexId = request.getParameter("update_quo_index");
        int i = new QuotationIndexDAO().updateQuotationIndex(this.quotationIndex, updateQuotationIndexId);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteQuotationIndex() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String updateQuotationIndexId = request.getParameter("quotation_index_id");
        int i = new QuotationIndexDAO().deleteQuotationIndex(this.quotationIndex, updateQuotationIndexId);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String getQuotationIndexList() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String quotation_name = request.getParameter("quotation_name");
        this.quotationIndexList = new QuotationIndexDAO().fetchQuotationIndexList(this.quotationIndex, quotation_name);
        String response = this.quotationIndexList.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchQuotationIndexDetails1() {
        String response = null;
        HttpServletRequest request = ServletActionContext.getRequest();
        String quotation_id = request.getParameter("quotation_edit_id");
        String quotation_edit_id = request.getParameter("quotation_edit_id");
        String ref_no = request.getParameter("ref_no");
        String requiredDate = request.getParameter("requiredDate");
        String to = request.getParameter("to");
        String name1 = request.getParameter("name1");
        String name2 = request.getParameter("name2");
        String address = request.getParameter("address");
        String state = request.getParameter("state");
        String city = request.getParameter("city");
        String contact = request.getParameter("contact");
        String email = request.getParameter("email");
        String subject = request.getParameter("subject");
        String pincode = request.getParameter("pincode");
        String proCoOrdiName = request.getParameter("proCoOrdiName");
        String proCoOrdiContactNo = request.getParameter("proCoOrdiContactNo");
        int status = new ContractDAO().update_contractor(this.customer, quotation_edit_id, ref_no, requiredDate, to, name1, name2, address, state, city, contact, email, subject, pincode, proCoOrdiName, proCoOrdiContactNo);
        System.out.println("quotation_id:in quotation index action" + quotation_edit_id + "quo_edit_id:" + quotation_id);
        this.q1 = new QuotationIndexDAO().fetchQ1(this.quotationIndex);
        this.q2 = new QuotationIndexDAO().fetchQ2(this.quotationIndex, quotation_id);
        response = this.q1.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.quotationIndex;
    }

    public List<QuotationIndexModel> getQuotationIndexList1() {
        return this.quotationIndexList1;
    }

    public void setQuotationIndexList1(List<QuotationIndexModel> quotationIndexList1) {
        this.quotationIndexList1 = quotationIndexList1;
    }
}

