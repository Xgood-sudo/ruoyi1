package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 发票信息表(结算信息表)
 */
public class FinOpbInvoiceinfo {
    /**
    * 发票号
    */
    private String invoiceNo;

    /**
    * 交易类型,1正，2反
    */
    private String transType;

    /**
    * 发票序号，一次结算产生多张发票的combNo
    */
    private String invoiceSeq;

    /**
    * 病历卡号
    */
    private String cardNo;

    /**
    * 挂号日期
    */
    private Date regDate;

    /**
    * 患者姓名
    */
    private String name;

    /**
    * 结算类别代码
    */
    private String paykindCode;

    /**
    * 合同单位代码
    */
    private String pactCode;

    /**
    * 合同单位名称
    */
    private String pactName;

    /**
    * 个人编号
    */
    private String mcardNo;

    /**
    * 医疗类别
    */
    private String medicalType;

    /**
    * 总额
    */
    private BigDecimal totCost;

    /**
    * 可报效金额
    */
    private BigDecimal pubCost;

    /**
    * 不可报效金额
    */
    private BigDecimal ownCost;

    /**
    * 自付金额
    */
    private BigDecimal payCost;

    /**
    * 预留1
    */
    private BigDecimal back1;

    /**
    * 预留2(门诊账户集中打印发票标志）
    */
    private BigDecimal back2;

    /**
    * 预留3
    */
    private String back3;

    /**
    * 实付金额
    */
    private BigDecimal realCost;

    /**
    * 结算人
    */
    private String operCode;

    /**
    * 结算时间
    */
    private Date operDate;

    /**
    * 0不是体检/1个人体检/2团体体检
    */
    private String examineFlag;

    /**
    * "0" 退费 "1" 有效 "2" 重打 "3" 注销
    */
    private String cancelFlag;

    /**
    * 作废票据号
    */
    private String cancelInvoice;

    /**
    * 作废操作员
    */
    private String cancelCode;

    /**
    * 作废时间
    */
    private Date cancelDate;

    /**
    * 0未核查/1已核查
    */
    private String checkFlag;

    /**
    * 核查人
    */
    private String checkOpcd;

    /**
    * 核查时间
    */
    private Date checkDate;

    /**
    * 0未日结/1已日结
    */
    private String balanceFlag;

    /**
    * 日结标识号
    */
    private String balanceNo;

    /**
    * 日结人
    */
    private String balanceOpcd;

    /**
    * 日结时间
    */
    private Date balanceDate;

    /**
    * 扩展标志 1 自费 2 记帐 3 特殊
    */
    private String extFlag;

    /**
    * 挂号流水号
    */
    private String clinicCode;

    /**
    * 实际发票打印号码
    */
    private String printInvoiceno;

    /**
    * 本张发票发药窗口信息
    */
    private String drugWindow;

    /**
    * 是否账户集中打印发票（门诊账户支付标志)
    */
    private String accountFlag;

    /**
    * 一次收费序号
    */
    private String invoiceComb;

    /**
    * 打印人
    */
    private String printOpcd;

    /**
    * 打印时间
    */
    private Date printDate;

    /**
    * 线上支付操作员
    */
    private String zfCode;

    /**
    * 是否是电子发票
    */
    private String isElectronic;

    /**
    * 电子发票是否开具
    */
    private String electStatus;

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getInvoiceSeq() {
        return invoiceSeq;
    }

    public void setInvoiceSeq(String invoiceSeq) {
        this.invoiceSeq = invoiceSeq;
    }

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public Date getRegDate() {
        return regDate;
    }

