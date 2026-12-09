/*
 * Decompiled with CFR 0.152.
 */
package com.master.model;

import java.util.ArrayList;
import java.util.List;

public class Product_Sale_Bean {
    private String address;
    private String tot_a;
    private String amount;
    private String[] chequenov;
    private String[] chequedatev;
    private String[] banknamev;
    private String[] paymodv;
    private String[] ammttv;
    private String vid;
    private String vattin;
    private String[] unit;
    private String unit1;
    private String tax_type;
    private String id;
    private String oldserialno;
    private String newserialno;
    private String productamt;
    private String[] productamt2;
    private String vatper;
    private String taxamt;
    private String visit_type;
    private String service_type;
    private String service_done;
    private String foc;
    private String reason;
    private String assign_date;
    private String zone;
    private String part_replace;
    private String pms_code;
    private String pms_qty;
    private String complain_done;
    private String amc_expiry_date;
    private double AMOUNT_PAID;
    private String amtpert;
    private String fromcounter;
    private String tocounter;
    private String area;
    private String date;
    private String balance_amt;
    private String bankname;
    private String cash_amt;
    private String cashcredit;
    private String cashdebit;
    private String cheque_amt;
    private String cheque_date;
    private String cheque_no;
    private String cheque_status;
    private String chequecredit;
    private String chequedebit;
    private String credit;
    private String CreditNote;
    private String cust_code;
    private String cust_id;
    private String cust_name;
    private String cust_type;
    private String customer_paid_amt;
    private String date1;
    private String datediff;
    private String dc_date;
    private String dc_no;
    private String dealer_id;
    private String debit;
    private String DebitNote;
    private String delader;
    private String discount;
    private String Documentsno;
    private String emp_code;
    private String feedbakID;
    private String finalbalanccecredit;
    private String finalbalanccedebit;
    private String finalbalance;
    private String finalbalancecredit;
    private String finalbalancedebit;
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
    private String initialbalstore;
    private String initialbalaccounts;
    private String flagservicenotgiven;
    private String from_date;
    private String gatepassno;
    private int ic;
    private String iccrno;
    private String icr_no;
    private String initialbalance;
    private String Installation_cupan;
    private String invoice_no;
    private String invoice_status;
    private String invoiceno;
    private int iw;
    private int iw_period1;
    private int iw_service;
    private String landlineno;
    private String landlineno1;
    private String landlineno2;
    private String last_service;
    private String mobile_no1;
    private String mobno1;
    private String mobno2;
    private String modelno;
    private String msg;
    private String[] qty2;
    private String net_amount;
    private int no_of_service;
    private int oc;
    private int ow;
    private String ow_sms;
    private String ow_sms_date;
    private String paid_amt;
    private String payment_date;
    private String payment_status;
    private String paymod;
    private String pcode;
    private String price;
    private String prn_no;
    private String prod_id;
    private String product_code;
    private String[] product_expiry_date;
    private String[] product_name;
    private String[] product_amt;
    private String[] tax_amt;
    private String[] price1;
    private String product_status;
    private String qty;
    private String qty1;
    private String recptno;
    private String remark;
    private String remark1;
    private String response;
    private String sale_date;
    private List<String> selectthis = new ArrayList<String>();
    private int sno;
    private String spare_code;
    private String spare_rate;
    private String ST_Id;
    private String to_date;
    private String to_date1;
    private int total_amc;
    private String total_amt;
    private long total_dealersale;
    private long total_expenses;
    private int total_feedback;
    private int total_product;
    private long total_spare;
    private String transactiondate;
    private String transactiondetail;
    private String transactionremark;
    private String transcation_id;
    private String type;
    private String type1;
    private String[] unit_no;
    private String[] ppaymod;
    private String[] pamount;
    private String[] pbankname;
    private String[] chequedate;
    private String[] chequeno;
    private String[] voucherno;
    private String[] voucherno1;
    private String unitno;
    private String username;
    private String voucher_no;
    private String warranty_status;

    public String[] getChequenov() {
        return this.chequenov;
    }

    public void setChequenov(String[] chequenov) {
        this.chequenov = chequenov;
    }

