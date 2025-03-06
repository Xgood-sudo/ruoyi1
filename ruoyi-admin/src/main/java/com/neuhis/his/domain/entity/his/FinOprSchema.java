package com.neuhis.his.domain.entity.his;

import java.util.Date;

/**
 * 医师出诊表
 */
public class FinOprSchema {
    /**
    * 序号
    */
    private String id;

    /**
    * 排班类型，0科室/1医生
    */
    private String schemaType;

    /**
    * 看诊日期
    */
    private Date seeDate;

    /**
    * 星期
    */
    private String week;

    /**
    * 午别
    */
    private String noonCode;

    /**
    * 开始时间
    */
    private Date beginTime;

    /**
    * 结束时间
    */
    private Date endTime;

    /**
    * 科室代号
    */
    private String deptCode;

    /**
    * 科室名称
    */
    private String deptName;

    /**
    * 医师代号,当为科室排班时,值为None
    */
    private String doctCode;

    /**
    * 医生姓名
    */
    private String doctName;

    /**
    * 1在职/2返聘
    */
    private String doctType;

    /**
    * 来人挂号限额
    */
    private Integer regLmt;

    /**
    * 挂号已挂
    */
    private Integer reged;

    /**
    * 来电挂号限额
    */
    private Integer telLmt;

    /**
    * 来电已挂
    */
    private Integer telReged;

    /**
    * 来电已预约
    */
    private Integer telReging;

    /**
    * 特诊挂号限额
    */
    private Integer speLmt;

    /**
    * 特诊已挂
    */
    private Integer speReged;

    /**
    * 1正常/0停诊
    */
    private String validFlag;

    /**
    * 1加号/0否
    */
    private String appendFlag;

    /**
    * 停诊原因
    */
    private String reasonNo;

    /**
    * 停诊原因名称
    */
    private String reasonName;

    /**
    * 停止人
    */
    private String stopOpcd;

    /**
    * 停止时间
    */
    private Date stopDate;

    /**
    * 备注
    */
    private String remark;

    /**
    * 操作员
    */
    private String operCode;

    /**
    * 最近改动日期
    */
    private Date operDate;

    private Integer orderNo;

    /**
    * 挂号级别代码
    */
    private String reglevlCode;

    /**
    * 挂号级别name
    */
    private String reglevlName;

    /**
    * 专病门诊名称
    */
    private String specialPatientName;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSchemaType() {
        return schemaType;
    }

    public void setSchemaType(String schemaType) {
        this.schemaType = schemaType;
    }

    public Date getSeeDate() {
        return seeDate;
    }

    public void setSeeDate(Date seeDate) {
        this.seeDate = seeDate;
    }

    public String getWeek() {
        return week;
    }

    public void setWeek(String week) {
        this.week = week;
    }

    public String getNoonCode() {
        return noonCode;
    }

    public void setNoonCode(String noonCode) {
        this.noonCode = noonCode;
    }

    public Date getBeginTime() {
        return beginTime;
    }

    public void setBeginTime(Date beginTime) {
        this.beginTime = beginTime;
    }

    public Date getEndTime() {
        return endTime;
    }

    public void setEndTime(Date endTime) {
        this.endTime = endTime;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDoctCode() {
        return doctCode;
    }

    public void setDoctCode(String doctCode) {
        this.doctCode = doctCode;
    }

    public String getDoctName() {
        return doctName;
    }

    public void setDoctName(String doctName) {
        this.doctName = doctName;
    }

    public String getDoctType() {
        return doctType;
    }

    public void setDoctType(String doctType) {
        this.doctType = doctType;
    }

    public Integer getRegLmt() {
        return regLmt;
    }

    public void setRegLmt(Integer regLmt) {
        this.regLmt = regLmt;
    }

    public Integer getReged() {
        return reged;
    }

    public void setReged(Integer reged) {
        this.reged = reged;
    }

    public Integer getTelLmt() {
        return telLmt;
    }

    public void setTelLmt(Integer telLmt) {
        this.telLmt = telLmt;
    }

    public Integer getTelReged() {
        return telReged;
    }

    public void setTelReged(Integer telReged) {
        this.telReged = telReged;
    }

    public Integer getTelReging() {
        return telReging;
    }

    public void setTelReging(Integer telReging) {
        this.telReging = telReging;
    }

    public Integer getSpeLmt() {
        return speLmt;
    }

    public void setSpeLmt(Integer speLmt) {
        this.speLmt = speLmt;
    }

    public Integer getSpeReged() {
        return speReged;
    }

    public void setSpeReged(Integer speReged) {
        this.speReged = speReged;
    }

    public String getValidFlag() {
        return validFlag;
    }

    public void setValidFlag(String validFlag) {
        this.validFlag = validFlag;
    }

    public String getAppendFlag() {
        return appendFlag;
    }

    public void setAppendFlag(String appendFlag) {
        this.appendFlag = appendFlag;
    }

    public String getReasonNo() {
        return reasonNo;
    }

    public void setReasonNo(String reasonNo) {
        this.reasonNo = reasonNo;
    }

    public String getReasonName() {
        return reasonName;
    }

    public void setReasonName(String reasonName) {
        this.reasonName = reasonName;
    }

    public String getStopOpcd() {
        return stopOpcd;
    }

    public void setStopOpcd(String stopOpcd) {
        this.stopOpcd = stopOpcd;
    }

    public Date getStopDate() {
        return stopDate;
    }

    public void setStopDate(Date stopDate) {
        this.stopDate = stopDate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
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

    public Integer getOrderNo() {
        return orderNo;
    }

    public void setOrderNo(Integer orderNo) {
        this.orderNo = orderNo;
    }

    public String getReglevlCode() {
        return reglevlCode;
    }

    public void setReglevlCode(String reglevlCode) {
        this.reglevlCode = reglevlCode;
    }

    public String getReglevlName() {
        return reglevlName;
    }

    public void setReglevlName(String reglevlName) {
        this.reglevlName = reglevlName;
    }

    public String getSpecialPatientName() {
        return specialPatientName;
    }

    public void setSpecialPatientName(String specialPatientName) {
        this.specialPatientName = specialPatientName;
    }
}