package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 住院医嘱
    */
public class MetOrdiOrder {
    /**
    * 医嘱流水号
    */
    private String moOrder;

    /**
    * 住院患者流水号
    */
    private String inpatientNo;

    /**
    * 患者科室编码
    */
    private String deptCode;

    /**
    * 患者护士站编码
    */
    private String nurseCellCode;

    /**
    * 住院医嘱状态e(10待审核、20已提交、30已接收、40已执行、50已完成、90停止作废)
    */
    private String moState;

    /**
    * 项目类型e(1药品、2诊疗)
    */
    private String itemType;

    /**
    * 流程类别编码e
    */
    private String flowClass;

    /**
    * 术语类型编码
    */
    private String termClass;

    /**
    * 住院医嘱类型编码
    */
    private String ipoKind;

    /**
    * 医嘱名称
    */
    private String orderName;

    /**
    * 组合号
    */
    private String comboNo;

    /**
    * 术语编码
    */
    private String termId;

    /**
    * 术语名称
    */
    private String termName;

    /**
    * 执行科室编码
    */
    private String execDept;

    /**
    * 参考金额
    */
    private BigDecimal costRef;

    /**
    * 开始时间
    */
    private Date beginDate;

    /**
    * 停止时间
    */
    private Date endDate;

    /**
    * 是否嘱托类医嘱
    */
    private String discribeFlag;

    /**
    * 长临标记(0临时、1长期)
    */
    private String decmpsFlag;

    /**
    * 本次分解时间
    */
    private Date dateCurmodc;

    /**
    * 下次分解时间
    */
    private Date dateNxtmodc;

    /**
    * 备注
    */
    private String memo;

    /**
    * 组使用序号
    */
    private Integer comboExecSort;

    /**
    * 组内顺序号
    */
    private Integer comboSeq;

    /**
    * 开立时间
    */
    private Date moDate;

    /**
    * 开立人
    */
    private String moOper;

    /**
    * 开立医生
    */
    private String moDoc;

    /**
    * 开立医疗组
    */
    private String moMedgrp;

    /**
    * 开立科室
    */
    private String moDept;

    /**
    * 上级审核人
    */
    private String approveOper;

    /**
    * 上级审核时间
    */
    private Date approveDate;

    /**
    * 接收护士
    */
    private String confirmOper;

    /**
    * 第二接收护士
    */
    private String sedConfirmOper;

    /**
    * 接收时间
    */
    private Date confirmDate;

    /**
    * 执行人
    */
    private String execOper;

    /**
    * 执行时间
    */
    private Date execDate;

    /**
    * 完成人
    */
    private String finishOper;

    /**
    * 完成时间
    */
    private Date finishDate;

    /**
    * 作废/停止人
    */
    private String dcOper;

    /**
    * 作废/停止医生
    */
    private String dcDoc;

    /**
    * 停止操作时间
    */
    private Date dcDate;

    /**
    * 医嘱停止/作废原因
    */
    private String dcReason;

    /**
    * 接收停止人
    */
    private String dcConfirmOper;

    /**
    * 接收停止时间
    */
    private Date dcConfirmDate;

    /**
    * 是否接收过停止
    */
    private String dcConfirmFlag;

    /**
    * 顺序号
    */
    private Integer sortNo;

    /**
    * 是否有执行备注
    */
    private String execmemoFlag;

    /**
    * 是否已计费
    */
    private String chargeFlag;

    /**
    * 使用附材包编码
    */
    private String subtblPackage;

    /**
    * 医保待遇标志
    */
    private String siFlag;

    /**
    * 费用附属信息
    */
    private String siSupport;

    /**
    * 每次量
    */
    private BigDecimal doseOnce;

    /**
    * 每次量单位
    */
    private String doseUnit;

    /**
    * 每次量单位等级e
    */
    private String doseUnitLv;

    /**
    * 自定义每次量
    */
    private String customDose;

    /**
    * 频次编码
    */
    private String frequencyCode;

    /**
    * 给药途径编码
    */
    private String usageCode;

    /**
    * 天数、付数
    */
    private Short days;

    /**
    * 总量
    */
    private BigDecimal totQty;

