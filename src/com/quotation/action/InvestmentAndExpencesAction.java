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
import com.master.model.ContractModel;
import com.opensymphony.xwork2.ActionSupport;
import com.opensymphony.xwork2.ModelDriven;
import com.quotation.dao.InvestmentAndExpencesDAO;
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

public class InvestmentAndExpencesAction
extends ActionSupport
implements ModelDriven {
    private InvestmentAndExpencesModel investAndExpences1 = new InvestmentAndExpencesModel();
    private SubmitQuotationModel submitQuotationName = new SubmitQuotationModel();
    private ROWaterTPModel rowater = new ROWaterTPModel();
    private ContractModel contractmodel = new ContractModel();
    private QuotationIndexModel quotationIndex1 = new QuotationIndexModel();
    private FABRFCModel fabrfc = new FABRFCModel();
    private FABLabellingMachineModel fablabelingmc = new FABLabellingMachineModel();
    private HotFABMoldingMachineModel hotfabmoldingmc1 = new HotFABMoldingMachineModel();
    private HighPressureCompressorModel hpcmodel = new HighPressureCompressorModel();
    private LowPressureCompressorModel lpcmodel = new LowPressureCompressorModel();
    private ShrinkMachineModel shrinkmodal = new ShrinkMachineModel();
    private AutocasePackerModel autocasepacker1 = new AutocasePackerModel();
    private LabChemMicroBioModel labchemnio = new LabChemMicroBioModel();
    private InvestmentAndExpencesModel investexpenses = new InvestmentAndExpencesModel();
    private TermsAndConditionsModel termsConditions1 = new TermsAndConditionsModel();
    private ProductWiseProductionCostModel pwpc1 = new ProductWiseProductionCostModel();
    private FlowChartModel flowchartmodal = new FlowChartModel();
    private InvestmentAndExpencesModel investAndExpences = new InvestmentAndExpencesModel();
    private QuotationIndexModel quotationIndex = new QuotationIndexModel();
    private List<InvestmentAndExpencesModel> investmentExp;
    private List<InvestmentAndExpencesModel> investmentExp1;
    private List<InvestmentAndExpencesModel> investmentExp2;
    private List<InvestmentAndExpencesModel> investmentExp3;
    private List<ContractModel> coverDetails;
    private List<ContractModel> contractDetails;
    private List<QuotationIndexModel> quotationIndexList;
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

    public ROWaterTPModel getRowater() {
        return this.rowater;
    }

    public void setRowater(ROWaterTPModel rowater) {
        this.rowater = rowater;
    }

    public QuotationIndexModel getQuotationIndex() {
        return this.quotationIndex1;
    }

    public void setQuotationIndex(QuotationIndexModel quotationIndex) {
        this.quotationIndex1 = quotationIndex;
    }

    public InvestmentAndExpencesModel getInvestAndExpences1() {
        return this.investAndExpences1;
    }

    public void setInvestAndExpences1(InvestmentAndExpencesModel investAndExpences1) {
        this.investAndExpences1 = investAndExpences1;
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

    public QuotationIndexModel getQuotationIndex1() {
        return this.quotationIndex1;
    }

    public void setQuotationIndex1(QuotationIndexModel quotationIndex1) {
        this.quotationIndex1 = quotationIndex1;
    }

    public FABRFCModel getFabrfc() {
        return this.fabrfc;
    }

    public void setFabrfc(FABRFCModel fabrfc) {
        this.fabrfc = fabrfc;
    }

    public FABLabellingMachineModel getFablabelingmc() {
        return this.fablabelingmc;
    }

    public void setFablabelingmc(FABLabellingMachineModel fablabelingmc) {
        this.fablabelingmc = fablabelingmc;
    }

    public HotFABMoldingMachineModel getHotfabmoldingmc1() {
        return this.hotfabmoldingmc1;
    }

    public void setHotfabmoldingmc1(HotFABMoldingMachineModel hotfabmoldingmc1) {
        this.hotfabmoldingmc1 = hotfabmoldingmc1;
    }

    public HighPressureCompressorModel getHpcmodel() {
        return this.hpcmodel;
    }

    public void setHpcmodel(HighPressureCompressorModel hpcmodel) {
        this.hpcmodel = hpcmodel;
    }

    public LowPressureCompressorModel getLpcmodel() {
        return this.lpcmodel;
    }

    public void setLpcmodel(LowPressureCompressorModel lpcmodel) {
        this.lpcmodel = lpcmodel;
    }

    public ShrinkMachineModel getShrinkmodal() {
        return this.shrinkmodal;
    }

    public void setShrinkmodal(ShrinkMachineModel shrinkmodal) {
        this.shrinkmodal = shrinkmodal;
    }

    public AutocasePackerModel getAutocasepacker1() {
        return this.autocasepacker1;
    }

    public void setAutocasepacker1(AutocasePackerModel autocasepacker1) {
        this.autocasepacker1 = autocasepacker1;
    }

    public LabChemMicroBioModel getLabchemnio() {
        return this.labchemnio;
    }

    public void setLabchemnio(LabChemMicroBioModel labchemnio) {
        this.labchemnio = labchemnio;
    }

    public InvestmentAndExpencesModel getInvestexpenses() {
        return this.investexpenses;
    }

    public void setInvestexpenses(InvestmentAndExpencesModel investexpenses) {
        this.investexpenses = investexpenses;
    }

    public TermsAndConditionsModel getTermsConditions1() {
        return this.termsConditions1;
    }

    public void setTermsConditions1(TermsAndConditionsModel termsConditions1) {
        this.termsConditions1 = termsConditions1;
    }

    public ProductWiseProductionCostModel getPwpc1() {
        return this.pwpc1;
    }

    public void setPwpc1(ProductWiseProductionCostModel pwpc1) {
        this.pwpc1 = pwpc1;
    }

    public FlowChartModel getFlowchartmodal() {
        return this.flowchartmodal;
    }

    public void setFlowchartmodal(FlowChartModel flowchartmodal) {
        this.flowchartmodal = flowchartmodal;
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

    public List<QuotationIndexModel> getQuotationIndexList() {
        return this.quotationIndexList;
    }

    public void setQuotationIndexList(List<QuotationIndexModel> quotationIndexList) {
        this.quotationIndexList = quotationIndexList;
    }

    public List<QuotationIndexModel> getQuotationIndexSublist() {
        return this.quotationIndexSublist;
    }

    public void setQuotationIndexSublist(List<QuotationIndexModel> quotationIndexSublist) {
        this.quotationIndexSublist = quotationIndexSublist;
    }

    public List<ROWaterTPModel> getRomaster() {
        return this.romaster;
    }

    public void setRomaster(List<ROWaterTPModel> romaster) {
        this.romaster = romaster;
    }

    public List<ROWaterTPModel> getRoparts1() {
        return this.roparts1;
    }

    public void setRoparts1(List<ROWaterTPModel> roparts1) {
        this.roparts1 = roparts1;
    }

    public List<ROWaterTPModel> getRotechspecifications() {
        return this.rotechspecifications;
    }

    public void setRotechspecifications(List<ROWaterTPModel> rotechspecifications) {
        this.rotechspecifications = rotechspecifications;
    }

    public List<FABRFCModel> getFabrfclist() {
        return this.fabrfclist;
    }

    public void setFabrfclist(List<FABRFCModel> fabrfclist) {
        this.fabrfclist = fabrfclist;
    }

    public List<FABLabellingMachineModel> getFablabelinglist() {
        return this.fablabelinglist;
    }

    public void setFablabelinglist(List<FABLabellingMachineModel> fablabelinglist) {
        this.fablabelinglist = fablabelinglist;
    }

    public List<HotFABMoldingMachineModel> getHotfabmoldingmc() {
        return this.hotfabmoldingmc;
    }

    public void setHotfabmoldingmc(List<HotFABMoldingMachineModel> hotfabmoldingmc) {
        this.hotfabmoldingmc = hotfabmoldingmc;
    }

    public List<HighPressureCompressorModel> getHpc() {
        return this.hpc;
    }

    public void setHpc(List<HighPressureCompressorModel> hpc) {
        this.hpc = hpc;
    }

    public List<LowPressureCompressorModel> getLpc() {
        return this.lpc;
    }

    public void setLpc(List<LowPressureCompressorModel> lpc) {
        this.lpc = lpc;
    }

    public List<LowPressureCompressorModel> getLpcList() {
        return this.lpcList;
    }

    public void setLpcList(List<LowPressureCompressorModel> lpcList) {
        this.lpcList = lpcList;
    }

    public List<ShrinkMachineModel> getShrinkmodel() {
        return this.shrinkmodel;
    }

    public void setShrinkmodel(List<ShrinkMachineModel> shrinkmodel) {
        this.shrinkmodel = shrinkmodel;
    }

    public List<AutocasePackerModel> getAutocasepacker() {
        return this.autocasepacker;
    }

    public void setAutocasepacker(List<AutocasePackerModel> autocasepacker) {
        this.autocasepacker = autocasepacker;
    }

    public List<LabChemMicroBioModel> getLabchembio() {
        return this.labchembio;
    }

    public void setLabchembio(List<LabChemMicroBioModel> labchembio) {
        this.labchembio = labchembio;
    }

    public List<LabChemMicroBioModel> getLabchemglass() {
        return this.labchemglass;
    }

    public void setLabchemglass(List<LabChemMicroBioModel> labchemglass) {
        this.labchemglass = labchemglass;
    }

    public List<LabChemMicroBioModel> getLabchemchem() {
        return this.labchemchem;
    }

    public void setLabchemchem(List<LabChemMicroBioModel> labchemchem) {
        this.labchemchem = labchemchem;
    }

    public List<LabChemMicroBioModel> getLabchemchem3() {
        return this.labchemchem3;
    }

    public void setLabchemchem3(List<LabChemMicroBioModel> labchemchem3) {
        this.labchemchem3 = labchemchem3;
    }

    public List<LabChemMicroBioModel> getLabchemchem4() {
        return this.labchemchem4;
    }

    public void setLabchemchem4(List<LabChemMicroBioModel> labchemchem4) {
        this.labchemchem4 = labchemchem4;
    }

    public List<InvestmentAndExpencesModel> getInvestmentAndExp() {
        return this.investmentAndExp;
    }

    public void setInvestmentAndExp(List<InvestmentAndExpencesModel> investmentAndExp) {
        this.investmentAndExp = investmentAndExp;
    }

    public List<TermsAndConditionsModel> getTermsConditions11() {
        return this.termsConditions11;
    }

    public void setTermsConditions11(List<TermsAndConditionsModel> termsConditions11) {
        this.termsConditions11 = termsConditions11;
    }

    public List<ProductWiseProductionCostModel> getPwpc() {
        return this.pwpc;
    }

    public void setPwpc(List<ProductWiseProductionCostModel> pwpc) {
        this.pwpc = pwpc;
    }

    public List<FlowChartModel> getFlowcharts() {
        return this.flowcharts;
    }

    public void setFlowcharts(List<FlowChartModel> flowcharts) {
        this.flowcharts = flowcharts;
    }

    public List<InvestmentAndExpencesModel> getInvestmentExp2() {
        return this.investmentExp2;
    }

    public void setInvestmentExp2(List<InvestmentAndExpencesModel> investmentExp2) {
        this.investmentExp2 = investmentExp2;
    }

    public List<InvestmentAndExpencesModel> getInvestmentExp3() {
        return this.investmentExp3;
    }

    public void setInvestmentExp3(List<InvestmentAndExpencesModel> investmentExp3) {
        this.investmentExp3 = investmentExp3;
    }

    public List<InvestmentAndExpencesModel> getInvestmentExp1() {
        return this.investmentExp1;
    }

    public void setInvestmentExp1(List<InvestmentAndExpencesModel> investmentExp1) {
        this.investmentExp1 = investmentExp1;
    }

    public List<InvestmentAndExpencesModel> getInvestmentExp() {
        return this.investmentExp;
    }

    public void setInvestmentExp(List<InvestmentAndExpencesModel> investmentExp) {
        this.investmentExp = investmentExp;
    }

    public InvestmentAndExpencesModel getInvestAndExpences() {
        return this.investAndExpences1;
    }

    public void setInvestAndExpences(InvestmentAndExpencesModel investAndExpences) {
        this.investAndExpences1 = investAndExpences;
    }

    public String execute() {
        return "success";
    }

    public String insert_investment_expences() {
        int max_count = 0;
        DBConnection connection = new DBConnection();
        Connection conn = connection.getConnection();
        HttpServletRequest request = ServletActionContext.getRequest();
        String quotation_name = request.getParameter("getQuotation_name");
        String lead_no = request.getParameter("lead_no");
        String customer_name = request.getParameter("customer_name");
        int quotation_id = 0;
        try {
            PreparedStatement pst3 = conn.prepareStatement("SELECT MAX(quotation_id) FROM customer_master");
            ResultSet result = pst3.executeQuery();
            if (result.next()) {
                int id;
                quotation_id = id = result.getInt(1);
                System.out.println("quottaion_id:" + quotation_id);
            }
        }
        catch (SQLException e3) {
            e3.printStackTrace();
        }
        int i = new InvestmentAndExpencesDAO().insertInvestmentAndExp(this.investAndExpences1, quotation_id, lead_no);
        int max_invest_exp_id = 0;
        try {
            PreparedStatement pst2 = conn.prepareStatement("SELECT MAX(invest_exp_id) FROM investmt_exp_config_master");
            ResultSet rs3 = pst2.executeQuery();
            while (rs3.next()) {
                max_invest_exp_id = rs3.getInt(1);
            }
        }
        catch (SQLException e2) {
            e2.printStackTrace();
        }
        try {
            PreparedStatement pst1 = conn.prepareStatement("SELECT MAX(quotation_id) FROM customer_master");
            ResultSet rs1 = pst1.executeQuery();
            if (rs1.next()) {
                max_count = rs1.getInt(1);
            }
        }
        catch (SQLException e1) {
            e1.printStackTrace();
        }
        this.coverDetails = new SubmitQuotationDAO().fetchCoverDetails(this.contractmodel, max_count);
        this.contractDetails = new SubmitQuotationDAO().getContractDetails(this.contractmodel, max_count);
        this.quotationIndexList = new SubmitQuotationDAO().fetchQuotationIndexList(this.quotationIndex1, "6000LPH");
        try {
            PreparedStatement pst = conn.prepareStatement("SELECT `name_of_index`, `select_quotation` FROM `edit_quotation_index` WHERE `quotation_id`=" + max_count);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String name_of_index = rs.getString(1);
                String select_quotation_name = rs.getString(2);
                System.out.println("quottaion:" + name_of_index);
                if (name_of_index.equals("RO WATER TREATMENT PLANT")) {
                    this.romaster = new SubmitQuotationDAO().fetchROMaster(this.rowater, select_quotation_name);
                    this.rotechspecifications = new SubmitQuotationDAO().fetchTechnicalSpecifications(this.romaster, select_quotation_name);
                }
                if (name_of_index.equals("FULLY AUTO RINSSING, FILLING AND CAPING MACHINE")) {
                    this.fabrfclist = new SubmitQuotationDAO().fetchFABRFCDetails(this.fabrfc, select_quotation_name);
                }
                if (name_of_index.equals("Fully Auto Bottle Labelling Machine")) {
                    this.fablabelinglist = new SubmitQuotationDAO().fetchFABLabelingDetails(this.fablabelingmc, select_quotation_name);
                }
                if (name_of_index.equals("Hot Fill Fully Auto Blow Molding Machine")) {
                    this.hotfabmoldingmc = new SubmitQuotationDAO().fetchhotfabmoldingmc(this.hotfabmoldingmc1, select_quotation_name);
                }
                if (name_of_index.equals("High Pressure Compressor")) {
                    this.hpc = new SubmitQuotationDAO().fetchHPCDetails(this.hpcmodel, select_quotation_name);
                }
                if (name_of_index.equals("Low Pressure Compressor")) {
                    this.lpc = new SubmitQuotationDAO().fetchlpcDetails(this.lpcmodel, select_quotation_name);
                    this.lpcList = new SubmitQuotationDAO().fetchLpcSpDetails(this.lpcmodel, select_quotation_name);
                }
                if (name_of_index.equals("SHRINK MACHINE")) {
                    this.shrinkmodel = new SubmitQuotationDAO().fetchShrinkMCDetails(this.shrinkmodal, select_quotation_name);
                }
                if (name_of_index.equals("Autocase Packer")) {
                    this.autocasepacker = new SubmitQuotationDAO().fetchAutocasePAcker(this.autocasepacker1, select_quotation_name);
                }
                if (name_of_index.equals("Laboratories : Chemical & Microbiology")) {
                    this.labchembio = new SubmitQuotationDAO().fetchlabchembioDetails(this.labchemnio, select_quotation_name);
                    this.labchemglass = new SubmitQuotationDAO().fetchlabchembioDetails1(this.labchemnio, select_quotation_name);
                    this.labchemchem = new SubmitQuotationDAO().fetchlabchembioDetails2(this.labchemnio, select_quotation_name);
                    this.labchemchem3 = new SubmitQuotationDAO().fetchlabchembioDetails3(this.labchemnio, select_quotation_name);
                    this.labchemchem4 = new SubmitQuotationDAO().fetchlabchembioDetails4(this.labchemnio, select_quotation_name);
                }
                if (name_of_index.equals("Commercial Terms And Conditions")) {
                    this.termsConditions11 = new SubmitQuotationDAO().fetchTermsConditionsDetails(this.termsConditions1, select_quotation_name);
                }
                if (name_of_index.equals("Product Wise Production Cost")) {
                    this.pwpc = new SubmitQuotationDAO().fetchPWPC(this.pwpc1, select_quotation_name);
                }
                if (!name_of_index.equals("Manufacturing Process Flow Chart")) continue;
                this.flowcharts = new SubmitQuotationDAO().fetchFlowChartsDetails(this.flowchartmodal, select_quotation_name);
            }
            String name = request.getParameter("name");
            System.out.println("invest and exp1:" + name);
            if (name.equalsIgnoreCase("INVESTMENT AND EXPENCES FOR PROJECT AS PER BIS")) {
                System.out.println("invest and exp2:" + name);
                this.investmentAndExp = new SubmitQuotationDAO().fetchInvestmentAndExp(this.investexpenses, max_invest_exp_id);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String fetchInvestmentAndExp() {
        DBConnection conn = new DBConnection();
        Connection connection = conn.getConnection();
        HttpServletRequest request = ServletActionContext.getRequest();
        int id = 0;
        try {
            PreparedStatement pst1 = connection.prepareStatement("SELECT MAX(quotation_id) FROM customer_master");
            ResultSet rs1 = pst1.executeQuery();
            if (rs1.next()) {
                id = rs1.getInt(1);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("quottaion_id 1:" + id);
        String counter = request.getParameter("counter");
        String lead_no = request.getParameter("lead_no");
        String customer_name = request.getParameter("customer_name");
        String quotation_name = request.getParameter("quotation_name");
        int i = new QuotationViewDAO().insert_quotation_view(this.quotationIndex1, customer_name, id, lead_no, counter);
        this.investmentExp1 = new InvestmentAndExpencesDAO().fetchInvestmenexp(this.investAndExpences1);
        this.investmentExp = new InvestmentAndExpencesDAO().fetchInvestmentAndExp(this.investAndExpences1);
        String response = this.investmentExp.size() > 0 ? "success" : "fail";
        return response;
    }

    public String fetchForUpdateInvestmentAndExp() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String investmentAndExpId = request.getParameter("investmentAndExpId");
        this.investmentExp2 = new InvestmentAndExpencesDAO().fetchInvestmentAndExp2(this.investAndExpences1, investmentAndExpId);
        this.investmentExp3 = new InvestmentAndExpencesDAO().fetchInvestmenexp3(this.investAndExpences1, investmentAndExpId);
        String response = this.investmentExp2.size() > 0 ? "success" : "fail";
        return response;
    }

    public String updateInvestmentAndExpenses() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String investmentAndExpId = request.getParameter("invest_exp_id");
        int i = new InvestmentAndExpencesDAO().updateInvestmentAndExpenses(this.investAndExpences1, investmentAndExpId);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public String deleteInvestAndExp() {
        HttpServletRequest request = ServletActionContext.getRequest();
        String investmentAndExpId = request.getParameter("investmentAndExpId");
        int i = new InvestmentAndExpencesDAO().deleteInvestAndExp(this.investAndExpences1, investmentAndExpId);
        String response = i > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.investAndExpences1;
    }
}

