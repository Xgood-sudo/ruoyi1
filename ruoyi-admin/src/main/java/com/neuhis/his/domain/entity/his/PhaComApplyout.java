package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 出库申请表
 */
public class PhaComApplyout {
    /**
     * 申请流水号
     */
    private Long applyNumber;

    /**
     * 申请部门编码（科室或者病区）
     */
    private String deptCode;

    /**
     * 发药部门编码
     */
    private String drugDeptCode;

    /**
     * 出库申请分类
     */
    private String class3MeaningCode;

    /**
     * 批次号
     */
    private String groupCode;

    /**
     * 药品编码
     */
    private String drugCode;

    /**
     * 药品商品名
     */
    private String tradeName;

    /**
     * 批号
     */
    private String batchNo;

    /**
     * 药品类别
     */
    private String drugType;

    /**
     * 药品性质
     */
    private String drugQuality;

    /**
     * 规格
     */
    private String specs;

    /**
     * 包装单位
     */
    private String packUnit;

    /**
     * 包装数
     */
    private Short packQty;

    /**
     * 最小单位
     */
    private String minUnit;

    /**
     * 显示的单位标记(0最小单位,1包装单位)
     */
    private String showFlag;

    /**
     * 显示的单位
     */
    private String showUnit;

    /**
     * 零售价
     */
    private BigDecimal retailPrice;

    /**
     * 批发价
     */
    private BigDecimal wholesalePrice;

    /**
     * 购入价
     */
    private BigDecimal purchasePrice;

    /**
     * 申请单号
     */
    private String applyBillcode;

    /**
     * 申请人编码
     */
    private String applyOpercode;

    /**
     * 申请日期
     */
    private Date applyDate;

    /**
     * 申请状态 0申请，1（配药）打印，2核准（出库），3作废，4暂不摆药
     */
    private String applyState;

    /**
     * 申请出库量(每付的总数量)
     */
    private BigDecimal applyNum;

    /**
     * 付数（草药）
     */
    private Integer days;

    /**
     * 是否预扣库存1是0否
     */
    private String preoutFlag;

    /**
     * 收费状态：0未收费，1已收费
     */
    private String chargeFlag;

    /**
     * 患者编号
     */
    private String patientId;

    /**
     * 患者科室
     */
    private String patientDept;

    /**
     * 摆药单号
     */
    private String drugedBill;

    /**
     * 摆药科室
     */
    private String drugedDept;

    /**
     * 摆药人
     */
    private String drugedEmpl;

    /**
     * 摆药日期
     */
    private Date drugedDate;

    /**
     * 摆药数量
     */
    private BigDecimal drugedNum;

    /**
     * 每次剂量
     */
    private BigDecimal doseOnce;

    /**
     * 剂量单位
     */
    private String doseUnit;

    /**
     * 用法代码
     */
    private String usageCode;

    /**
     * 用法名称
     */
    private String useName;

    /**
     * 频次代码
     */
    private String dfqFreq;

    /**
     * 频次名称
     */
    private String dfqCexp;

    /**
     * 剂型代码
     */
    private String doseModelCode;

    /**
     * 医嘱类别
     */
    private String orderType;

    /**
     * 医嘱流水号
     */
    private String moOrder;

    /**
     * 组合序号
     */
    private String combNo;

    /**
     * 执行单流水号
     */
    private String execSqn;

    /**
     * 处方号
     */
    private String recipeNo;

    /**
     * 处方内项目流水号
     */
    private Short sequenceNo;

    /**
     * 医嘱发送类型2临时，1集中，0全部
     */
    private String sendType;

    /**
     * 摆药单分类代码
     */
    private String billclassCode;

    /**
     * 打印状态（0未打印，1已打印）
     */
    private String printState;

    /**
     * 门诊调剂标记1是0否
     */
    private String relieveFlag;

    /**
     * 调剂单流水号
     */
    private String relieveCode;

    /**
     * 操作员（打印人）
     */
    private String printEmpl;

    /**
     * 操作日期（打印时间）
     */
    private Date printDate;