    /**
    * 总量单位
    */
    private String totUnit;

    /**
    * 总量单位等级e
    */
    private String totUnitLv;

    /**
    * 药品性质编码e
    */
    private String drugQuality;

    /**
    * 剂型编码c
    */
    private String doseModel;

    /**
    * 取药药房编码
    */
    private String drugstore;

    /**
    * 执行时间点
    */
    private String execTimes;

    /**
    * 不均待给药量
    */
    private String execDoses;

    /**
    * 主要标志
    */
    private String mainFlag;

    /**
    * 是否需皮试
    */
    private String needHypoFlag;

    /**
    * 皮试结果e(0阴性、1阳性)
    */
    private String hypoResult;

    /**
    * 抗生素使用类型e(0未知、1预防性、2治疗性)
    */
    private String antibioticType;

    /**
    * 首日量
    */
    private String firstAdds;

    /**
    * 草药特殊煎制法c
    */
    private String herbProcess;

    /**
    * 草药药方名称
    */
    private String herbRecipeName;

    /**
    * 检查部位
    */
    private String examPart;

    /**
    * 是否加急
    */
    private String emcFlag;

    /**
    * 检验送检样本编码c
    */
    private String labSpecimen;

    /**
    * 检验使用输入申请单类型
    */
    private String labGroup;

    /**
    * 外部申请单(条码)号
    */
    private String applyNo;

    /**
    * 是否附材
    */
    private String subtblFlag;

    /**
    * 是否附材包
    */
    private String subPackFlag;

    /**
    * 附材使用类别e(0每次都有、1首次、2首次除外)
    */
    private String subUseType;

    /**
    * 附材是否按天循环
    */
    private String subDayFlag;

    /**
    * 扩展字段1
    */
    private String extData1;

    /**
    * 扩展字段2
    */
    private String extData2;

    /**
    * 扩展字段3
    */
    private String extData3;

    /**
    * 扩展字段4
    */
    private String extData4;

    /**
    * 扩展字段5
    */
    private String extData5;

    /**
    * 扩展字段6
    */
    private String extData6;

    /**
    * 扩展字段7
    */
    private String extData7;

    /**
    * 扩展字段8
    */
    private String extData8;

    /**
    * 扩展字段9
    */
    private String extData9;

    /**
    * 扩展字段10
    */
    private String extData10;

    /**
    * 创建日期
    */
    private Date createDate;

    /**
    * 操作员编码
    */
    private String operCode;

    /**
    * 操作日期
    */
    private Date operDate;

    /**
    * 是否需要终端执行确认e（1需要,0不需要）
    */
    private String needConfirmFlag;

    /**
    * 			检验采样部位编码c
    */
    private String labPart;

    /**
    * 是否为护嘱
    */
    private String nurseOrderFlag;

    /**
    * 执行天数
    */
    private String execDays;

    public String getMoOrder() {
        return moOrder;
    }

    public void setMoOrder(String moOrder) {
        this.moOrder = moOrder;
    }

    public String getInpatientNo() {
        return inpatientNo;
    }

