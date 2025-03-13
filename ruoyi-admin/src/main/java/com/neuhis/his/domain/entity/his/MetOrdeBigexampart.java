package com.neuhis.his.domain.entity.his;

import java.util.Date;

/**
 * 申请单检查大部位
 */
public class MetOrdeBigexampart {
    /**
     * 大部位编码
     */
    private String bigExamPartId;

    /**
     * 大部位名称
     */
    private String bigExamPartName;

    /**
     * 序号
     */
    private Integer sortNo;

    /**
     * 申请单类型
     */
    private String applyTypeId;

    /**
     * 创建时间
     */
    private Date createDate;

    /**
     * 操作人
     */
    private String operCode;

    /**
     * 操作时间
     */
    private Date operDate;

    /**
     * 有效状态
     */
    private String validState;

    /**
     * 英文名
     */
    private String englishName;

    public String getBigExamPartId() {
        return bigExamPartId;
    }

    public void setBigExamPartId(String bigExamPartId) {
        this.bigExamPartId = bigExamPartId;
    }

    public String getBigExamPartName() {
        return bigExamPartName;
    }

    public void setBigExamPartName(String bigExamPartName) {
        this.bigExamPartName = bigExamPartName;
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

    public String getValidState() {
        return validState;
    }

    public void setValidState(String validState) {
        this.validState = validState;
    }

    public String getEnglishName() {
        return englishName;
    }

    public void setEnglishName(String englishName) {
        this.englishName = englishName;
    }
}