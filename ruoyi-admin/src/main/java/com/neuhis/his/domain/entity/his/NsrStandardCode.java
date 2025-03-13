package com.neuhis.his.domain.entity.his;

/**
 * Nis病历一体化编码
 */
public class NsrStandardCode {
    /**
    * 一体化编码Code
    */
    private String ncode;

    /**
    * 流水ID
    */
    private Long id;

    /**
    * 一体化编码Name
    */
    private String ncodeName;

    /**
    * 数据类型（0：文本；1：数字；2：时间）
    */
    private Short dataType;

    /**
    * 父级编码Id
    */
    private Long parentNcodeId;

    /**
    * 字段描述
    */
    private String ncodeDescription;

    /**
    * 最小值
    */
    private String minValue;

    /**
    * 最大值
    */
    private String maxValue;

    /**
    * 应用范围（0：全部；1：体温单；2：护理记录；3：评估；4：移动）
    */
    private Short ncodeScope;

    /**
    * 是否有效（0：无效，1：有效）
    */
    private Short isValid;

    /**
    * Nis评估项目Id对照
    */
    private String assessmentItemId;

    /**
    * 警告最小值
    */
    private String warningMinValue;

    /**
    * 警告最大值
    */
    private String warningMaxValue;

    public String getNcode() {
        return ncode;
    }

    public void setNcode(String ncode) {
        this.ncode = ncode;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNcodeName() {
        return ncodeName;
    }

    public void setNcodeName(String ncodeName) {
        this.ncodeName = ncodeName;
    }

    public Short getDataType() {
        return dataType;
    }

    public void setDataType(Short dataType) {
        this.dataType = dataType;
    }

    public Long getParentNcodeId() {
        return parentNcodeId;
    }

    public void setParentNcodeId(Long parentNcodeId) {
        this.parentNcodeId = parentNcodeId;
    }

    public String getNcodeDescription() {
        return ncodeDescription;
    }

    public void setNcodeDescription(String ncodeDescription) {
        this.ncodeDescription = ncodeDescription;
    }

    public String getMinValue() {
        return minValue;
    }

    public void setMinValue(String minValue) {
        this.minValue = minValue;
    }

    public String getMaxValue() {
        return maxValue;
    }

    public void setMaxValue(String maxValue) {
        this.maxValue = maxValue;
    }

    public Short getNcodeScope() {
        return ncodeScope;
    }

    public void setNcodeScope(Short ncodeScope) {
        this.ncodeScope = ncodeScope;
    }

    public Short getIsValid() {
        return isValid;
    }

    public void setIsValid(Short isValid) {
        this.isValid = isValid;
    }

    public String getAssessmentItemId() {
        return assessmentItemId;
    }

    public void setAssessmentItemId(String assessmentItemId) {
        this.assessmentItemId = assessmentItemId;
    }

    public String getWarningMinValue() {
        return warningMinValue;
    }

    public void setWarningMinValue(String warningMinValue) {
        this.warningMinValue = warningMinValue;
    }

    public String getWarningMaxValue() {
        return warningMaxValue;
    }

    public void setWarningMaxValue(String warningMaxValue) {
        this.warningMaxValue = warningMaxValue;
    }
}