    /**
     * 出库单流水号（退库申请时，保存申请退库记录的出库单流水号号）
     */
    private Long outBillCode;

    /**
     * 有效标记（1有效，0无效，2不摆药）
     */
    private String validState;

    /**
     * 备注
     */
    private String mark;

    /**
     * 取消操作员
     */
    private String cancelEmpl;

    /**
     * 取消日期
     */
    private Date cancelDate;

    /**
     * 货位号
     */
    private String placeCode;

    /**
     * 开方科室
     */
    private String recipeDept;

    /**
     * 开方医生
     */
    private String recipeOper;

    /**
     * 是否婴儿 1 是 0 否
     */
    private String babyFlag;

    /**
     * 扩展字段
     */
    private String extFlag;

    /**
     * 退费原因
     */
    private String extFlag1;

    /**
     * 批次流水号,根据医嘱执行时间及组合号赋值
     */
    private String compoundGroup;

    /**
     * 是否需配液 ‘1’ 是 0 否
     */
    private String compoundFlag;

    /**
     * 是否配液已执行 1 是 0 否
     */
    private String compoundExec;

    /**
     * 配液执行人
     */
    private String compoundOper;

    /**
     * 配液时间
     */
    private Date compoundDate;

    /**
     * 退费审核-护士长
     */
    private String auditOper1;

    /**
     * 退费审核-护士长
     */
    private Date auditDate1;

    /**
     * 退费审核-科主任
     */
    private String auditOper2;

    /**
     * 退费审核-科主任
     */
    private Date auditDate2;

    /**
     * 退费审核-核算办
     */
    private String auditOper3;

    /**
     * 退费审核-核算办
     */
    private Date auditDate3;

    /**
     * 合理用药标志
     */
    private String exeFlag2;

    /**
     * 打印次数
     */
    private Short printNum;

    /**
     * 是否摆药
     */
    private String preFlag;

    public Long getApplyNumber() {
        return applyNumber;
    }

