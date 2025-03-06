package com.neuhis.his.domain.entity.his;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 处方明细表
    */
public class FinOpbFeedetail {
    /**
    * 处方号[3]
    */
    private String recipeNo;

    /**
    * 处方内项目流水号[4]
    */
    private Short sequenceNo;

    /**
    * 交易类型,1正交易，2反交易[5]
    */
    private String transType;

    /**
    * 医嘱项目流水号或者体检项目流水号
    */
    private String moOrder;

    /**
    * 发票序号，一次结算产生多张发票的combNo
    */
    private String invoiceSeq;

    /**
    * 门诊号[6]
    */
    private String clinicCode;

    /**
    * 病历卡号[7]
    */
    private String cardNo;

    /**
    * 挂号日期[8]
    */
    private Date regDate;

    /**
    * 开单科室[9]
    */
    private String regDpcd;

    /**
    * 开方医师[10]
    */
    private String doctCode;

    /**
    * 开方医师所在科室[11]
    */
    private String doctDept;

    /**
    * 项目代码[12]
    */
    private String itemCode;

    /**
    * 项目名称[13]
    */
    private String itemName;

    /**
    * 1药品/0非要[14]
    */
    private String drugFlag;

    /**
    * 规格[15]
    */
    private String specs;

    /**
    * 自制药标志[16]
    */
    private String selfMade;

    /**
    * 药品性质，麻药，普药[17]
    */
    private String drugQuality;

    /**
    * 剂型[18]
    */
    private String doseModelCode;

    /**
    * 最小费用代码[19]
    */
    private String feeCode;

    /**
    * 系统类别[20]
    */
    private String classCode;

    /**
    * 单价[21]
    */
    private BigDecimal unitPrice;

    /**
    * 数量[22]
    */
    private BigDecimal qty;

    /**
    * 草药的付数，其他药品为1[23]
    */
    private Short days;

    /**
    * 频次代码[24]
    */
    private String frequencyCode;

    /**
    * 用法代码[25]
    */
    private String usageCode;

    /**
    * 用法名称[26]
    */
    private String useName;

    /**
    * 院内注射次数[27]
    */
    private Short injectNumber;

    /**
    * 加急标记:1普通/2加急[28]
    */
    private String emcFlag;

    /**
    * 样本类型[29]
    */
    private String labType;

    /**
    * 检体[30]
    */
    private String checkBody;

    /**
    * 每次用量[31]
    */
    private BigDecimal doseOnce;

    /**
    * 每次用量单位[32]
    */
    private String doseUnit;

    /**
    * 基本剂量[33]
    */
    private BigDecimal baseDose;

    /**
    * 包装数量[34]
    */
    private Short packQty;

    /**
    * 计价单位[35]
    */
    private String priceUnit;

    /**
    * 可报效金额[36]
    */
    private BigDecimal pubCost;

    /**
    * 自付金额[37]
    */
    private BigDecimal payCost;

    /**
    * 现金金额[38]
    */
    private BigDecimal ownCost;

    /**
    * 执行科室代码[39]
    */
    private String execDpcd;

    /**
    * 执行科室名称[40]
    */
    private String execDpnm;

    /**
    * 医保中心项目代码[41]
    */
    private String centerCode;

    /**
    * 项目等级，1甲类，2乙类，3丙类[42]
    */
    private String itemGrade;

    /**
    * 主药标志[43]
    */
    private String mainDrug;

    /**
    * 组合号[44]
    */
    private String combNo;

    /**
    * 划价人[45]
    */
    private String operCode;

    /**
    * 划价时间[46]
    */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date operDate;

    /**
    * 0划价 1收费 3预收费团体体检 4 药品预审核
    */
    private String payFlag;

    /**
    * 0退费，1正常，2重打，3注销[48]
    */
    private String cancelFlag;

    /**
    * 收费员代码[49]
    */
    private String feeCpcd;

    /**
    * 收费日期[50]
    */
    private Date feeDate;

    /**
    * 票据号[51]
    */
    private String invoiceNo;

    /**
    * 发票科目代码[52]
    */
    private String invoCode;

    /**
    * 发票内流水号[53]
    */
    private String invoSequence;

    /**
    * 0未确认/1确认[54]
    */
    private String confirmFlag;

    /**
    * 确认人[55]
    */
    private String confirmCode;

    /**
    * 确认科室[56]
    */
    private String confirmDept;

    /**
    * 确认时间[57]
    */
    private Date confirmDate;

    /**
    * 优惠金额[58]
    */
    private BigDecimal ecoCost;

    /**
    * 新项目比例
    */
    private BigDecimal newItemrate;

    /**
    * 原项目比例
    */
    private BigDecimal oldItemrate;

