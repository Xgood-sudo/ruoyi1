package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 住院费用汇总表
 */
public class FinIpbFeeinfo {
    /**
    * 处方号
    */
    private String recipeNo;

    /**
    * 最小费用代码
    */
    private String feeCode;

    /**
    * 执行科室代码
    */
    private String executeDeptcode;

    /**
    * 结算序号
    */
    private Short balanceNo;

    /**
    * 交易类型,1正交易，2反交易
    */
    private String transType;

    /**
    * 住院流水号
    */
    private String inpatientNo;

    /**
    * 姓名
    */
    private String name;

    /**
    * 结算类别 01-自费  02-保险 03-公费在职 04-公费退休 05-公费高干
    */
    private String paykindCode;

    /**
    * 合同单位
    */
    private String pactCode;

    /**
    * 在院科室代码
    */
    private String inhosDeptcode;

    /**
    * 护士站代码
    */
    private String nurseCellCode;

    /**
    * 开立科室代码
    */
    private String recipeDeptcode;

    /**
    * 扣库科室代码
    */
    private String stockDeptcode;

    /**
    * 开立医师代码
    */
    private String recipeDoccode;

    /**
    * 费用金额
    */
    private BigDecimal totCost;

    /**
    * 自费金额
    */
    private BigDecimal ownCost;

    /**
    * 自付金额
    */
    private BigDecimal payCost;

    /**
    * 公费金额
    */
    private BigDecimal pubCost;

    /**
    * 优惠金额
    */
    private BigDecimal ecoCost;

    /**
    * 划价人
    */
    private String chargeOpercode;

    /**
    * 划价日期
    */
    private Date chargeDate;

    /**
    * 计费人
    */
    private String feeOpercode;

    /**
    * 计费日期
    */
    private Date feeDate;

    /**
    * 结算人代码
    */
    private String balanceOpercode;

    /**
    * 结算时间
    */
    private Date balanceDate;

    /**
    * 结算发票号
    */
    private String invoiceNo;

    /**
    * 结算标志 0:未结算；1:已结算 2:已结转
    */
    private String balanceState;

    /**
    * 审核序号
    */
    private String checkNo;

    /**
    * 婴儿标记1：是，0：否(初始值为0)
    */
    private String babyFlag;

    /**
    * 扩展标志(公费患者是否使用了自费的项目0否,1是)
    */
    private String extFlag;

    /**
    * 扩展代码(中山一：保存退费原记录的处方号)
    */
    private String extCode;

    /**
    * 扩展日期
    */
    private Date extDate;

    /**
    * 扩展操作员
    */
    private String extOpercode;

    /**
    * 收费员科室
    */
    private String feeoperDeptcode;

    /**
    * 扩展标志1
    */
    private String extFlag1;

    /**
    * 扩展标志2(收费方式0住院处直接收费,1护士站医嘱收费,2确认收费,3身份变更,4比例调整)
    */
    private String extFlag2;

    /**
    * 开方医师组别号
    */
    private String groupCode;

    /**
    * 患者所属亚专科编码
    */
    private String subspecialtyCode;

    /**
    * 患者所属亚专科名称
    */
    private String subspecialtyName;

    public String getRecipeNo() {
        return recipeNo;
    }

    public void setRecipeNo(String recipeNo) {
        this.recipeNo = recipeNo;
    }

    public String getFeeCode() {
        return feeCode;
    }

    public void setFeeCode(String feeCode) {
        this.feeCode = feeCode;
    }

    public String getExecuteDeptcode() {
        return executeDeptcode;
    }

    public void setExecuteDeptcode(String executeDeptcode) {
        this.executeDeptcode = executeDeptcode;
    }

    public Short getBalanceNo() {
        return balanceNo;
    }