    public void setRegDate(Date regDate) {
        this.regDate = regDate;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPaykindCode() {
        return paykindCode;
    }

    public void setPaykindCode(String paykindCode) {
        this.paykindCode = paykindCode;
    }

    public String getPactCode() {
        return pactCode;
    }

    public void setPactCode(String pactCode) {
        this.pactCode = pactCode;
    }

    public String getPactName() {
        return pactName;
    }

    public void setPactName(String pactName) {
        this.pactName = pactName;
    }

    public String getMcardNo() {
        return mcardNo;
    }

    public void setMcardNo(String mcardNo) {
        this.mcardNo = mcardNo;
    }

    public String getMedicalType() {
        return medicalType;
    }

    public void setMedicalType(String medicalType) {
        this.medicalType = medicalType;
    }

    public BigDecimal getTotCost() {
        return totCost;
    }

    public void setTotCost(BigDecimal totCost) {
        this.totCost = totCost;
    }

    public BigDecimal getPubCost() {
        return pubCost;
    }

    public void setPubCost(BigDecimal pubCost) {
        this.pubCost = pubCost;
    }

    public BigDecimal getOwnCost() {
        return ownCost;
    }

    public void setOwnCost(BigDecimal ownCost) {
        this.ownCost = ownCost;
    }

    public BigDecimal getPayCost() {
        return payCost;
    }

    public void setPayCost(BigDecimal payCost) {
        this.payCost = payCost;
    }

    public BigDecimal getBack1() {
        return back1;
    }

    public void setBack1(BigDecimal back1) {
        this.back1 = back1;
    }

    public BigDecimal getBack2() {
        return back2;
    }

    public void setBack2(BigDecimal back2) {
        this.back2 = back2;
    }

    public String getBack3() {
        return back3;
    }

    public void setBack3(String back3) {
        this.back3 = back3;
    }

    public BigDecimal getRealCost() {
        return realCost;
    }

    public void setRealCost(BigDecimal realCost) {
        this.realCost = realCost;
    }

    public String getOperCode() {
        return operCode;
    }

    public void setOperCode(String operCode) {
        this.operCode = operCode;
    }

    public Date getOperDate() {
        return operDate;
    }

    public void setOperDate(Date operDate) {
        this.operDate = operDate;
    }

    public String getExamineFlag() {
        return examineFlag;
    }

    public void setExamineFlag(String examineFlag) {
        this.examineFlag = examineFlag;
    }

    public String getCancelFlag() {
        return cancelFlag;
    }

    public void setCancelFlag(String cancelFlag) {
        this.cancelFlag = cancelFlag;
    }

    public String getCancelInvoice() {
        return cancelInvoice;
    }

    public void setCancelInvoice(String cancelInvoice) {
        this.cancelInvoice = cancelInvoice;
    }

    public String getCancelCode() {
        return cancelCode;
    }

    public void setCancelCode(String cancelCode) {
        this.cancelCode = cancelCode;
    }

    public Date getCancelDate() {
        return cancelDate;
    }

    public void setCancelDate(Date cancelDate) {
        this.cancelDate = cancelDate;
    }

    public String getCheckFlag() {
        return checkFlag;
    }

    public void setCheckFlag(String checkFlag) {
        this.checkFlag = checkFlag;
    }

    public String getCheckOpcd() {
        return checkOpcd;
    }

    public void setCheckOpcd(String checkOpcd) {
        this.checkOpcd = checkOpcd;
    }

    public Date getCheckDate() {
        return checkDate;
    }

    public void setCheckDate(Date checkDate) {
        this.checkDate = checkDate;
    }

    public String getBalanceFlag() {
        return balanceFlag;
    }

    public void setBalanceFlag(String balanceFlag) {
        this.balanceFlag = balanceFlag;
    }

    public String getBalanceNo() {
        return balanceNo;
    }

    public void setBalanceNo(String balanceNo) {
        this.balanceNo = balanceNo;
    }

    public String getBalanceOpcd() {
        return balanceOpcd;
    }

    public void setBalanceOpcd(String balanceOpcd) {
        this.balanceOpcd = balanceOpcd;
    }

    public Date getBalanceDate() {
        return balanceDate;
    }

    public void setBalanceDate(Date balanceDate) {
        this.balanceDate = balanceDate;
    }

    public String getExtFlag() {
        return extFlag;
    }

    public void setExtFlag(String extFlag) {
        this.extFlag = extFlag;
    }

    public String getClinicCode() {
        return clinicCode;
    }

    public void setClinicCode(String clinicCode) {
        this.clinicCode = clinicCode;
    }

    public String getPrintInvoiceno() {
        return printInvoiceno;
    }

    public void setPrintInvoiceno(String printInvoiceno) {
        this.printInvoiceno = printInvoiceno;
    }

    public String getDrugWindow() {
        return drugWindow;
    }

    public void setDrugWindow(String drugWindow) {
        this.drugWindow = drugWindow;
    }

    public String getAccountFlag() {
        return accountFlag;
    }

    public void setAccountFlag(String accountFlag) {
        this.accountFlag = accountFlag;
    }

    public String getInvoiceComb() {
        return invoiceComb;
    }

    public void setInvoiceComb(String invoiceComb) {
        this.invoiceComb = invoiceComb;
    }

    public String getPrintOpcd() {
        return printOpcd;
    }

    public void setPrintOpcd(String printOpcd) {
        this.printOpcd = printOpcd;
    }

    public Date getPrintDate() {
        return printDate;
    }

    public void setPrintDate(Date printDate) {
        this.printDate = printDate;
    }

    public String getZfCode() {
        return zfCode;
    }

    public void setZfCode(String zfCode) {
        this.zfCode = zfCode;
    }

    public String getIsElectronic() {
        return isElectronic;
    }

    public void setIsElectronic(String isElectronic) {
        this.isElectronic = isElectronic;
    }

    public String getElectStatus() {
        return electStatus;
    }

    public void setElectStatus(String electStatus) {
        this.electStatus = electStatus;
    }
}