    /**
    * 扩展标志 特殊项目标志 1 0 非
    */
    private String extFlag;

    /**
    * 0 正常/1个人体检/2 集体体检
    */
    private String extFlag1;

    /**
    * 日结标志：0：未日结/1：已日结
    */
    private String extFlag2;

    /**
    * 1 包装 单位 0, 最小单位
    */
    private String extFlag3;

    /**
    * 复合项目代码
    */
    private String packageCode;

    /**
    * 复合项目名称
    */
    private String packageName;

    /**
    * 可退数量
    */
    private BigDecimal nobackNum;

    /**
    * 确认数量
    */
    private BigDecimal confirmNum;

    /**
    * 已确认院注次数
    */
    private Short confirmInject;

    /**
    * 条码号
    */
    private String sampleId;

    /**
    * 收费序列
    */
    private String recipeSeq;

    /**
    * 超标金额
    */
    private BigDecimal overCost;

    /**
    * 药品超标金额
    */
    private BigDecimal excessCost;

    /**
    * 自费药金额
    */
    private BigDecimal drugOwncost;

    /**
    * 费用来源 0 操作员 1 医嘱 2 终端 3 体检 4急诊 5 药理基地
    */
    private String costSource;

    /**
    * 附材标志
    */
    private String subjobFlag;

    /**
    * 0没有扣账户 1 已经扣账户
    */
    private String accountFlag;

    /**
    * 院内审核状态0未通过审核1普通2特殊
    */
    private String auditStatus;

    /**
    * 院内审核人
    */
    private String auditUsercode;

    /**
    * 院内审核日期
    */
    private Date auditDate;

    /**
    * 账户患者消费账号
    */
    private String accountNo;

    private String relationNo;

    private String ipAddress;

    /**
    * 清单打印标志：Null:未打印;1:已打印
    */
    private String listprintFlag;

    /**
    * 清单打印日期
    */
    private Date listprintDate;

    /**
    * 医生所属亚专科编码
    */
    private String docSubspecialtyCode;

    /**
    * 医生所属亚专科名称
    */
    private String docSubspecialtyName;

    private String medType;

    public String getRecipeNo() {
        return recipeNo;
    }

    public void setRecipeNo(String recipeNo) {
        this.recipeNo = recipeNo;
    }

    public Short getSequenceNo() {
        return sequenceNo;
    }

