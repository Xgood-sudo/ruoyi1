package com.neuhis.his.domain.entity.his;

import java.util.Date;

/**
 * 病历一体化数据明细表
 */
public class NsrNisRecordDetail {
    /**
    * 主键
    */
    private Long id;

    /**
    * 外键
    */
    private Long recordId;

    /**
    * 患者住院流水号
    */
    private String inpatientNo;

    /**
    * 记录时间
    */
    private Date recordTime;

    /**
    * 元素编码
    */
    private String code;

    /**
    * 元素值
    */
    private String value;

    /**
    * 序号，用于包含多条同类数据的场合（如入量出量）区分顺序
    */
    private Short seqNo;

    /**
    * 数据源  1:护理评估   2:体温单   3:护理记录    4:移动护理    5:其他
    */
    private Short dataSource;

    /**
    * 操作人ID
    */
    private String operCode;

    /**
    * 操作时间
    */
    private Date operTime;

    /**
    * 操作人姓名
    */
    private String operName;

    /**
    * 操作类型：1.体温单界面录入 2.体温单单次录入 3.体温单批量录入 4.护理记录界面录入 5.护理记录批量录入 6.护理评估录入 7.移动护理录入 8.ICU录入 9.空 10.血糖单批量录入
    */
    private Short operType;

    /**
    * Code编码的中文重命名
    */
    private String rName;

    /**
    * 显示到体温单标记
    */
    private Short showTemperature;

    /**
    * 显示到护理记录标记
    */
    private Short showNurseRecord;

    /**
    * 同NSR_NIS_RECORD的guid，当体温单存储的数据时自行生成Guid
    */
    private String guid;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public String getInpatientNo() {
        return inpatientNo;
    }

    public void setInpatientNo(String inpatientNo) {
        this.inpatientNo = inpatientNo;
    }

    public Date getRecordTime() {
        return recordTime;
    }

    public void setRecordTime(Date recordTime) {
        this.recordTime = recordTime;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Short getSeqNo() {
        return seqNo;
    }

    public void setSeqNo(Short seqNo) {
        this.seqNo = seqNo;
    }

    public Short getDataSource() {
        return dataSource;
    }

    public void setDataSource(Short dataSource) {
        this.dataSource = dataSource;
    }

    public String getOperCode() {
        return operCode;
    }

    public void setOperCode(String operCode) {
        this.operCode = operCode;
    }

    public Date getOperTime() {
        return operTime;
    }

    public void setOperTime(Date operTime) {
        this.operTime = operTime;
    }

    public String getOperName() {
        return operName;
    }

    public void setOperName(String operName) {
        this.operName = operName;
    }

    public Short getOperType() {
        return operType;
    }

    public void setOperType(Short operType) {
        this.operType = operType;
    }

    public String getrName() {
        return rName;
    }

    public void setrName(String rName) {
        this.rName = rName;
    }

    public Short getShowTemperature() {
        return showTemperature;
    }

    public void setShowTemperature(Short showTemperature) {
        this.showTemperature = showTemperature;
    }

    public Short getShowNurseRecord() {
        return showNurseRecord;
    }

    public void setShowNurseRecord(Short showNurseRecord) {
        this.showNurseRecord = showNurseRecord;
    }

    public String getGuid() {
        return guid;
    }

    public void setGuid(String guid) {
        this.guid = guid;
    }
}