    public void setBalanceNo(Short balanceNo) {
        this.balanceNo = balanceNo;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public String getInpatientNo() {
        return inpatientNo;
    }

    public void setInpatientNo(String inpatientNo) {
        this.inpatientNo = inpatientNo;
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

    public String getInhosDeptcode() {
        return inhosDeptcode;
    }

    public void setInhosDeptcode(String inhosDeptcode) {
        this.inhosDeptcode = inhosDeptcode;
    }

    public String getNurseCellCode() {
        return nurseCellCode;
    }

    public void setNurseCellCode(String nurseCellCode) {
        this.nurseCellCode = nurseCellCode;
    }

    public String getRecipeDeptcode() {
        return recipeDeptcode;
    }

    public void setRecipeDeptcode(String recipeDeptcode) {
        this.recipeDeptcode = recipeDeptcode;
    }

    public String getStockDeptcode() {
        return stockDeptcode;
    }

    public void setStockDeptcode(String stockDeptcode) {
        this.stockDeptcode = stockDeptcode;
    }

    public String getRecipeDoccode() {
        return recipeDoccode;
    }

    public void setRecipeDoccode(String recipeDoccode) {
        this.recipeDoccode = recipeDoccode;
    }

    public BigDecimal getTotCost() {
        return totCost;
    }

    public void setTotCost(BigDecimal totCost) {
        this.totCost = totCost;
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

    public BigDecimal getPubCost() {
        return pubCost;
    }

    public void setPubCost(BigDecimal pubCost) {
        this.pubCost = pubCost;
    }

    public BigDecimal getEcoCost() {
        return ecoCost;
    }

    public void setEcoCost(BigDecimal ecoCost) {
        this.ecoCost = ecoCost;
    }

    public String getChargeOpercode() {
        return chargeOpercode;
    }

    public void setChargeOpercode(String chargeOpercode) {
        this.chargeOpercode = chargeOpercode;
    }

    public Date getChargeDate() {
        return chargeDate;
    }

    public void setChargeDate(Date chargeDate) {
        this.chargeDate = chargeDate;
    }

    public String getFeeOpercode() {
        return feeOpercode;
    }

    public void setFeeOpercode(String feeOpercode) {
        this.feeOpercode = feeOpercode;
    }

    public Date getFeeDate() {
        return feeDate;
    }

    public void setFeeDate(Date feeDate) {
        this.feeDate = feeDate;
    }

    public String getBalanceOpercode() {
        return balanceOpercode;
    }

    public void setBalanceOpercode(String balanceOpercode) {
        this.balanceOpercode = balanceOpercode;
    }

    public Date getBalanceDate() {
        return balanceDate;
    }

    public void setBalanceDate(Date balanceDate) {
        this.balanceDate = balanceDate;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public String getBalanceState() {
        return balanceState;
    }

    public void setBalanceState(String balanceState) {
        this.balanceState = balanceState;
    }

    public String getCheckNo() {
        return checkNo;
    }

    public void setCheckNo(String checkNo) {
        this.checkNo = checkNo;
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

    public String getExtCode() {
        return extCode;
    }

    public void setExtCode(String extCode) {
        this.extCode = extCode;
    }

    public Date getExtDate() {
        return extDate;
    }

    public void setExtDate(Date extDate) {
        this.extDate = extDate;
    }

    public String getExtOpercode() {
        return extOpercode;
    }

    public void setExtOpercode(String extOpercode) {
        this.extOpercode = extOpercode;
    }

    public String getFeeoperDeptcode() {
        return feeoperDeptcode;
    }

    public void setFeeoperDeptcode(String feeoperDeptcode) {
        this.feeoperDeptcode = feeoperDeptcode;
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

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    public String getSubspecialtyCode() {
        return subspecialtyCode;
    }

    public void setSubspecialtyCode(String subspecialtyCode) {
        this.subspecialtyCode = subspecialtyCode;
    }

    public String getSubspecialtyName() {
        return subspecialtyName;
    }

    public void setSubspecialtyName(String subspecialtyName) {
        this.subspecialtyName = subspecialtyName;
    }
}