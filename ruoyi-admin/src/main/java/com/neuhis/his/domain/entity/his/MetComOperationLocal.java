package com.neuhis.his.domain.entity.his;

import java.util.Date;

public class MetComOperationLocal {
    private String sequenceNo;

    private String localName;

    private String icdCode;

    private String icdName;

    private String diseaseCode;

    private String spellCode;

    private String wbCode;

    private String standardIcdCode;

    private String validState;

    private Date startDate;

    private Date stopDate;

    private String operCode;

    private Date operDate;

    /**
    * 院内级别
    */
    private String localOpsLevel;

    /**
    * 国家四级，导入后更新成0和1
    */
    private String opsNationlevel;

    /**
    * 微创标识
    */
    private String isMiniinvasive;

    /**
    * 微创名称
    */
    private String isMiniinvasive2;

    /**
    * 附加码
    */
    private String fjm;

    /**
    * 手术类别
    */
    private String oprationAttribute;

    public String getSequenceNo() {
        return sequenceNo;
    }

    public void setSequenceNo(String sequenceNo) {
        this.sequenceNo = sequenceNo;
    }

    public String getLocalName() {
        return localName;
    }

    public void setLocalName(String localName) {
        this.localName = localName;
    }

    public String getIcdCode() {
        return icdCode;
    }

    public void setIcdCode(String icdCode) {
        this.icdCode = icdCode;
    }

    public String getIcdName() {
        return icdName;
    }

    public void setIcdName(String icdName) {
        this.icdName = icdName;
    }

    public String getDiseaseCode() {
        return diseaseCode;
    }

    public void setDiseaseCode(String diseaseCode) {
        this.diseaseCode = diseaseCode;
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

    public String getStandardIcdCode() {
        return standardIcdCode;
    }

    public void setStandardIcdCode(String standardIcdCode) {
        this.standardIcdCode = standardIcdCode;
    }

    public String getValidState() {
        return validState;
    }

    public void setValidState(String validState) {
        this.validState = validState;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getStopDate() {
        return stopDate;
    }

    public void setStopDate(Date stopDate) {
        this.stopDate = stopDate;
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

    public String getLocalOpsLevel() {
        return localOpsLevel;
    }

    public void setLocalOpsLevel(String localOpsLevel) {
        this.localOpsLevel = localOpsLevel;
    }

    public String getOpsNationlevel() {
        return opsNationlevel;
    }

    public void setOpsNationlevel(String opsNationlevel) {
        this.opsNationlevel = opsNationlevel;
    }

    public String getIsMiniinvasive() {
        return isMiniinvasive;
    }

    public void setIsMiniinvasive(String isMiniinvasive) {
        this.isMiniinvasive = isMiniinvasive;
    }

    public String getIsMiniinvasive2() {
        return isMiniinvasive2;
    }

    public void setIsMiniinvasive2(String isMiniinvasive2) {
        this.isMiniinvasive2 = isMiniinvasive2;
    }

    public String getFjm() {
        return fjm;
    }

    public void setFjm(String fjm) {
        this.fjm = fjm;
    }

    public String getOprationAttribute() {
        return oprationAttribute;
    }

    public void setOprationAttribute(String oprationAttribute) {
        this.oprationAttribute = oprationAttribute;
    }
}