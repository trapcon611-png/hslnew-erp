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

public class SubmitQuotationAction
extends ActionSupport
implements ModelDriven {
    private InvestmentAndExpencesModel investAndExpences = new InvestmentAndExpencesModel();
    private ContractModel customer = new ContractModel();
    private SubmitQuotationModel submitQuotationName = new SubmitQuotationModel();
    private ContractModel contractmodel = new ContractModel();
    private QuotationIndexModel quotationIndex = new QuotationIndexModel();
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
    private ROWaterTPModel rowater = new ROWaterTPModel();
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

    public InvestmentAndExpencesModel getInvestAndExpences() {
        return this.investAndExpences;
    }

    public void setInvestAndExpences(InvestmentAndExpencesModel investAndExpences) {
        this.investAndExpences = investAndExpences;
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

    public QuotationIndexModel getQuotationIndex() {
        return this.quotationIndex;
    }

    public void setQuotationIndex(QuotationIndexModel quotationIndex) {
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

    public List<QuotationIndexModel> getQuotationIndexList() {
        return this.quotationIndexList;
    }

    public void setQuotationIndexList(List<QuotationIndexModel> quotationIndexList) {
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

    public String FinalizationQuotationDetails() {
        String response = null;
        HttpServletRequest request = ServletActionContext.getRequest();
        int quotation_id = Integer.parseInt(request.getParameter("quotation_edit_id"));
        String finalized_amount = request.getParameter("finalized_amount");
        String token_amount = request.getParameter("token_amount");
        String lead_no = request.getParameter("lead_no");
        int i = new QuotationViewDAO().finalized_quoytation_Details(this.quotationIndex, quotation_id, finalized_amount, token_amount, lead_no);
        String quotation_name_from_contractor = request.getParameter("quotation_id");
        this.coverDetails = new SubmitQuotationDAO().fetchCoverDetails(this.contractmodel, quotation_id);
        this.contractDetails = new SubmitQuotationDAO().getContractDetails(this.contractmodel, quotation_id);
        this.quotationIndexList = new SubmitQuotationDAO().fetchQuotationIndexList(this.quotationIndex, "6000LPH");
        int len = this.quotationIndex.getSelectQuotationName().length;
        int j = 0;
        while (j < len) {
            try {
                if (this.quotationIndex.getMycheckbox()[j].equals("RO WATER TREATMENT PLANT")) {
                    try {
                        this.romaster = new SubmitQuotationDAO().fetchROMaster(this.rowater, this.quotationIndex.getSelectQuotationName()[j]);
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    this.rotechspecifications = new SubmitQuotationDAO().fetchTechnicalSpecifications(this.romaster, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("FULLY AUTO RINSSING, FILLING AND CAPING MACHINE")) {
                    this.fabrfclist = new SubmitQuotationDAO().fetchFABRFCDetails(this.fabrfc, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("Fully Auto Bottle Labelling Machine")) {
                    this.fablabelinglist = new SubmitQuotationDAO().fetchFABLabelingDetails(this.fablabelingmc, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("Hot Fill Fully Auto Blow Molding Machine")) {
                    this.hotfabmoldingmc = new SubmitQuotationDAO().fetchhotfabmoldingmc(this.hotfabmoldingmc1, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("High Pressure Compressor")) {
                    this.hpc = new SubmitQuotationDAO().fetchHPCDetails(this.hpcmodel, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("Low Pressure Compressor")) {
                    this.lpc = new SubmitQuotationDAO().fetchlpcDetails(this.lpcmodel, this.quotationIndex.getSelectQuotationName()[j]);
                    this.lpcList = new SubmitQuotationDAO().fetchLpcSpDetails(this.lpcmodel, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("SHRINK MACHINE")) {
                    this.shrinkmodel = new SubmitQuotationDAO().fetchShrinkMCDetails(this.shrinkmodal, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("Autocase Packer")) {
                    this.autocasepacker = new SubmitQuotationDAO().fetchAutocasePAcker(this.autocasepacker1, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("Laboratories : Chemical & Microbiology")) {
                    this.labchembio = new SubmitQuotationDAO().fetchlabchembioDetails(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
                    this.labchemglass = new SubmitQuotationDAO().fetchlabchembioDetails1(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
                    this.labchemchem = new SubmitQuotationDAO().fetchlabchembioDetails2(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
                    this.labchemchem3 = new SubmitQuotationDAO().fetchlabchembioDetails3(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
                    this.labchemchem4 = new SubmitQuotationDAO().fetchlabchembioDetails4(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
                }
                this.investmentAndExp = new SubmitQuotationDAO().fetchInvestmentAndExp(this.investandexp, quotation_id);
                if (this.quotationIndex.getMycheckbox()[j].equals("Commercial Terms And Conditions")) {
                    this.termsConditions11 = new SubmitQuotationDAO().fetchTermsConditionsDetails(this.termsConditions1, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("Product Wise Production Cost")) {
                    this.pwpc = new SubmitQuotationDAO().fetchPWPC(this.pwpc1, this.quotationIndex.getSelectQuotationName()[j]);
                }
                if (this.quotationIndex.getMycheckbox()[j].equals("Manufacturing Process Flow Chart")) {
                    this.flowcharts = new SubmitQuotationDAO().fetchFlowChartsDetails(this.flowchartmodal, this.quotationIndex.getSelectQuotationName()[j]);
                }
                System.out.println("cover Details :" + this.coverDetails.size());
                response = this.coverDetails.size() > 0 ? "success" : "fail";
            }
            catch (Exception e) {
                e.printStackTrace();
            }
            ++j;
        }
        return response;
    }

    public String editQuotationDetails() {
        String response = "";
        DBConnection connection = new DBConnection();
        Connection conn = connection.getConnection();
        HttpServletRequest request = ServletActionContext.getRequest();
        int quotation_id = Integer.parseInt(request.getParameter("quotation_edit_id"));
        int i = new QuotationViewDAO().edit_quoytation_Details(this.quotationIndex, quotation_id);
        String quotation_name_from_contractor = request.getParameter("quotation_id");
        this.coverDetails = new SubmitQuotationDAO().fetchCoverDetails(this.contractmodel, quotation_id);
        this.contractDetails = new SubmitQuotationDAO().getContractDetails(this.contractmodel, quotation_id);
        this.quotationIndexList = new SubmitQuotationDAO().fetchQuotationIndexList(this.quotationIndex, "6000LPH");
        int len = this.quotationIndex.getSelectQuotationName().length;
        String count = null;
        try {
            PreparedStatement pst = conn.prepareStatement("SELECT COUNT(quotation_id) FROM edit_quotation_index WHERE quotation_id=" + quotation_id);
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                count = rs.getString(1);
            }
        }
        catch (SQLException e) {
            e.printStackTrace();
        }
        int counter = Integer.parseInt(count);
        int j = 0;
        while (j < counter) {
            System.out.println("quottaion:" + this.quotationIndex.getMycheckbox()[j]);
            if (this.quotationIndex.getMycheckbox()[j].equals("RO WATER TREATMENT PLANT")) {
                this.romaster = new SubmitQuotationDAO().fetchROMaster(this.rowater, this.quotationIndex.getSelectQuotationName()[j]);
                this.rotechspecifications = new SubmitQuotationDAO().fetchTechnicalSpecifications(this.romaster, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("FULLY AUTO RINSSING, FILLING AND CAPING MACHINE")) {
                this.fabrfclist = new SubmitQuotationDAO().fetchFABRFCDetails(this.fabrfc, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("Fully Auto Bottle Labelling Machine")) {
                this.fablabelinglist = new SubmitQuotationDAO().fetchFABLabelingDetails(this.fablabelingmc, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("Hot Fill Fully Auto Blow Molding Machine")) {
                this.hotfabmoldingmc = new SubmitQuotationDAO().fetchhotfabmoldingmc(this.hotfabmoldingmc1, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("High Pressure Compressor")) {
                this.hpc = new SubmitQuotationDAO().fetchHPCDetails(this.hpcmodel, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("Low Pressure Compressor")) {
                this.lpc = new SubmitQuotationDAO().fetchlpcDetails(this.lpcmodel, this.quotationIndex.getSelectQuotationName()[j]);
                this.lpcList = new SubmitQuotationDAO().fetchLpcSpDetails(this.lpcmodel, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("SHRINK MACHINE")) {
                this.shrinkmodel = new SubmitQuotationDAO().fetchShrinkMCDetails(this.shrinkmodal, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("Autocase Packer")) {
                this.autocasepacker = new SubmitQuotationDAO().fetchAutocasePAcker(this.autocasepacker1, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("Laboratories : Chemical & Microbiology")) {
                this.labchembio = new SubmitQuotationDAO().fetchlabchembioDetails(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
                this.labchemglass = new SubmitQuotationDAO().fetchlabchembioDetails1(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
                this.labchemchem = new SubmitQuotationDAO().fetchlabchembioDetails2(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
                this.labchemchem3 = new SubmitQuotationDAO().fetchlabchembioDetails3(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
                this.labchemchem4 = new SubmitQuotationDAO().fetchlabchembioDetails4(this.labchemnio, this.quotationIndex.getSelectQuotationName()[j]);
            }
            this.investmentAndExp = new SubmitQuotationDAO().fetchInvestmentAndExp(this.investandexp, quotation_id);
            if (this.quotationIndex.getMycheckbox()[j].equals("Commercial Terms And Conditions")) {
                this.termsConditions11 = new SubmitQuotationDAO().fetchTermsConditionsDetails(this.termsConditions1, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("Product Wise Production Cost")) {
                this.pwpc = new SubmitQuotationDAO().fetchPWPC(this.pwpc1, this.quotationIndex.getSelectQuotationName()[j]);
            }
            if (this.quotationIndex.getMycheckbox()[j].equals("Manufacturing Process Flow Chart")) {
                this.flowcharts = new SubmitQuotationDAO().fetchFlowChartsDetails(this.flowchartmodal, this.quotationIndex.getSelectQuotationName()[j]);
            }
            ++j;
        }
        System.out.println("cover Details :" + this.coverDetails.size());
        response = this.coverDetails.size() > 0 ? "success" : "fail";
        return response;
    }

    public Object getModel() {
        return this.submitQuotationName;
    }
}