    public void setInpatientNo(String inpatientNo) {
        this.inpatientNo = inpatientNo;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getNurseCellCode() {
        return nurseCellCode;
    }

    public void setNurseCellCode(String nurseCellCode) {
        this.nurseCellCode = nurseCellCode;
    }

    public String getMoState() {
        return moState;
    }

    public void setMoState(String moState) {
        this.moState = moState;
    }

    public String getItemType() {
        return itemType;
    }

    public void setItemType(String itemType) {
        this.itemType = itemType;
    }

    public String getFlowClass() {
        return flowClass;
    }

    public void setFlowClass(String flowClass) {
        this.flowClass = flowClass;
    }

    public String getTermClass() {
        return termClass;
    }

    public void setTermClass(String termClass) {
        this.termClass = termClass;
    }

    public String getIpoKind() {
        return ipoKind;
    }

    public void setIpoKind(String ipoKind) {
        this.ipoKind = ipoKind;
    }

    public String getOrderName() {
        return orderName;
    }

    public void setOrderName(String orderName) {
        this.orderName = orderName;
    }

    public String getComboNo() {
        return comboNo;
    }

    public void setComboNo(String comboNo) {
        this.comboNo = comboNo;
    }

    public String getTermId() {
        return termId;
    }

    public void setTermId(String termId) {
        this.termId = termId;
    }

    public String getTermName() {
        return termName;
    }

    public void setTermName(String termName) {
        this.termName = termName;
    }

    public String getExecDept() {
        return execDept;
    }

    public void setExecDept(String execDept) {
        this.execDept = execDept;
    }

    public BigDecimal getCostRef() {
        return costRef;
    }

    public void setCostRef(BigDecimal costRef) {
        this.costRef = costRef;
    }

    public Date getBeginDate() {
        return beginDate;
    }

    public void setBeginDate(Date beginDate) {
        this.beginDate = beginDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getDiscribeFlag() {
        return discribeFlag;
    }

    public void setDiscribeFlag(String discribeFlag) {
        this.discribeFlag = discribeFlag;
    }

    public String getDecmpsFlag() {
        return decmpsFlag;
    }

    public void setDecmpsFlag(String decmpsFlag) {
        this.decmpsFlag = decmpsFlag;
    }

    public Date getDateCurmodc() {
        return dateCurmodc;
    }

    public void setDateCurmodc(Date dateCurmodc) {
        this.dateCurmodc = dateCurmodc;
    }

    public Date getDateNxtmodc() {
        return dateNxtmodc;
    }

    public void setDateNxtmodc(Date dateNxtmodc) {
        this.dateNxtmodc = dateNxtmodc;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public Integer getComboExecSort() {
        return comboExecSort;
    }

    public void setComboExecSort(Integer comboExecSort) {
        this.comboExecSort = comboExecSort;
    }

    public Integer getComboSeq() {
        return comboSeq;
    }

    public void setComboSeq(Integer comboSeq) {
        this.comboSeq = comboSeq;
    }

    public Date getMoDate() {
        return moDate;
    }

    public void setMoDate(Date moDate) {
        this.moDate = moDate;
    }

    public String getMoOper() {
        return moOper;
    }

    public void setMoOper(String moOper) {
        this.moOper = moOper;
    }

    public String getMoDoc() {
        return moDoc;
    }

    public void setMoDoc(String moDoc) {
        this.moDoc = moDoc;
    }

    public String getMoMedgrp() {
        return moMedgrp;
    }

    public void setMoMedgrp(String moMedgrp) {
        this.moMedgrp = moMedgrp;
    }

    public String getMoDept() {
        return moDept;
    }

    public void setMoDept(String moDept) {
        this.moDept = moDept;
    }

    public String getApproveOper() {
        return approveOper;
    }

    public void setApproveOper(String approveOper) {
        this.approveOper = approveOper;
    }

    public Date getApproveDate() {
        return approveDate;
    }

    public void setApproveDate(Date approveDate) {
        this.approveDate = approveDate;
    }

    public String getConfirmOper() {
        return confirmOper;
    }

    public void setConfirmOper(String confirmOper) {
        this.confirmOper = confirmOper;
    }

    public String getSedConfirmOper() {
        return sedConfirmOper;
    }

    public void setSedConfirmOper(String sedConfirmOper) {
        this.sedConfirmOper = sedConfirmOper;
    }

    public Date getConfirmDate() {
        return confirmDate;
    }

    public void setConfirmDate(Date confirmDate) {
        this.confirmDate = confirmDate;
    }

    public String getExecOper() {
        return execOper;
    }

    public void setExecOper(String execOper) {
        this.execOper = execOper;
    }

    public Date getExecDate() {
        return execDate;
    }

    public void setExecDate(Date execDate) {
        this.execDate = execDate;
    }

    public String getFinishOper() {
        return finishOper;
    }

    public void setFinishOper(String finishOper) {
        this.finishOper = finishOper;
    }

    public Date getFinishDate() {
        return finishDate;
    }

    public void setFinishDate(Date finishDate) {
        this.finishDate = finishDate;
    }

    public String getDcOper() {
        return dcOper;
    }

    public void setDcOper(String dcOper) {
        this.dcOper = dcOper;
    }

    public String getDcDoc() {
        return dcDoc;
    }

    public void setDcDoc(String dcDoc) {
        this.dcDoc = dcDoc;
    }

    public Date getDcDate() {
        return dcDate;
    }

    public void setDcDate(Date dcDate) {
        this.dcDate = dcDate;
    }

    public String getDcReason() {
        return dcReason;
    }

    public void setDcReason(String dcReason) {
        this.dcReason = dcReason;
    }

    public String getDcConfirmOper() {
        return dcConfirmOper;
    }

    public void setDcConfirmOper(String dcConfirmOper) {
        this.dcConfirmOper = dcConfirmOper;
    }

    public Date getDcConfirmDate() {
        return dcConfirmDate;
    }

    public void setDcConfirmDate(Date dcConfirmDate) {
        this.dcConfirmDate = dcConfirmDate;
    }

    public String getDcConfirmFlag() {
        return dcConfirmFlag;
    }

    public void setDcConfirmFlag(String dcConfirmFlag) {
        this.dcConfirmFlag = dcConfirmFlag;
    }

    public Integer getSortNo() {
        return sortNo;
    }

    public void setSortNo(Integer sortNo) {
        this.sortNo = sortNo;
    }

    public String getExecmemoFlag() {
        return execmemoFlag;
    }

    public void setExecmemoFlag(String execmemoFlag) {
        this.execmemoFlag = execmemoFlag;
    }

    public String getChargeFlag() {
        return chargeFlag;
    }

    public void setChargeFlag(String chargeFlag) {
        this.chargeFlag = chargeFlag;
    }

    public String getSubtblPackage() {
        return subtblPackage;
    }

    public void setSubtblPackage(String subtblPackage) {
        this.subtblPackage = subtblPackage;
    }

    public String getSiFlag() {
        return siFlag;
    }

    public void setSiFlag(String siFlag) {
        this.siFlag = siFlag;
    }

    public String getSiSupport() {
        return siSupport;
    }

    public void setSiSupport(String siSupport) {
        this.siSupport = siSupport;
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

    public String getDoseUnitLv() {
        return doseUnitLv;
    }

    public void setDoseUnitLv(String doseUnitLv) {
        this.doseUnitLv = doseUnitLv;
    }

    public String getCustomDose() {
        return customDose;
    }

    public void setCustomDose(String customDose) {
        this.customDose = customDose;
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

    public Short getDays() {
        return days;
    }

    public void setDays(Short days) {
        this.days = days;
    }

    public BigDecimal getTotQty() {
        return totQty;
    }

    public void setTotQty(BigDecimal totQty) {
        this.totQty = totQty;
    }

    public String getTotUnit() {
        return totUnit;
    }

    public void setTotUnit(String totUnit) {
        this.totUnit = totUnit;
    }

    public String getTotUnitLv() {
        return totUnitLv;
    }

    public void setTotUnitLv(String totUnitLv) {
        this.totUnitLv = totUnitLv;
    }

    public String getDrugQuality() {
        return drugQuality;
    }

    public void setDrugQuality(String drugQuality) {
        this.drugQuality = drugQuality;
    }

    public String getDoseModel() {
        return doseModel;
    }

    public void setDoseModel(String doseModel) {
        this.doseModel = doseModel;
    }

    public String getDrugstore() {
        return drugstore;
    }

    public void setDrugstore(String drugstore) {
        this.drugstore = drugstore;
    }

    public String getExecTimes() {
        return execTimes;
    }

    public void setExecTimes(String execTimes) {
        this.execTimes = execTimes;
    }

    public String getExecDoses() {
        return execDoses;
    }

    public void setExecDoses(String execDoses) {
        this.execDoses = execDoses;
    }

    public String getMainFlag() {
        return mainFlag;
    }

    public void setMainFlag(String mainFlag) {
        this.mainFlag = mainFlag;
    }

    public String getNeedHypoFlag() {
        return needHypoFlag;
    }

    public void setNeedHypoFlag(String needHypoFlag) {
        this.needHypoFlag = needHypoFlag;
    }

    public String getHypoResult() {
        return hypoResult;
    }

    public void setHypoResult(String hypoResult) {
        this.hypoResult = hypoResult;
    }

    public String getAntibioticType() {
        return antibioticType;
    }

    public void setAntibioticType(String antibioticType) {
        this.antibioticType = antibioticType;
    }

    public String getFirstAdds() {
        return firstAdds;
    }

    public void setFirstAdds(String firstAdds) {
        this.firstAdds = firstAdds;
    }

    public String getHerbProcess() {
        return herbProcess;
    }

    public void setHerbProcess(String herbProcess) {
        this.herbProcess = herbProcess;
    }

    public String getHerbRecipeName() {
        return herbRecipeName;
    }

    public void setHerbRecipeName(String herbRecipeName) {
        this.herbRecipeName = herbRecipeName;
    }

    public String getExamPart() {
        return examPart;
    }

    public void setExamPart(String examPart) {
        this.examPart = examPart;
    }

    public String getEmcFlag() {
        return emcFlag;
    }

    public void setEmcFlag(String emcFlag) {
        this.emcFlag = emcFlag;
    }

    public String getLabSpecimen() {
        return labSpecimen;
    }

    public void setLabSpecimen(String labSpecimen) {
        this.labSpecimen = labSpecimen;
    }

    public String getLabGroup() {
        return labGroup;
    }

    public void setLabGroup(String labGroup) {
        this.labGroup = labGroup;
    }

    public String getApplyNo() {
        return applyNo;
    }

    public void setApplyNo(String applyNo) {
        this.applyNo = applyNo;
    }

    public String getSubtblFlag() {
        return subtblFlag;
    }

    public void setSubtblFlag(String subtblFlag) {
        this.subtblFlag = subtblFlag;
    }

    public String getSubPackFlag() {
        return subPackFlag;
    }

    public void setSubPackFlag(String subPackFlag) {
        this.subPackFlag = subPackFlag;
    }

    public String getSubUseType() {
        return subUseType;
    }

    public void setSubUseType(String subUseType) {
        this.subUseType = subUseType;
    }

    public String getSubDayFlag() {
        return subDayFlag;
    }

    public void setSubDayFlag(String subDayFlag) {
        this.subDayFlag = subDayFlag;
    }

    public String getExtData1() {
        return extData1;
    }

    public void setExtData1(String extData1) {
        this.extData1 = extData1;
    }

    public String getExtData2() {
        return extData2;
    }

    public void setExtData2(String extData2) {
        this.extData2 = extData2;
    }

    public String getExtData3() {
        return extData3;
    }

    public void setExtData3(String extData3) {
        this.extData3 = extData3;
    }

    public String getExtData4() {
        return extData4;
    }

    public void setExtData4(String extData4) {
        this.extData4 = extData4;
    }

    public String getExtData5() {
        return extData5;
    }

    public void setExtData5(String extData5) {
        this.extData5 = extData5;
    }

    public String getExtData6() {
        return extData6;
    }

    public void setExtData6(String extData6) {
        this.extData6 = extData6;
    }

    public String getExtData7() {
        return extData7;
    }

    public void setExtData7(String extData7) {
        this.extData7 = extData7;
    }

    public String getExtData8() {
        return extData8;
    }

    public void setExtData8(String extData8) {
        this.extData8 = extData8;
    }

    public String getExtData9() {
        return extData9;
    }

    public void setExtData9(String extData9) {
        this.extData9 = extData9;
    }

    public String getExtData10() {
        return extData10;
    }

    public void setExtData10(String extData10) {
        this.extData10 = extData10;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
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

    public String getNeedConfirmFlag() {
        return needConfirmFlag;
    }

    public void setNeedConfirmFlag(String needConfirmFlag) {
        this.needConfirmFlag = needConfirmFlag;
    }

    public String getLabPart() {
        return labPart;
    }

    public void setLabPart(String labPart) {
        this.labPart = labPart;
    }

    public String getNurseOrderFlag() {
        return nurseOrderFlag;
    }

    public void setNurseOrderFlag(String nurseOrderFlag) {
        this.nurseOrderFlag = nurseOrderFlag;
    }

    public String getExecDays() {
        return execDays;
    }

    public void setExecDays(String execDays) {
        this.execDays = execDays;
    }
}