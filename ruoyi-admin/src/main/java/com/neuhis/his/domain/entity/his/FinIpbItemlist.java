package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 住院非药品明细表
    */
public class FinIpbItemlist {
    /**
    * 处方号
    */
    private String recipeNo;

    /**
    * 交易类型,1正交易，2反交易
    */
    private String transType;

    /**
    * 处方内项目流水号
    */
    private Short sequenceNo;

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
    * 更新库存的流水号(物资)
    */
    private Long updateSequenceno;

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
    * 执行科室代码
    */
    private String executeDeptcode;

    /**
    * 扣库科室代码
    */
    private String stockDeptcode;

    /**
    * 开立医师代码
    */
    private String recipeDoccode;

    /**
    * 项目代码
    */
    private String itemCode;

    /**
    * 最小费用代码
    */
    private String feeCode;

    /**
    * 中心代码
    */
    private String centerCode;

    /**
    * 项目名称
    */
    private String itemName;

    /**
    * 单价
    */
    private BigDecimal unitPrice;

    /**
    * 数量
    */
    private BigDecimal qty;

    /**
    * 当前单位
    */
    private String currentUnit;

    /**
    * 组套代码
    */
    private String packageCode;

    /**
    * 组套名称
    */
    private String packageName;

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
    * 出库单序列号
    */
    private Long sendmatSequence;

    /**
    * 发放状态（0 划价 2发放（执行） 1 批费）
    */
    private String sendFlag;

    /**
    * 是否婴儿用 0 不是 1 是
    */
    private String babyFlag;

    /**
    * 急诊抢救标志
    */
    private String jzqjFlag;

    /**
    * 出院带疗标记 0 否 1 是
    */
    private String broughtFlag;

    /**
    * 扩展标志(公费患者是否使用了自费的项目0否,1是)
    */
    private String extFlag;

    /**
    * 结算发票号
    */
    private String invoiceNo;

    /**
    * 结算序号
    */
    private Short balanceNo;

    /**
    * 结算状态
    */
    private String balanceState;

    /**
    * 可退数量
    */
    private BigDecimal nobackNum;

    /**
    * 扩展代码(中山一：保存退费原记录的处方号)
    */
    private String extCode;

    /**
    * 扩展操作员
    */
    private String extOpercode;

    /**
    * 扩展日期
    */
    private Date extDate;

    /**
    * 审批号(中山一：退费时保存退费申请单号)
    */
    private String apprno;

    /**
    * 划价人
    */
    private String chargeOpercode;

    /**
    * 划价日期
    */
    private Date chargeDate;

    /**
    * 已确认数
    */
    private BigDecimal confirmNum;

    /**
    * 设备号
    */
    private String machineNo;

    /**
    * 执行人代码
    */
    private String execOpercode;

    /**
    * 执行日期
    */
    private Date execDate;

    /**
    * 发放人
    */
    private String sendOpercode;

    /**
    * 计费人
    */
    private String feeOpercode;

    /**
    * 计费日期
    */
    private Date feeDate;

    /**
    * 发放日期
    */
    private Date sendDate;

    /**
    * 审核人
    */
    private String checkOpercode;

    /**
    * 审核序号
    */
    private String checkNo;

    /**
    * 医嘱流水号
    */
    private String moOrder;

    /**
    * 医嘱执行单流水号
    */
    private String moExecSqn;

    /**
    * 收费比率
    */
    private BigDecimal feeRate;

    /**
    * 收费员科室
    */
    private String feeoperDeptcode;

    /**
    * 上传标志
    */
    private String uploadFlag;

    /**
    * 扩展标志1
    */
    private String extFlag1;

    /**
    * 扩展标志2(收费方式0住院处直接收费,1护士站医嘱收费,2确认收费,3身份变更,4比例调整) 5 终端确认收费 6终端取消
    */
    private String extFlag2;

    /**
    * 聊城市医保新增(记录凭单号)
    */
    private String extFlag3;

    /**
    * 开方医师组别号
    */
    private String groupCode;

    /**
    * 门诊处方
    */
    private String extFlag4;

    /**
    * 退费原始处方序列号
    */
    private Short backRecipeSeq;

    private String extFlag5;

    private String extFlag6;

    /**
    * 患者所属亚专科编码
    */
    private String subspecialtyCode;

    /**
    * 患者所属亚专科名称
    */
    private String subspecialtyName;

    /**
    * 医生所属亚专科编码
    */
    private String docSubspecialtyCode;

    /**
    * 医生所属亚专科名称
    */
    private String docSubspecialtyName;

    public String getRecipeNo() {
        return recipeNo;
    }

    public void setRecipeNo(String recipeNo) {
        this.recipeNo = recipeNo;
    }

    public String getTransType() {
        return transType;
    }

    public void setTransType(String transType) {
        this.transType = transType;
    }

    public Short getSequenceNo() {
        return sequenceNo;
    }