    public String[] getChequedatev() {
        return this.chequedatev;
    }

    public void setChequedatev(String[] chequedatev) {
        this.chequedatev = chequedatev;
    }

    public String[] getBanknamev() {
        return this.banknamev;
    }

    public void setBanknamev(String[] banknamev) {
        this.banknamev = banknamev;
    }

    public String getProductamt() {
        return this.productamt;
    }

    public void setProductamt(String productamt) {
        this.productamt = productamt;
    }

    public String getVatper() {
        return this.vatper;
    }

    public void setVatper(String vatper) {
        this.vatper = vatper;
    }

    public String getTaxamt() {
        return this.taxamt;
    }

    public void setTaxamt(String taxamt) {
        this.taxamt = taxamt;
    }

    public String getOldserialno() {
        return this.oldserialno;
    }

    public void setOldserialno(String oldserialno) {
        this.oldserialno = oldserialno;
    }

    public String getNewserialno() {
        return this.newserialno;
    }

    public void setNewserialno(String newserialno) {
        this.newserialno = newserialno;
    }

    public String getPms_code() {
        return this.pms_code;
    }

    public void setPms_code(String pms_code) {
        this.pms_code = pms_code;
    }

    public String getPms_qty() {
        return this.pms_qty;
    }

    public void setPms_qty(String pms_qty) {
        this.pms_qty = pms_qty;
    }

    public String getComplain_done() {
        return this.complain_done;
    }

    public void setComplain_done(String complain_done) {
        this.complain_done = complain_done;
    }

    public String getVisit_type() {
        return this.visit_type;
    }

    public void setVisit_type(String visit_type) {
        this.visit_type = visit_type;
    }

    public String getService_type() {
        return this.service_type;
    }

    public void setService_type(String service_type) {
        this.service_type = service_type;
    }

    public String getService_done() {
        return this.service_done;
    }

    public void setService_done(String service_done) {
        this.service_done = service_done;
    }

    public String getFoc() {
        return this.foc;
    }

    public void setFoc(String foc) {
        this.foc = foc;
    }

