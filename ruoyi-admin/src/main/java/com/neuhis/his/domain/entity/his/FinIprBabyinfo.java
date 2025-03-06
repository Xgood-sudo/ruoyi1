package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 婴儿住院主表
 */
public class FinIprBabyinfo {
    /**
    * 住院流水号
    */
    private String inpatientNo;

    /**
    * 发生序号
    */
    private Integer happenNo;

    /**
    * 姓名
    */
    private String name;

    /**
    * 性别
    */
    private String sexCode;

    /**
    * 生日
    */
    private Date birthday;

    /**
    * 身高
    */
    private BigDecimal height;

    /**
    * 体重
    */
    private BigDecimal weight;

    /**
    * 血型编码
    */
    private String bloodCode;

    /**
    * 入院日期
    */
    private Date inDate;

    /**
    * 出院日期(预约)
    */
    private Date prepayOutdate;

    /**
    * 操作员
    */
    private String operCode;

    /**
    * 操作日期
    */
    private Date operDate;

    /**
    * 取消标志
    */
    private String cancelFlag;

    /**
    * 婴儿住院流水号
    */
    private String babyInpatientNo;

    /**
    * 母亲住院流水号
    */
    private String motherInpatientNo;

    /**
    * 出生证编号
    */
    private String birthCertificateNo;

    /**
    * 健康状况 0--良好 1--一般 2--差
    */
    private String healthStatus;

    /**
    * 出生地点分类  0--医院 1--妇幼保健院 2--家庭 3--其他
    */
    private String placeType;

    /**
    * 签发日期
    */
    private Date issueDate;

    /**
    * 接生机构名称
    */
    private String facility;

    /**
    * 家庭住址
    */
    private String home;

    /**
    * 父亲姓名
    */
    private String fatherName;

    /**
    * 父亲年龄
    */
    private String fatherAge;

    /**
    * 父亲民族
    */
    private String fatherNation;

    /**
    * 父亲国籍
    */
    private String fatherNationality;

    /**
    * 父亲身份证号
    */
    private String fatherCardnNo;

    /**
    * 母亲姓名
    */
    private String motherName;

    /**
    * 母亲年龄
    */
    private String motherAge;

    /**
    * 母亲民族
    */
    private String motherNation;

    /**
    * 母亲国籍
    */
    private String motherNationality;

    /**
    * 母亲身份证号
    */
    private String motherCardNo;

    /**
    * 出生孕周
    */
    private String gestation;

    /**
    * 出生地点
    */
    private String birtPlace;

    /**
    * 出生证状态 1有效 2 作废
    */
    private String status;

    /**
    * 接生人
    */
    private String receiver;

    /**
    * 出生地
    */
    private String birthAddress;

    public String getInpatientNo() {
        return inpatientNo;
    }

    public void setInpatientNo(String inpatientNo) {
        this.inpatientNo = inpatientNo;
    }

    public Integer getHappenNo() {
        return happenNo;
    }

    public void setHappenNo(Integer happenNo) {
        this.happenNo = happenNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSexCode() {
        return sexCode;
    }

    public void setSexCode(String sexCode) {
        this.sexCode = sexCode;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public BigDecimal getHeight() {
        return height;
    }

    public void setHeight(BigDecimal height) {
        this.height = height;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public String getBloodCode() {
        return bloodCode;
    }

    public void setBloodCode(String bloodCode) {
        this.bloodCode = bloodCode;
    }

    public Date getInDate() {
        return inDate;
    }

    public void setInDate(Date inDate) {
        this.inDate = inDate;
    }

    public Date getPrepayOutdate() {
        return prepayOutdate;
    }

    public void setPrepayOutdate(Date prepayOutdate) {
        this.prepayOutdate = prepayOutdate;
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

    public String getCancelFlag() {
        return cancelFlag;
    }

    public void setCancelFlag(String cancelFlag) {
        this.cancelFlag = cancelFlag;
    }

    public String getBabyInpatientNo() {
        return babyInpatientNo;
    }

    public void setBabyInpatientNo(String babyInpatientNo) {
        this.babyInpatientNo = babyInpatientNo;
    }

    public String getMotherInpatientNo() {
        return motherInpatientNo;
    }

    public void setMotherInpatientNo(String motherInpatientNo) {
        this.motherInpatientNo = motherInpatientNo;
    }

    public String getBirthCertificateNo() {
        return birthCertificateNo;
    }

    public void setBirthCertificateNo(String birthCertificateNo) {
        this.birthCertificateNo = birthCertificateNo;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    public String getPlaceType() {
        return placeType;
    }

    public void setPlaceType(String placeType) {
        this.placeType = placeType;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public void setIssueDate(Date issueDate) {
        this.issueDate = issueDate;
    }

    public String getFacility() {
        return facility;
    }

    public void setFacility(String facility) {
        this.facility = facility;
    }

    public String getHome() {
        return home;
    }

    public void setHome(String home) {
        this.home = home;
    }

    public String getFatherName() {
        return fatherName;
    }

    public void setFatherName(String fatherName) {
        this.fatherName = fatherName;
    }

    public String getFatherAge() {
        return fatherAge;
    }

    public void setFatherAge(String fatherAge) {
        this.fatherAge = fatherAge;
    }

    public String getFatherNation() {
        return fatherNation;
    }

    public void setFatherNation(String fatherNation) {
        this.fatherNation = fatherNation;
    }

    public String getFatherNationality() {
        return fatherNationality;
    }

    public void setFatherNationality(String fatherNationality) {
        this.fatherNationality = fatherNationality;
    }

    public String getFatherCardnNo() {
        return fatherCardnNo;
    }

    public void setFatherCardnNo(String fatherCardnNo) {
        this.fatherCardnNo = fatherCardnNo;
    }

    public String getMotherName() {
        return motherName;
    }

    public void setMotherName(String motherName) {
        this.motherName = motherName;
    }

    public String getMotherAge() {
        return motherAge;
    }

    public void setMotherAge(String motherAge) {
        this.motherAge = motherAge;
    }

    public String getMotherNation() {
        return motherNation;
    }

    public void setMotherNation(String motherNation) {
        this.motherNation = motherNation;
    }

    public String getMotherNationality() {
        return motherNationality;
    }

    public void setMotherNationality(String motherNationality) {
        this.motherNationality = motherNationality;
    }

    public String getMotherCardNo() {
        return motherCardNo;
    }

    public void setMotherCardNo(String motherCardNo) {
        this.motherCardNo = motherCardNo;
    }

    public String getGestation() {
        return gestation;
    }

    public void setGestation(String gestation) {
        this.gestation = gestation;
    }

    public String getBirtPlace() {
        return birtPlace;
    }

    public void setBirtPlace(String birtPlace) {
        this.birtPlace = birtPlace;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getReceiver() {
        return receiver;
    }

    public void setReceiver(String receiver) {
        this.receiver = receiver;
    }

    public String getBirthAddress() {
        return birthAddress;
    }

    public void setBirthAddress(String birthAddress) {
        this.birthAddress = birthAddress;
    }
}