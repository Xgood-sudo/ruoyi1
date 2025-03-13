package com.neuhis.his.domain.entity.his;

import java.util.Date;

public class MetComIcd10 {
    private String sequenceNo;

    /**
     * icd10主诊断码
     */
    private String icdCode;

    /**
     * 医保中心代码
     */
    private String sicd;

    /**
     * 统计代码
     */
    private String statCode;

    /**
     * 拼音码
     */
    private String spellCode;

    /**
     * 五笔
     */
    private String wbCode;

    /**
     * 中文疾病名称
     */
    private String icdName;

    /**
     * 疾病名称1
     */
    private String icdName1;

    /**
     * 疾病名称2
     */
    private String icdName2;

    /**
     * 疾病死亡原因
     */
    private String dieReason;

    /**
     * 疾病分类码
     */
    private String diseaseCode;

    /**
     * 标准住院日
     */
    private Short standardDate;

    /**
     * 30种疾病标志 0 假 1 真
     */
    private String disease30Flag;

    /**
     * 传染病标志 0 假 1 真
     */
    private String infectFlag;

    /**
     * 肿瘤标志 0 假 1 真
     */
    private String cancerFlag;

    /**
     * 住院等级
     */
    private String inpGrade;

    /**
     * 有效性标志
     */
    private String validState;

    /**
     * 序号
     */
    private String sortId;

    /**
     * 操作员
     */
    private String operCode;

    /**
     * 操作时间
     */
    private Date operDate;

    /**
     * icd10 诊断码 星键互查
     */
    private String sicdCode;

    /**
     * 适用性别    A 适用于所有性别  M 只 适用于男性 F 只适用于女性
     */
    private String sextype;

    /**
     * 中医诊断
     */
    private String traditionalflag;

    private String isStandard;

    private String standardIcdCode;

    private String cureType;

    private String icdTypeNo;

    /**
     * 年龄限制(0.无1.有)
     */
    private String ageType;

    /**
     * 适用年龄范围(格式XX-XX)
     */
    private String ageRange;

    /**
     * 手术级别
     */
    private String opsLevel;

    /**
     * 是否是特异性编码。即非特异性编码原则上不应直接在临床使用
     */
    private String isSpecific;

    /**
     * 使用范围 ALL:使用于所有诊断填写 NOM 不适用做主诊断 ANOM 坚决不适用于主诊断
     */
    private String icdrange;

    public String getSequenceNo() {
        return sequenceNo;
    }

    public void setSequenceNo(String sequenceNo) {
        this.sequenceNo = sequenceNo;
    }

    public String getIcdCode() {
        return icdCode;
    }

    public void setIcdCode(String icdCode) {
        this.icdCode = icdCode;
    }

    public String getSicd() {
        return sicd;
    }

    public void setSicd(String sicd) {
        this.sicd = sicd;
    }

    public String getStatCode() {
        return statCode;
    }

    public void setStatCode(String statCode) {
        this.statCode = statCode;
    }

    public String getSpellCode() {
        return spellCode;
    }

    public void setSpellCode(String spellCode) {
        this.spellCode = spellCode;
    }

    public String getWbCode() {
        return wbCode;
    }

    public void setWbCode(String wbCode) {
        this.wbCode = wbCode;
    }

    public String getIcdName() {
        return icdName;
    }

    public void setIcdName(String icdName) {
        this.icdName = icdName;
    }

    public String getIcdName1() {
        return icdName1;
    }

    public void setIcdName1(String icdName1) {
        this.icdName1 = icdName1;
    }

    public String getIcdName2() {
        return icdName2;
    }

    public void setIcdName2(String icdName2) {
        this.icdName2 = icdName2;
    }

    public String getDieReason() {
        return dieReason;
    }

    public void setDieReason(String dieReason) {
        this.dieReason = dieReason;
    }

    public String getDiseaseCode() {
        return diseaseCode;
    }

    public void setDiseaseCode(String diseaseCode) {
        this.diseaseCode = diseaseCode;
    }

    public Short getStandardDate() {
        return standardDate;
    }

    public void setStandardDate(Short standardDate) {
        this.standardDate = standardDate;
    }

    public String getDisease30Flag() {
        return disease30Flag;
    }

    public void setDisease30Flag(String disease30Flag) {
        this.disease30Flag = disease30Flag;
    }

    public String getInfectFlag() {
        return infectFlag;
    }

    public void setInfectFlag(String infectFlag) {
        this.infectFlag = infectFlag;
    }

    public String getCancerFlag() {
        return cancerFlag;
    }

    public void setCancerFlag(String cancerFlag) {
        this.cancerFlag = cancerFlag;
    }

    public String getInpGrade() {
        return inpGrade;
    }

    public void setInpGrade(String inpGrade) {
        this.inpGrade = inpGrade;
    }

    public String getValidState() {
        return validState;
    }

    public void setValidState(String validState) {
        this.validState = validState;
    }

    public String getSortId() {
        return sortId;
    }

    public void setSortId(String sortId) {
        this.sortId = sortId;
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

    public String getSicdCode() {
        return sicdCode;
    }

    public void setSicdCode(String sicdCode) {
        this.sicdCode = sicdCode;
    }

    public String getSextype() {
        return sextype;
    }

    public void setSextype(String sextype) {
        this.sextype = sextype;
    }

    public String getTraditionalflag() {
        return traditionalflag;
    }

    public void setTraditionalflag(String traditionalflag) {
        this.traditionalflag = traditionalflag;
    }

    public String getIsStandard() {
        return isStandard;
    }

    public void setIsStandard(String isStandard) {
        this.isStandard = isStandard;
    }

    public String getStandardIcdCode() {
        return standardIcdCode;
    }

    public void setStandardIcdCode(String standardIcdCode) {
        this.standardIcdCode = standardIcdCode;
    }

    public String getCureType() {
        return cureType;
    }

    public void setCureType(String cureType) {
        this.cureType = cureType;
    }

    public String getIcdTypeNo() {
        return icdTypeNo;
    }

    public void setIcdTypeNo(String icdTypeNo) {
        this.icdTypeNo = icdTypeNo;
    }

    public String getAgeType() {
        return ageType;
    }

    public void setAgeType(String ageType) {
        this.ageType = ageType;
    }

    public String getAgeRange() {
        return ageRange;
    }

    public void setAgeRange(String ageRange) {
        this.ageRange = ageRange;
    }

    public String getOpsLevel() {
        return opsLevel;
    }

    public void setOpsLevel(String opsLevel) {
        this.opsLevel = opsLevel;
    }

    public String getIsSpecific() {
        return isSpecific;
    }

    public void setIsSpecific(String isSpecific) {
        this.isSpecific = isSpecific;
    }

    public String getIcdrange() {
        return icdrange;
    }

    public void setIcdrange(String icdrange) {
        this.icdrange = icdrange;
    }
}