    public String getReason() {
        return this.reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public String getAssign_date() {
        return this.assign_date;
    }

    public void setAssign_date(String assign_date) {
        this.assign_date = assign_date;
    }

    public String getZone() {
        return this.zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }

    public String getPart_replace() {
        return this.part_replace;
    }

    public void setPart_replace(String part_replace) {
        this.part_replace = part_replace;
    }

    public String getAmount() {
        return this.amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTot_a() {
        return this.tot_a;
    }

    public void setTot_a(String tot_a) {
        this.tot_a = tot_a;
    }

    public String[] getProduct_amt() {
        return this.product_amt;
    }

    public void setProduct_amt(String[] product_amt) {
        this.product_amt = product_amt;
    }

    public String[] getTax_amt() {
        return this.tax_amt;
    }

    public void setTax_amt(String[] tax_amt) {
        this.tax_amt = tax_amt;
    }

    public String[] getPpaymod() {
        return this.ppaymod;
    }

    public void setPpaymod(String[] ppaymod) {
        this.ppaymod = ppaymod;
    }

    public String[] getPamount() {
        return this.pamount;
    }

    public void setPamount(String[] pamount) {
        this.pamount = pamount;
    }

    public String[] getPbankname() {
        return this.pbankname;
    }

    public void setPbankname(String[] pbankname) {
        this.pbankname = pbankname;
    }

    public String[] getChequedate() {
        return this.chequedate;
    }

    public void setChequedate(String[] chequedate) {
        this.chequedate = chequedate;
    }

    public String[] getChequeno() {
        return this.chequeno;
    }

    public void setChequeno(String[] chequeno) {
        this.chequeno = chequeno;
    }

    public String getAddress() {
        return this.address;
    }

    public String getAmc_expiry_date() {
        return this.amc_expiry_date;
    }

    public double getAMOUNT_PAID() {
        return this.AMOUNT_PAID;
    }

    public String getAmtpert() {
        return this.amtpert;
    }

    public String getArea() {
        return this.area;
    }

    public String getBalance_amt() {
        return this.balance_amt;
    }

    public String getBankname() {
        return this.bankname;
    }

    public String getCash_amt() {
        return this.cash_amt;
    }

    public String getCashcredit() {
        return this.cashcredit;
    }

    public String getCashdebit() {
        return this.cashdebit;
    }

    public String getCheque_amt() {
        return this.cheque_amt;
    }

    public String getCheque_date() {
        return this.cheque_date;
    }

    public String getCheque_no() {
        return this.cheque_no;
    }

    public String getCheque_status() {
        return this.cheque_status;
    }

    public String getChequecredit() {
        return this.chequecredit;
    }

    public String getChequedebit() {
        return this.chequedebit;
    }

    public String getCredit() {
        return this.credit;
    }

    public String getCreditNote() {
        return this.CreditNote;
    }

    public String getCust_code() {
        return this.cust_code;
    }

    public String getCust_id() {
        return this.cust_id;
    }

    public String getCust_name() {
        return this.cust_name;
    }

    public String getCust_type() {
        return this.cust_type;
    }

    public String getCustomer_paid_amt() {
        return this.customer_paid_amt;
    }

    public String getDate1() {
        return this.date1;
    }

    public String getDatediff() {
        return this.datediff;
    }

    public String getDc_date() {
        return this.dc_date;
    }

    public String getDc_no() {
        return this.dc_no;
    }

    public String getDealer_id() {
        return this.dealer_id;
    }

    public String getDebit() {
        return this.debit;
    }

    public String getDebitNote() {
        return this.DebitNote;
    }

    public String getDelader() {
        return this.delader;
    }

    public String getDiscount() {
        return this.discount;
    }

    public String getDocumentsno() {
        return this.Documentsno;
    }

    public String getEmp_code() {
        return this.emp_code;
    }

    public String getFeedbakID() {
        return this.feedbakID;
    }

    public String getFinalbalanccecredit() {
        return this.finalbalanccecredit;
    }

    public String getFinalbalanccedebit() {
        return this.finalbalanccedebit;
    }

    public String getFinalbalance() {
        return this.finalbalance;
    }

    public String getFinalbalancecredit() {
        return this.finalbalancecredit;
    }

    public String getFinalbalancedebit() {
        return this.finalbalancedebit;
    }

    public String getFlagservicenotgiven() {
        return this.flagservicenotgiven;
    }

    public String getFrom_date() {
        return this.from_date;
    }

    public String getGatepassno() {
        return this.gatepassno;
    }

    public int getIc() {
        return this.ic;
    }

    public String getIccrno() {
        return this.iccrno;
    }

    public String getIcr_no() {
        return this.icr_no;
    }

    public String getInitialbalance() {
        return this.initialbalance;
    }

    public String getInstallation_cupan() {
        return this.Installation_cupan;
    }

    public String getInvoice_no() {
        return this.invoice_no;
    }

    public String getInvoice_status() {
        return this.invoice_status;
    }

    public String getInvoiceno() {
        return this.invoiceno;
    }

    public int getIw() {
        return this.iw;
    }

    public int getIw_period1() {
        return this.iw_period1;
    }

    public int getIw_service() {
        return this.iw_service;
    }

    public String getLandlineno() {
        return this.landlineno;
    }

    public String getLandlineno1() {
        return this.landlineno1;
    }

    public String getLandlineno2() {
        return this.landlineno2;
    }

    public String getLast_service() {
        return this.last_service;
    }

    public String getMobile_no1() {
        return this.mobile_no1;
    }

    public String getMobno1() {
        return this.mobno1;
    }

    public String getMobno2() {
        return this.mobno2;
    }

    public String getModelno() {
        return this.modelno;
    }

    public String getMsg() {
        return this.msg;
    }

    public String getNet_amount() {
        return this.net_amount;
    }

    public int getNo_of_service() {
        return this.no_of_service;
    }

    public int getOc() {
        return this.oc;
    }

    public int getOw() {
        return this.ow;
    }

    public String getOw_sms() {
        return this.ow_sms;
    }

    public String getOw_sms_date() {
        return this.ow_sms_date;
    }

    public String getPaid_amt() {
        return this.paid_amt;
    }

    public String getPayment_date() {
        return this.payment_date;
    }

    public String getPayment_status() {
        return this.payment_status;
    }

    public String getPaymod() {
        return this.paymod;
    }

    public String getPcode() {
        return this.pcode;
    }

    public String getPrice() {
        return this.price;
    }

    public String getPrn_no() {
        return this.prn_no;
    }

    public String getProd_id() {
        return this.prod_id;
    }

    public String getProduct_code() {
        return this.product_code;
    }

    public String[] getProduct_expiry_date() {
        return this.product_expiry_date;
    }

    public String[] getProduct_name() {
        return this.product_name;
    }

    public String getProduct_status() {
        return this.product_status;
    }

    public String getQty() {
        return this.qty;
    }

    public String getQty1() {
        return this.qty1;
    }

    public String getRecptno() {
        return this.recptno;
    }

    public String getRemark() {
        return this.remark;
    }

    public String getRemark1() {
        return this.remark1;
    }

    public String getResponse() {
        return this.response;
    }

    public String getSale_date() {
        return this.sale_date;
    }

    public List<String> getSelectthis() {
        return this.selectthis;
    }

    public int getSno() {
        return this.sno;
    }

    public String getSpare_code() {
        return this.spare_code;
    }

    public String getSpare_rate() {
        return this.spare_rate;
    }

    public String getST_Id() {
        return this.ST_Id;
    }

    public String getTo_date() {
        return this.to_date;
    }

    public String getTo_date1() {
        return this.to_date1;
    }

    public int getTotal_amc() {
        return this.total_amc;
    }

    public String getTotal_amt() {
        return this.total_amt;
    }

    public long getTotal_dealersale() {
        return this.total_dealersale;
    }

    public long getTotal_expenses() {
        return this.total_expenses;
    }

    public int getTotal_feedback() {
        return this.total_feedback;
    }

    public int getTotal_product() {
        return this.total_product;
    }

    public long getTotal_spare() {
        return this.total_spare;
    }

    public String getTransactiondate() {
        return this.transactiondate;
    }

    public String getTransactiondetail() {
        return this.transactiondetail;
    }

    public String getTransactionremark() {
        return this.transactionremark;
    }

    public String getTranscation_id() {
        return this.transcation_id;
    }

    public String getType() {
        return this.type;
    }

    public String getType1() {
        return this.type1;
    }

    public String[] getUnit_no() {
        return this.unit_no;
    }

    public String getUnitno() {
        return this.unitno;
    }

    public String getUsername() {
        return this.username;
    }

    public String getVoucher_no() {
        return this.voucher_no;
    }

    public String getWarranty_status() {
        return this.warranty_status;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAmc_expiry_date(String amc_expiry_date) {
        this.amc_expiry_date = amc_expiry_date;
    }

    public void setAMOUNT_PAID(double aMOUNT_PAID) {
        this.AMOUNT_PAID = aMOUNT_PAID;
    }

    public void setAmtpert(String amtpert) {
        this.amtpert = amtpert;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public void setBalance_amt(String balance_amt) {
        this.balance_amt = balance_amt;
    }

    public void setBankname(String bankname) {
        this.bankname = bankname;
    }

    public void setCash_amt(String cash_amt) {
        this.cash_amt = cash_amt;
    }

    public void setCashcredit(String cashcredit) {
        this.cashcredit = cashcredit;
    }

    public void setCashdebit(String cashdebit) {
        this.cashdebit = cashdebit;
    }

    public void setCheque_amt(String cheque_amt) {
        this.cheque_amt = cheque_amt;
    }

    public void setCheque_date(String cheque_date) {
        this.cheque_date = cheque_date;
    }

    public void setCheque_no(String cheque_no) {
        this.cheque_no = cheque_no;
    }

    public void setCheque_status(String cheque_status) {
        this.cheque_status = cheque_status;
    }

    public void setChequecredit(String chequecredit) {
        this.chequecredit = chequecredit;
    }

    public void setChequedebit(String chequedebit) {
        this.chequedebit = chequedebit;
    }

    public void setCredit(String credit) {
        this.credit = credit;
    }

    public void setCreditNote(String creditNote) {
        this.CreditNote = creditNote;
    }

    public void setCust_code(String cust_code) {
        this.cust_code = cust_code;
    }

    public void setCust_id(String cust_id) {
        this.cust_id = cust_id;
    }

    public void setCust_name(String cust_name) {
        this.cust_name = cust_name;
    }

    public void setCust_type(String cust_type) {
        this.cust_type = cust_type;
    }

    public void setCustomer_paid_amt(String customer_paid_amt) {
        this.customer_paid_amt = customer_paid_amt;
    }

    public void setDate1(String date1) {
        this.date1 = date1;
    }

    public void setDatediff(String datediff) {
        this.datediff = datediff;
    }

    public void setDc_date(String dc_date) {
        this.dc_date = dc_date;
    }

    public void setDc_no(String dc_no) {
        this.dc_no = dc_no;
    }

    public void setDealer_id(String dealer_id) {
        this.dealer_id = dealer_id;
    }

    public void setDebit(String debit) {
        this.debit = debit;
    }

    public void setDebitNote(String debitNote) {
        this.DebitNote = debitNote;
    }

    public void setDelader(String delader) {
        this.delader = delader;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    public void setDocumentsno(String documentsno) {
        this.Documentsno = documentsno;
    }

    public void setEmp_code(String emp_code) {
        this.emp_code = emp_code;
    }

    public void setFeedbakID(String feedbakID) {
        this.feedbakID = feedbakID;
    }

    public void setFinalbalanccecredit(String finalbalanccecredit) {
        this.finalbalanccecredit = finalbalanccecredit;
    }

    public void setFinalbalanccedebit(String finalbalanccedebit) {
        this.finalbalanccedebit = finalbalanccedebit;
    }

    public void setFinalbalance(String finalbalance) {
        this.finalbalance = finalbalance;
    }

    public void setFinalbalancecredit(String finalbalancecredit) {
        this.finalbalancecredit = finalbalancecredit;
    }

    public void setFinalbalancedebit(String finalbalancedebit) {
        this.finalbalancedebit = finalbalancedebit;
    }

    public void setFlagservicenotgiven(String flagservicenotgiven) {
        this.flagservicenotgiven = flagservicenotgiven;
    }

    public void setFrom_date(String from_date) {
        this.from_date = from_date;
    }

    public void setGatepassno(String gatepassno) {
        this.gatepassno = gatepassno;
    }

    public void setIc(int ic) {
        this.ic = ic;
    }

    public void setIccrno(String iccrno) {
        this.iccrno = iccrno;
    }

    public void setIcr_no(String icr_no) {
        this.icr_no = icr_no;
    }

    public void setInitialbalance(String initialbalance) {
        this.initialbalance = initialbalance;
    }

    public void setInstallation_cupan(String Installation_cupan) {
        this.Installation_cupan = Installation_cupan;
    }

    public void setInvoice_no(String invoice_no) {
        this.invoice_no = invoice_no;
    }

    public void setInvoice_status(String invoice_status) {
        this.invoice_status = invoice_status;
    }

    public void setInvoiceno(String invoiceno) {
        this.invoiceno = invoiceno;
    }

    public void setIw(int iw) {
        this.iw = iw;
        System.out.println("IW" + iw);
    }

    public void setIw_period1(int iw_period1) {
        this.iw_period1 = iw_period1;
    }

    public void setIw_service(int iw_service) {
        this.iw_service = iw_service;
    }

    public void setLandlineno(String landlineno) {
        this.landlineno = landlineno;
    }

    public void setLandlineno1(String landlineno1) {
        this.landlineno1 = landlineno1;
    }

    public void setLandlineno2(String landlineno2) {
        this.landlineno2 = landlineno2;
    }

    public void setLast_service(String last_service) {
        this.last_service = last_service;
    }

    public void setMobile_no1(String mobile_no1) {
        this.mobile_no1 = mobile_no1;
    }

    public void setMobno1(String mobno1) {
        this.mobno1 = mobno1;
    }

    public void setMobno2(String mobno2) {
        this.mobno2 = mobno2;
    }

    public void setModelno(String modelno) {
        this.modelno = modelno;
    }

    public void setMsg(String msg) {
        this.msg = msg;
    }

    public void setNet_amount(String net_amount) {
        this.net_amount = net_amount;
    }

    public void setNo_of_service(int no_of_service) {
        this.no_of_service = no_of_service;
    }

    public void setOc(int oc) {
        this.oc = oc;
    }

    public void setOw(int ow) {
        this.ow = ow;
    }

    public void setOw_sms(String ow_sms) {
        this.ow_sms = ow_sms;
    }

    public void setOw_sms_date(String ow_sms_date) {
        this.ow_sms_date = ow_sms_date;
    }

    public void setPaid_amt(String paid_amt) {
        this.paid_amt = paid_amt;
    }

    public void setPayment_date(String payment_date) {
        this.payment_date = payment_date;
    }

    public void setPayment_status(String payment_status) {
        this.payment_status = payment_status;
    }

    public void setPaymod(String paymod) {
        this.paymod = paymod;
    }

    public void setPcode(String pcode) {
        this.pcode = pcode;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setPrn_no(String prn_no) {
        this.prn_no = prn_no;
    }

    public void setProd_id(String prod_id) {
        this.prod_id = prod_id;
    }

    public void setProduct_code(String product_code) {
        this.product_code = product_code;
    }

    public void setProduct_expiry_date(String[] product_expiry_date) {
        this.product_expiry_date = product_expiry_date;
    }

    public void setProduct_name(String[] product_name) {
        this.product_name = product_name;
    }

    public void setProduct_status(String product_status) {
        this.product_status = product_status;
    }

    public void setQty(String qty) {
        this.qty = qty;
    }

    public void setQty1(String qty1) {
        this.qty1 = qty1;
    }

    public void setRecptno(String recptno) {
        this.recptno = recptno;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public void setRemark1(String remark1) {
        this.remark1 = remark1;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public void setSale_date(String sale_date) {
        this.sale_date = sale_date;
    }

    public void setSelectthis(List<String> selectthis) {
        this.selectthis = selectthis;
    }

    public void setSno(int sno) {
        this.sno = sno;
    }

    public void setSpare_code(String spare_code) {
        this.spare_code = spare_code;
    }

    public void setSpare_rate(String spare_rate) {
        this.spare_rate = spare_rate;
    }

    public void setST_Id(String sT_Id) {
        this.ST_Id = sT_Id;
    }

    public void setTo_date(String to_date) {
        this.to_date = to_date;
    }

    public void setTo_date1(String to_date1) {
        this.to_date1 = to_date1;
    }

    public void setTotal_amc(int total_amc) {
        this.total_amc = total_amc;
    }

    public void setTotal_amt(String total_amt) {
        this.total_amt = total_amt;
    }

    public void setTotal_dealersale(long total_dealersale) {
        this.total_dealersale = total_dealersale;
    }

    public void setTotal_expenses(long total_expenses) {
        this.total_expenses = total_expenses;
    }

    public void setTotal_feedback(int total_feedback) {
        this.total_feedback = total_feedback;
    }

    public void setTotal_product(int total_product) {
        this.total_product = total_product;
    }

    public void setTotal_spare(long total_spare) {
        this.total_spare = total_spare;
    }

    public void setTransactiondate(String transactiondate) {
        this.transactiondate = transactiondate;
    }

    public void setTransactiondetail(String transactiondetail) {
        this.transactiondetail = transactiondetail;
    }

    public void setTransactionremark(String transactionremark) {
        this.transactionremark = transactionremark;
    }

    public void setTranscation_id(String transcation_id) {
        this.transcation_id = transcation_id;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setType1(String type1) {
        this.type1 = type1;
    }

    public void setUnit_no(String[] unit_no) {
        this.unit_no = unit_no;
    }

    public void setUnitno(String unitno) {
        this.unitno = unitno;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setVoucher_no(String voucher_no) {
        this.voucher_no = voucher_no;
    }

    public void setWarranty_status(String warranty_status) {
        this.warranty_status = warranty_status;
    }

    public void setFromcounter(String fromcounter) {
        this.fromcounter = fromcounter;
    }

    public String getFromcounter() {
        return this.fromcounter;
    }

    public void setTocounter(String tocounter) {
        this.tocounter = tocounter;
    }

    public String getTocounter() {
        return this.tocounter;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDate() {
        return this.date;
    }

    public void setStorecredit(String storecredit) {
        this.storecredit = storecredit;
    }

    public String getStorecredit() {
        return this.storecredit;
    }

    public void setStoredebit(String storedebit) {
        this.storedebit = storedebit;
    }

    public String getStoredebit() {
        return this.storedebit;
    }

    public void setAccountscredit(String accountscredit) {
        this.accountscredit = accountscredit;
    }

    public String getAccountscredit() {
        return this.accountscredit;
    }

    public void setAccountsdebit(String accountsdebit) {
        this.accountsdebit = accountsdebit;
    }

    public String getAccountsdebit() {
        return this.accountsdebit;
    }

    public void setAccountsbalance(String accountsbalance) {
        this.accountsbalance = accountsbalance;
    }

    public String getAccountsbalance() {
        return this.accountsbalance;
    }

    public void setStorebalance(String storebalance) {
        this.storebalance = storebalance;
    }

    public String getStorebalance() {
        return this.storebalance;
    }

    public void setStoretransfer(String storetransfer) {
        this.storetransfer = storetransfer;
    }

    public String getStoretransfer() {
        return this.storetransfer;
    }

    public void setAccountstransfer(String accountstransfer) {
        this.accountstransfer = accountstransfer;
    }

    public String getAccountstransfer() {
        return this.accountstransfer;
    }

    public void setCashgiventosir(String cashgiventosir) {
        this.cashgiventosir = cashgiventosir;
    }

    public String getCashgiventosir() {
        return this.cashgiventosir;
    }

    public void setCashgiventosir2(String cashgiventosir2) {
        this.cashgiventosir2 = cashgiventosir2;
    }

    public String getCashgiventosir2() {
        return this.cashgiventosir2;
    }

    public void setInitialbalstore(String initialbalstore) {
        this.initialbalstore = initialbalstore;
    }

    public String getInitialbalstore() {
        return this.initialbalstore;
    }

    public void setInitialbalaccounts(String initialbalaccounts) {
        this.initialbalaccounts = initialbalaccounts;
    }

    public String getInitialbalaccounts() {
        return this.initialbalaccounts;
    }

    public String[] getPrice1() {
        return this.price1;
    }

    public void setPrice1(String[] price1) {
        this.price1 = price1;
    }

    public String getVattin() {
        return this.vattin;
    }

    public void setVattin(String vattin) {
        this.vattin = vattin;
    }

    public String[] getQty2() {
        return this.qty2;
    }

    public void setQty2(String[] qty2) {
        this.qty2 = qty2;
    }

    public String[] getProductamt2() {
        return this.productamt2;
    }

    public void setProductamt2(String[] productamt2) {
        this.productamt2 = productamt2;
    }

    public String getTax_type() {
        return this.tax_type;
    }

    public void setTax_type(String tax_type) {
        this.tax_type = tax_type;
    }

    public String[] getUnit() {
        return this.unit;
    }

    public void setUnit(String[] unit) {
        this.unit = unit;
    }

    public String getUnit1() {
        return this.unit1;
    }

    public void setUnit1(String unit1) {
        this.unit1 = unit1;
    }

    public String getVid() {
        return this.vid;
    }

    public void setVid(String vid) {
        this.vid = vid;
    }

    public String[] getVoucherno() {
        return this.voucherno;
    }

    public void setVoucherno(String[] voucherno) {
        this.voucherno = voucherno;
    }

    public String[] getVoucherno1() {
        return this.voucherno1;
    }

    public void setVoucherno1(String[] voucherno1) {
        this.voucherno1 = voucherno1;
    }

    public String[] getPaymodv() {
        return this.paymodv;
    }

    public void setPaymodv(String[] paymodv) {
        this.paymodv = paymodv;
    }

    public String[] getAmmttv() {
        return this.ammttv;
    }

    public void setAmmttv(String[] ammttv) {
        this.ammttv = ammttv;
    }
}