    public void setSequenceNo(Short sequenceNo) {
        this.sequenceNo = sequenceNo;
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

    public Long getUpdateSequenceno() {
        return updateSequenceno;
    }

    public void setUpdateSequenceno(Long updateSequenceno) {
        this.updateSequenceno = updateSequenceno;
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

    public String getExecuteDeptcode() {
        return executeDeptcode;
    }

    public void setExecuteDeptcode(String executeDeptcode) {
        this.executeDeptcode = executeDeptcode;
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

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getFeeCode() {
        return feeCode;
    }

    public void setFeeCode(String feeCode) {
        this.feeCode = feeCode;
    }

    public String getCenterCode() {
        return centerCode;
    }

    public void setCenterCode(String centerCode) {
        this.centerCode = centerCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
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

    public String getCurrentUnit() {
        return currentUnit;
    }

    public void setCurrentUnit(String currentUnit) {
        this.currentUnit = currentUnit;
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

    public Long getSendmatSequence() {
        return sendmatSequence;
    }

    public void setSendmatSequence(Long sendmatSequence) {
        this.sendmatSequence = sendmatSequence;
    }

    public String getSendFlag() {
        return sendFlag;
    }

    public void setSendFlag(String sendFlag) {
        this.sendFlag = sendFlag;
    }

    public String getBabyFlag() {
        return babyFlag;
    }

    public void setBabyFlag(String babyFlag) {
        this.babyFlag = babyFlag;
    }

    public String getJzqjFlag() {
        return jzqjFlag;
    }

    public void setJzqjFlag(String jzqjFlag) {
        this.jzqjFlag = jzqjFlag;
    }

    public String getBroughtFlag() {
        return broughtFlag;
    }

    public void setBroughtFlag(String broughtFlag) {
        this.broughtFlag = broughtFlag;
    }

    public String getExtFlag() {
        return extFlag;
    }

    public void setExtFlag(String extFlag) {
        this.extFlag = extFlag;
    }

    public String getInvoiceNo() {
        return invoiceNo;
    }

    public void setInvoiceNo(String invoiceNo) {
        this.invoiceNo = invoiceNo;
    }

    public Short getBalanceNo() {
        return balanceNo;
    }

    public void setBalanceNo(Short balanceNo) {
        this.balanceNo = balanceNo;
    }

    public String getBalanceState() {
        return balanceState;
    }

    public void setBalanceState(String balanceState) {
        this.balanceState = balanceState;
    }

    public BigDecimal getNobackNum() {
        return nobackNum;
    }

    public void setNobackNum(BigDecimal nobackNum) {
        this.nobackNum = nobackNum;
    }

    public String getExtCode() {
        return extCode;
    }

    public void setExtCode(String extCode) {
        this.extCode = extCode;
    }

    public String getExtOpercode() {
        return extOpercode;
    }

    public void setExtOpercode(String extOpercode) {
        this.extOpercode = extOpercode;
    }

    public Date getExtDate() {
        return extDate;
    }

    public void setExtDate(Date extDate) {
        this.extDate = extDate;
    }

    public String getApprno() {
        return apprno;
    }

    public void setApprno(String apprno) {
        this.apprno = apprno;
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

    public BigDecimal getConfirmNum() {
        return confirmNum;
    }

    public void setConfirmNum(BigDecimal confirmNum) {
        this.confirmNum = confirmNum;
    }

    public String getMachineNo() {
        return machineNo;
    }

    public void setMachineNo(String machineNo) {
        this.machineNo = machineNo;
    }

    public String getExecOpercode() {
        return execOpercode;
    }

    public void setExecOpercode(String execOpercode) {
        this.execOpercode = execOpercode;
    }

    public Date getExecDate() {
        return execDate;
    }

    public void setExecDate(Date execDate) {
        this.execDate = execDate;
    }

    public String getSendOpercode() {
        return sendOpercode;
    }

    public void setSendOpercode(String sendOpercode) {
        this.sendOpercode = sendOpercode;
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

    public Date getSendDate() {
        return sendDate;
    }

    public void setSendDate(Date sendDate) {
        this.sendDate = sendDate;
    }

    public String getCheckOpercode() {
        return checkOpercode;
    }

    public void setCheckOpercode(String checkOpercode) {
        this.checkOpercode = checkOpercode;
    }

    public String getCheckNo() {
        return checkNo;
    }

    public void setCheckNo(String checkNo) {
        this.checkNo = checkNo;
    }

    public String getMoOrder() {
        return moOrder;
    }

    public void setMoOrder(String moOrder) {
        this.moOrder = moOrder;
    }

    public String getMoExecSqn() {
        return moExecSqn;
    }

    public void setMoExecSqn(String moExecSqn) {
        this.moExecSqn = moExecSqn;
    }

    public BigDecimal getFeeRate() {
        return feeRate;
    }

    public void setFeeRate(BigDecimal feeRate) {
        this.feeRate = feeRate;
    }

    public String getFeeoperDeptcode() {
        return feeoperDeptcode;
    }

    public void setFeeoperDeptcode(String feeoperDeptcode) {
        this.feeoperDeptcode = feeoperDeptcode;
    }

    public String getUploadFlag() {
        return uploadFlag;
    }

    public void setUploadFlag(String uploadFlag) {
        this.uploadFlag = uploadFlag;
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

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    public String getExtFlag4() {
        return extFlag4;
    }

    public void setExtFlag4(String extFlag4) {
        this.extFlag4 = extFlag4;
    }

    public Short getBackRecipeSeq() {
        return backRecipeSeq;
    }

    public void setBackRecipeSeq(Short backRecipeSeq) {
        this.backRecipeSeq = backRecipeSeq;
    }

    public String getExtFlag5() {
        return extFlag5;
    }

    public void setExtFlag5(String extFlag5) {
        this.extFlag5 = extFlag5;
    }

    public String getExtFlag6() {
        return extFlag6;
    }

    public void setExtFlag6(String extFlag6) {
        this.extFlag6 = extFlag6;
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
}