    public void setApplyNumber(Long applyNumber) {
        this.applyNumber = applyNumber;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDrugDeptCode() {
        return drugDeptCode;
    }

    public void setDrugDeptCode(String drugDeptCode) {
        this.drugDeptCode = drugDeptCode;
    }

    public String getClass3MeaningCode() {
        return class3MeaningCode;
    }

    public void setClass3MeaningCode(String class3MeaningCode) {
        this.class3MeaningCode = class3MeaningCode;
    }

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    public String getDrugCode() {
        return drugCode;
    }

    public void setDrugCode(String drugCode) {
        this.drugCode = drugCode;
    }

    public String getTradeName() {
        return tradeName;
    }

    public void setTradeName(String tradeName) {
        this.tradeName = tradeName;
    }

    public String getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(String batchNo) {
        this.batchNo = batchNo;
    }

    public String getDrugType() {
        return drugType;
    }

    public void setDrugType(String drugType) {
        this.drugType = drugType;
    }

    public String getDrugQuality() {
        return drugQuality;
    }

    public void setDrugQuality(String drugQuality) {
        this.drugQuality = drugQuality;
    }

    public String getSpecs() {
        return specs;
    }

    public void setSpecs(String specs) {
        this.specs = specs;
    }

    public String getPackUnit() {
        return packUnit;
    }

    public void setPackUnit(String packUnit) {
        this.packUnit = packUnit;
    }

    public Short getPackQty() {
        return packQty;
    }

    public void setPackQty(Short packQty) {
        this.packQty = packQty;
    }

    public String getMinUnit() {
        return minUnit;
    }

    public void setMinUnit(String minUnit) {
        this.minUnit = minUnit;
    }

    public String getShowFlag() {
        return showFlag;
    }

    public void setShowFlag(String showFlag) {
        this.showFlag = showFlag;
    }

    public String getShowUnit() {
        return showUnit;
    }

    public void setShowUnit(String showUnit) {
        this.showUnit = showUnit;
    }

    public BigDecimal getRetailPrice() {
        return retailPrice;
    }

    public void setRetailPrice(BigDecimal retailPrice) {
        this.retailPrice = retailPrice;
    }

    public BigDecimal getWholesalePrice() {
        return wholesalePrice;
    }

    public void setWholesalePrice(BigDecimal wholesalePrice) {
        this.wholesalePrice = wholesalePrice;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public String getApplyBillcode() {
        return applyBillcode;
    }

    public void setApplyBillcode(String applyBillcode) {
        this.applyBillcode = applyBillcode;
    }

    public String getApplyOpercode() {
        return applyOpercode;
    }

    public void setApplyOpercode(String applyOpercode) {
        this.applyOpercode = applyOpercode;
    }

    public Date getApplyDate() {
        return applyDate;
    }

    public void setApplyDate(Date applyDate) {
        this.applyDate = applyDate;
    }

    public String getApplyState() {
        return applyState;
    }

    public void setApplyState(String applyState) {
        this.applyState = applyState;
    }

    public BigDecimal getApplyNum() {
        return applyNum;
    }

    public void setApplyNum(BigDecimal applyNum) {
        this.applyNum = applyNum;
    }

    public Integer getDays() {
        return days;
    }

    public void setDays(Integer days) {
        this.days = days;
    }

    public String getPreoutFlag() {
        return preoutFlag;
    }

    public void setPreoutFlag(String preoutFlag) {
        this.preoutFlag = preoutFlag;
    }

    public String getChargeFlag() {
        return chargeFlag;
    }

    public void setChargeFlag(String chargeFlag) {
        this.chargeFlag = chargeFlag;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientDept() {
        return patientDept;
    }

    public void setPatientDept(String patientDept) {
        this.patientDept = patientDept;
    }

    public String getDrugedBill() {
        return drugedBill;
    }

    public void setDrugedBill(String drugedBill) {
        this.drugedBill = drugedBill;
    }

    public String getDrugedDept() {
        return drugedDept;
    }

    public void setDrugedDept(String drugedDept) {
        this.drugedDept = drugedDept;
    }

    public String getDrugedEmpl() {
        return drugedEmpl;
    }

    public void setDrugedEmpl(String drugedEmpl) {
        this.drugedEmpl = drugedEmpl;
    }

    public Date getDrugedDate() {
        return drugedDate;
    }

    public void setDrugedDate(Date drugedDate) {
        this.drugedDate = drugedDate;
    }

    public BigDecimal getDrugedNum() {
        return drugedNum;
    }

    public void setDrugedNum(BigDecimal drugedNum) {
        this.drugedNum = drugedNum;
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

    public String getDfqFreq() {
        return dfqFreq;
    }

    public void setDfqFreq(String dfqFreq) {
        this.dfqFreq = dfqFreq;
    }

    public String getDfqCexp() {
        return dfqCexp;
    }

    public void setDfqCexp(String dfqCexp) {
        this.dfqCexp = dfqCexp;
    }

    public String getDoseModelCode() {
        return doseModelCode;
    }

    public void setDoseModelCode(String doseModelCode) {
        this.doseModelCode = doseModelCode;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getMoOrder() {
        return moOrder;
    }

    public void setMoOrder(String moOrder) {
        this.moOrder = moOrder;
    }

    public String getCombNo() {
        return combNo;
    }

    public void setCombNo(String combNo) {
        this.combNo = combNo;
    }

    public String getExecSqn() {
        return execSqn;
    }

    public void setExecSqn(String execSqn) {
        this.execSqn = execSqn;
    }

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

    public String getSendType() {
        return sendType;
    }

    public void setSendType(String sendType) {
        this.sendType = sendType;
    }

    public String getBillclassCode() {
        return billclassCode;
    }

    public void setBillclassCode(String billclassCode) {
        this.billclassCode = billclassCode;
    }

    public String getPrintState() {
        return printState;
    }

    public void setPrintState(String printState) {
        this.printState = printState;
    }

    public String getRelieveFlag() {
        return relieveFlag;
    }

    public void setRelieveFlag(String relieveFlag) {
        this.relieveFlag = relieveFlag;
    }

    public String getRelieveCode() {
        return relieveCode;
    }

    public void setRelieveCode(String relieveCode) {
        this.relieveCode = relieveCode;
    }

    public String getPrintEmpl() {
        return printEmpl;
    }

    public void setPrintEmpl(String printEmpl) {
        this.printEmpl = printEmpl;
    }

    public Date getPrintDate() {
        return printDate;
    }

    public void setPrintDate(Date printDate) {
        this.printDate = printDate;
    }

    public Long getOutBillCode() {
        return outBillCode;
    }

    public void setOutBillCode(Long outBillCode) {
        this.outBillCode = outBillCode;
    }

    public String getValidState() {
        return validState;
    }

    public void setValidState(String validState) {
        this.validState = validState;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getCancelEmpl() {
        return cancelEmpl;
    }

    public void setCancelEmpl(String cancelEmpl) {
        this.cancelEmpl = cancelEmpl;
    }

    public Date getCancelDate() {
        return cancelDate;
    }

    public void setCancelDate(Date cancelDate) {
        this.cancelDate = cancelDate;
    }

    public String getPlaceCode() {
        return placeCode;
    }

    public void setPlaceCode(String placeCode) {
        this.placeCode = placeCode;
    }

    public String getRecipeDept() {
        return recipeDept;
    }

    public void setRecipeDept(String recipeDept) {
        this.recipeDept = recipeDept;
    }

    public String getRecipeOper() {
        return recipeOper;
    }

    public void setRecipeOper(String recipeOper) {
        this.recipeOper = recipeOper;
    }

    public String getBabyFlag() {
        return babyFlag;
    }

    public void setBabyFlag(String babyFlag) {
        this.babyFlag = babyFlag;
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

    public String getCompoundGroup() {
        return compoundGroup;
    }

    public void setCompoundGroup(String compoundGroup) {
        this.compoundGroup = compoundGroup;
    }

    public String getCompoundFlag() {
        return compoundFlag;
    }

    public void setCompoundFlag(String compoundFlag) {
        this.compoundFlag = compoundFlag;
    }

    public String getCompoundExec() {
        return compoundExec;
    }

    public void setCompoundExec(String compoundExec) {
        this.compoundExec = compoundExec;
    }

    public String getCompoundOper() {
        return compoundOper;
    }

    public void setCompoundOper(String compoundOper) {
        this.compoundOper = compoundOper;
    }

    public Date getCompoundDate() {
        return compoundDate;
    }

    public void setCompoundDate(Date compoundDate) {
        this.compoundDate = compoundDate;
    }

    public String getAuditOper1() {
        return auditOper1;
    }

    public void setAuditOper1(String auditOper1) {
        this.auditOper1 = auditOper1;
    }

    public Date getAuditDate1() {
        return auditDate1;
    }

    public void setAuditDate1(Date auditDate1) {
        this.auditDate1 = auditDate1;
    }

    public String getAuditOper2() {
        return auditOper2;
    }

    public void setAuditOper2(String auditOper2) {
        this.auditOper2 = auditOper2;
    }

    public Date getAuditDate2() {
        return auditDate2;
    }

    public void setAuditDate2(Date auditDate2) {
        this.auditDate2 = auditDate2;
    }

    public String getAuditOper3() {
        return auditOper3;
    }

    public void setAuditOper3(String auditOper3) {
        this.auditOper3 = auditOper3;
    }

    public Date getAuditDate3() {
        return auditDate3;
    }

    public void setAuditDate3(Date auditDate3) {
        this.auditDate3 = auditDate3;
    }

    public String getExeFlag2() {
        return exeFlag2;
    }

    public void setExeFlag2(String exeFlag2) {
        this.exeFlag2 = exeFlag2;
    }

    public Short getPrintNum() {
        return printNum;
    }

    public void setPrintNum(Short printNum) {
        this.printNum = printNum;
    }

    public String getPreFlag() {
        return preFlag;
    }

    public void setPreFlag(String preFlag) {
        this.preFlag = preFlag;
    }
}