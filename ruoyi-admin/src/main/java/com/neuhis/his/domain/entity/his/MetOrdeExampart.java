package com.neuhis.his.domain.entity.his;

import java.util.Date;

/**
 * 申请单检查部位
 */
public class MetOrdeExampart {
    /**
     * 检查部位
     */
    private String examPartId;

    /**
     * 检查部位名称
     */
    private String examPartName;

    /**
     * 检查部位序号
     */
    private Integer sortNo;

    /**
     * 申请单类型
     */
    private String applyTypeId;

    /**
     * 大部位编码
     */
    private String bigExamPartId;

    /**
     * 有效状态
     */
    private String validState;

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
     * 拼音码
     */
    private String spellCode;

    /**
     * 五笔码
     */
    private String wbCode;

    /**
     * 英文名
     */
    private String englishName;

    public String getExamPartId() {
        return examPartId;
    }

    public void setExamPartId(String examPartId) {
        this.examPartId = examPartId;
    }

    public String getExamPartName() {
        return examPartName;
    }

    public void setExamPartName(String examPartName) {
        this.examPartName = examPartName;
    }

    public Integer getSortNo() {
        return sortNo;
    }

    public void setSortNo(Integer sortNo) {
        this.sortNo = sortNo;
    }

    public String getApplyTypeId() {
        return applyTypeId;
    }

    public void setApplyTypeId(String applyTypeId) {
        this.applyTypeId = applyTypeId;
    }

    public String getBigExamPartId() {
        return bigExamPartId;
    }

    public void setBigExamPartId(String bigExamPartId) {
        this.bigExamPartId = bigExamPartId;
    }

    public String getValidState() {
        return validState;
    }

    public void setValidState(String validState) {
        this.validState = validState;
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

    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }
}