    public void setSequenceNo(Short sequenceNo) {
        this.sequenceNo = sequenceNo;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getMoOrder() {
        return moOrder;
    }

    public void setMoOrder(String moOrder) {
        this.moOrder = moOrder;
    }

    public String getInvoiceSeq() {
        return invoiceSeq;
    }

    public void setInvoiceSeq(String invoiceSeq) {
        this.invoiceSeq = invoiceSeq;
    }

    public String getClinicCode() {
        return clinicCode;
    }

    public void setClinicCode(String clinicCode) {
        this.clinicCode = clinicCode;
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

    public String getRegDpcd() {
        return regDpcd;
    }

    public void setRegDpcd(String regDpcd) {
        this.regDpcd = regDpcd;
    }

    public String getDoctCode() {
        return doctCode;
    }

    public void setDoctCode(String doctCode) {
        this.doctCode = doctCode;
    }

    public String getDoctDept() {
        return doctDept;
    }

    public void setDoctDept(String doctDept) {
        this.doctDept = doctDept;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDrugFlag() {
        return drugFlag;
    }

    public void setDrugFlag(String drugFlag) {
        this.drugFlag = drugFlag;
    }

    public String getSpecs() {
        return specs;
    }

    public void setSpecs(String specs) {
        this.specs = specs;
    }

    public String getSelfMade() {
        return selfMade;
    }

    public void setSelfMade(String selfMade) {
        this.selfMade = selfMade;
    }

    public String getDrugQuality() {
        return drugQuality;
    }

    public void setDrugQuality(String drugQuality) {
        this.drugQuality = drugQuality;
    }

    public String getDoseModelCode() {
        return doseModelCode;
    }

    public void setDoseModelCode(String doseModelCode) {
        this.doseModelCode = doseModelCode;
    }

    public String getFeeCode() {
        return feeCode;
    }

    public void setFeeCode(String feeCode) {
        this.feeCode = feeCode;
    }

    public String getClassCode() {
        return classCode;
    }

    public void setClassCode(String classCode) {
        this.classCode = classCode;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getQty() {
        return qty;
    }

    public void setQty(BigDecimal qty) {
        this.qty = qty;
    }

    public Short getDays() {
        return days;
    }

    public void setDays(Short days) {
        this.days = days;
    }

    public String getFrequencyCode() {
        return frequencyCode;
    }

    public void setFrequencyCode(String frequencyCode) {
        this.frequencyCode = frequencyCode;
    }

    public String getUsageCode() {
        return usageCode;
    }

    public void setUsageCode(String usageCode) {
        this.usageCode = usageCode;
    }

    public String getUseName() {
        return useName;
    }

    public void setUseName(String useName) {
        this.useName = useName;
    }

    public Short getInjectNumber() {
        return injectNumber;
    }

    public void setInjectNumber(Short injectNumber) {
        this.injectNumber = injectNumber;
    }

    public String getEmcFlag() {
        return emcFlag;
    }

    public void setEmcFlag(String emcFlag) {
        this.emcFlag = emcFlag;
    }

    public String getLabType() {
        return labType;
    }

    public void setLabType(String labType) {
        this.labType = labType;
    }

    public String getCheckBody() {
        return checkBody;
    }

    public void setCheckBody(String checkBody) {
        this.checkBody = checkBody;
    }

    public BigDecimal getDoseOnce() {
        return doseOnce;
    }

    public void setDoseOnce(BigDecimal doseOnce) {
        this.doseOnce = doseOnce;
    }

    public String getDoseUnit() {
        return doseUnit;
    }

    public void setDoseUnit(String doseUnit) {
        this.doseUnit = doseUnit;
    }

    public BigDecimal getBaseDose() {
        return baseDose;
    }

    public void setBaseDose(BigDecimal baseDose) {
        this.baseDose = baseDose;
    }

    public Short getPackQty() {
        return packQty;
    }

    public void setPackQty(Short packQty) {
        this.packQty = packQty;
    }

    public String getPriceUnit() {
        return priceUnit;
    }

    public void setPriceUnit(String priceUnit) {
        this.priceUnit = priceUnit;
    }

    public BigDecimal getPubCost() {
        return pubCost;
    }

    public void setPubCost(BigDecimal pubCost) {
        this.pubCost = pubCost;
    }

    public BigDecimal getPayCost() {
        return payCost;
    }

    public void setPayCost(BigDecimal payCost) {
        this.payCost = payCost;
    }

    public BigDecimal getOwnCost() {
        return ownCost;
    }

    public void setOwnCost(BigDecimal ownCost) {
        this.ownCost = ownCost;
    }

    public String getExecDpcd() {
        return execDpcd;
    }

    public void setExecDpcd(String execDpcd) {
        this.execDpcd = execDpcd;
    }

    public String getExecDpnm() {
        return execDpnm;
    }

    public void setExecDpnm(String execDpnm) {
        this.execDpnm = execDpnm;
    }

    public String getCenterCode() {
        return centerCode;
    }

    public void setCenterCode(String centerCode) {
        this.centerCode = centerCode;
    }

    public String getItemGrade() {
        return itemGrade;
    }

    public void setItemGrade(String itemGrade) {
        this.itemGrade = itemGrade;
    }

    public String getMainDrug() {
        return mainDrug;
    }

    public void setMainDrug(String mainDrug) {
        this.mainDrug = mainDrug;
    }

    public String getCombNo() {
        return combNo;
    }

    public void setCombNo(String combNo) {
        this.combNo = combNo;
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

    public String getPayFlag() {
        return payFlag;
    }

    public void setPayFlag(String payFlag) {
        this.payFlag = payFlag;
    }

    public String getCancelFlag() {
        return cancelFlag;
    }

    public void setCancelFlag(String cancelFlag) {
        this.cancelFlag = cancelFlag;
    }

    public String getFeeCpcd() {
        return feeCpcd;
    }

    public void setFeeCpcd(String feeCpcd) {
        this.feeCpcd = feeCpcd;
    }

    public Date getFeeDate() {
        return feeDate;
    }

    public void setFeeDate(Date feeDate) {
        this.feeDate = feeDate;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getInvoCode() {
        return invoCode;
    }

    public void setInvoCode(String invoCode) {
        this.invoCode = invoCode;
    }

    public String getInvoSequence() {
        return invoSequence;
    }

    public void setInvoSequence(String invoSequence) {
        this.invoSequence = invoSequence;
    }

    public String getConfirmFlag() {
        return confirmFlag;
    }

    public void setConfirmFlag(String confirmFlag) {
        this.confirmFlag = confirmFlag;
    }

    public String getConfirmCode() {
        return confirmCode;
    }

    public void setConfirmCode(String confirmCode) {
        this.confirmCode = confirmCode;
    }

    public String getConfirmDept() {
        return confirmDept;
    }

    public void setConfirmDept(String confirmDept) {
        this.confirmDept = confirmDept;
    }

    public Date getConfirmDate() {
        return confirmDate;
    }

    public void setConfirmDate(Date confirmDate) {
        this.confirmDate = confirmDate;
    }

    public BigDecimal getEcoCost() {
        return ecoCost;
    }

    public void setEcoCost(BigDecimal ecoCost) {
        this.ecoCost = ecoCost;
    }

    public BigDecimal getNewItemrate() {
        return newItemrate;
    }

    public void setNewItemrate(BigDecimal newItemrate) {
        this.newItemrate = newItemrate;
    }

    public BigDecimal getOldItemrate() {
        return oldItemrate;
    }

    public void setOldItemrate(BigDecimal oldItemrate) {
        this.oldItemrate = oldItemrate;
    }

    public String getExtFlag() {
        return extFlag;
    }

    public void setExtFlag(String extFlag) {
        this.extFlag = extFlag;
    }

    public String getExtFlag1() {
        return extFlag1;
    }

    public void setExtFlag1(String extFlag1) {
        this.extFlag1 = extFlag1;
    }

    public String getExtFlag2() {
        return extFlag2;
    }

    public void setExtFlag2(String extFlag2) {
        this.extFlag2 = extFlag2;
    }

    public String getExtFlag3() {
        return extFlag3;
    }

    public void setExtFlag3(String extFlag3) {
        this.extFlag3 = extFlag3;
    }

    public String getPackageCode() {
        return packageCode;
    }

    public void setPackageCode(String packageCode) {
        this.packageCode = packageCode;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public BigDecimal getNobackNum() {
        return nobackNum;
    }

    public void setNobackNum(BigDecimal nobackNum) {
        this.nobackNum = nobackNum;
    }

    public BigDecimal getConfirmNum() {
        return confirmNum;
    }

    public void setConfirmNum(BigDecimal confirmNum) {
        this.confirmNum = confirmNum;
    }

    public Short getConfirmInject() {
        return confirmInject;
    }

    public void setConfirmInject(Short confirmInject) {
        this.confirmInject = confirmInject;
    }

    public String getSampleId() {
        return sampleId;
    }

    public void setSampleId(String sampleId) {
        this.sampleId = sampleId;
    }

    public String getRecipeSeq() {
        return recipeSeq;
    }

    public void setRecipeSeq(String recipeSeq) {
        this.recipeSeq = recipeSeq;
    }

    public BigDecimal getOverCost() {
        return overCost;
    }

    public void setOverCost(BigDecimal overCost) {
        this.overCost = overCost;
    }

    public BigDecimal getExcessCost() {
        return excessCost;
    }

    public void setExcessCost(BigDecimal excessCost) {
        this.excessCost = excessCost;
    }

    public BigDecimal getDrugOwncost() {
        return drugOwncost;
    }

    public void setDrugOwncost(BigDecimal drugOwncost) {
        this.drugOwncost = drugOwncost;
    }

    public String getCostSource() {
        return costSource;
    }

    public void setCostSource(String costSource) {
        this.costSource = costSource;
    }

    public String getSubjobFlag() {
        return subjobFlag;
    }

    public void setSubjobFlag(String subjobFlag) {
        this.subjobFlag = subjobFlag;
    }

    public String getAccountFlag() {
        return accountFlag;
    }

    public void setAccountFlag(String accountFlag) {
        this.accountFlag = accountFlag;
    }

    public String getAuditStatus() {
        return auditStatus;
    }

    public void setAuditStatus(String auditStatus) {
        this.auditStatus = auditStatus;
    }

    public String getAuditUsercode() {
        return auditUsercode;
    }

    public void setAuditUsercode(String auditUsercode) {
        this.auditUsercode = auditUsercode;
    }

    public Date getAuditDate() {
        return auditDate;
    }

    public void setAuditDate(Date auditDate) {
        this.auditDate = auditDate;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getRelationNo() {
        return relationNo;
    }

    public void setRelationNo(String relationNo) {
        this.relationNo = relationNo;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    public void setIpAddress(String ipAddress) {
        this.ipAddress = ipAddress;
    }

    public String getListprintFlag() {
        return listprintFlag;
    }

    public void setListprintFlag(String listprintFlag) {
        this.listprintFlag = listprintFlag;
    }

    public Date getListprintDate() {
        return listprintDate;
    }

    public void setListprintDate(Date listprintDate) {
        this.listprintDate = listprintDate;
    }

    public String getDocSubspecialtyCode() {
        return docSubspecialtyCode;
    }

    public void setDocSubspecialtyCode(String docSubspecialtyCode) {
        this.docSubspecialtyCode = docSubspecialtyCode;
    }

    public String getDocSubspecialtyName() {
        return docSubspecialtyName;
    }

    public void setDocSubspecialtyName(String docSubspecialtyName) {
        this.docSubspecialtyName = docSubspecialtyName;
    }

    public String getMedType() {
        return medType;
    }

    public void setMedType(String medType) {
        this.medType = medType;
    }
}