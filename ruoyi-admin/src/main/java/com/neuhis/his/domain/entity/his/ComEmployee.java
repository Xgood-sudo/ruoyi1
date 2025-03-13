package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 员工代码表
    */
public class ComEmployee {
    /**
    * 员工代码
    */
    private String emplCode;

    /**
    * 工资号
    */
    private String salaryId;

    /**
    * 员工姓名
    */
    private String emplName;

    /**
    * 拼音码
    */
    private String spellCode;

    /**
    * 五笔
    */
    private String wbCode;

    /**
    * 性别
    */
    private String sexCode;

    /**
    * 出生日期
    */
    private Date birthday;

    /**
    * 职务代号
    */
    private String posiCode;

    /**
    * 职级代号
    */
    private String levlCode;

    /**
    * 学历
    */
    private String educationCode;

    /**
    * 身份证号
    */
    private String idenno;

    /**
    * 所属科室号
    */
    private String deptCode;

    /**
    * 所属护理站
    */
    private String nurseCellCode;

    /**
    * 人员类型
    */
    private String emplType;

    /**
    * 是否专家
    */
    private String expertFlag;

    /**
    * 是否有修改票据权限 1允许 0不允许
    */
    private String modifyFlag;

    /**
    * 不挂号就收费权限 0 不允许 1允许
    */
    private String noregfeeFlag;

    /**
    * 有效性标志 1 有效 0 停用 2 废弃
    */
    private String validState;

    /**
    * 顺序号
    */
    private BigDecimal sortId;

    /**
    * 扩展标志
    */
    private String extFlag;

    /**
    * 扩展标志1
    */
    private String ext1Flag;

    /**
    * 操作员
    */
    private String operCode;

    /**
    * 操作时间
    */
    private Date operDate;

    /**
    * 自定义码
    */
    private String userCode;

    /**
    * 民族代码
    */
    private String nationCode;

    /**
    * 政治面貌
    */
    private String polityVisage;

    /**
    * 健康状况
    */
    private String healthStatus;

    /**
    * 婚姻状况(0未婚、1已婚、2离异、3丧偶)
    */
    private String marreidStatus;

    /**
    * 职工类型 0合同工 1临时工
    */
    private String workType;

    /**
    * 职工状态
    */
    private String emplStatus;

    /**
    * 参工日期
    */
    private Date startworkDate;

    /**
    * 离退日期
    */
    private Date quitDate;

    /**
    * 家庭住址
    */
    private String homeAddress;

    /**
    * 籍贯
    */
    private String district;

    /**
    * 国籍
    */
    private String nationality;

    /**
    * 联系电话
    */
    private String relationTel;

    /**
    * 医生章号
    */
    private String doctorBadge;

    /**
    * 毕业时间
    */
    private Date graduateDate;

    /**
    * 毕业学校
    */
    private String graduateSchool;

    /**
    * 专业
    */
    private String speciality;

    /**
    * 学校类型
    */
    private String schoolType;

    /**
    * 第一外语
    */
    private String firForeignLang;

    /**
    * 第一外语级别
    */
    private String firForeignLangLevel;

    /**
    * 第二外语
    */
    private String secForeignLang;

    /**
    * 第二外语级别
    */
    private String secForeignLangLevel;

    /**
    * 签订合同时间
    */
    private Date satrtBragDate;

    /**
    * 合同到期时间
    */
    private Date endBragDate;

    /**
    * 本院工作时间
    */
    private Date localWorkDate;

    /**
    * 备注
    */
    private String remark;

    /**
    * 照片
    */
    private byte[] picture;

    /**
    * 合同类型 0在编 1城镇合同 2农民工合同
    */
    private String bargainType;

    /**
    * 职务开始时间
    */
    private Date positionBegintime;

    /**
    * 职称开始时间
    */
    private Date levelBegintime;

    private Date validDate;

    /**
    * 医生职称
    */
    private String doctType;

    /**
    * 电子邮件
    */
    private String email;

    /**
    * 文字介绍
    */
    private String wordIntroduce;

    /**
    * 专长
    */
    private String specialSkill;

    /**
    * 门诊时间
    */
    private String seeTime;

    /**
    * 是否中行  4:交行东
    */
    private String emplLb;

    private Date createDate;

    /**
    * 人员类别
    */
    private String personnelType;

    /**
    * 身份分类
    */
    private String personnelIdentity;

    /**
    * 执业证编码
    */
    private String licenseCode;

    /**
    * 年级
    */
    private String grade;

    /**
    * 专业
    */
    private String prefessional;

    /**
    * 是否具有职业资格
    */
    private String proquality;

    private String jobType;

    private String groupId;

    private String qualificatecertificateid;

    private String specialability;

    private String emplEname;

    private String foreginEmplFlag;

    /**
    * 国家医保编码
    */
    private String gbCode;

    private String webchatId;

    private String gradName;

    private String homeAddr;

    private String jobtitleTime;

    private String emplDesc;

    /**
    * 医生所属亚专科编码
    */
    private String subspecialtyCode;

    /**
    * 医生所属亚专科名称
    */
    private String subspecialtyName;

    /**
    * 是否虚拟职工
    */
    private String isvirtual;

    public String getEmplCode() {
        return emplCode;
    }

    public void setEmplCode(String emplCode) {
        this.emplCode = emplCode;
    }

    public String getSalaryId() {
        return salaryId;
    }

    public void setSalaryId(String salaryId) {
        this.salaryId = salaryId;
    }

    public String getEmplName() {
        return emplName;
    }

    public void setEmplName(String emplName) {
        this.emplName = emplName;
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

    public String getPosiCode() {
        return posiCode;
    }

    public void setPosiCode(String posiCode) {
        this.posiCode = posiCode;
    }

    public String getLevlCode() {
        return levlCode;
    }

    public void setLevlCode(String levlCode) {
        this.levlCode = levlCode;
    }

    public String getEducationCode() {
        return educationCode;
    }

    public void setEducationCode(String educationCode) {
        this.educationCode = educationCode;
    }

    public String getIdenno() {
        return idenno;
    }

    public void setIdenno(String idenno) {
        this.idenno = idenno;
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

    public String getEmplType() {
        return emplType;
    }

    public void setEmplType(String emplType) {
        this.emplType = emplType;
    }

    public String getExpertFlag() {
        return expertFlag;
    }

    public void setExpertFlag(String expertFlag) {
        this.expertFlag = expertFlag;
    }

    public String getModifyFlag() {
        return modifyFlag;
    }

    public void setModifyFlag(String modifyFlag) {
        this.modifyFlag = modifyFlag;
    }

    public String getNoregfeeFlag() {
        return noregfeeFlag;
    }

    public void setNoregfeeFlag(String noregfeeFlag) {
        this.noregfeeFlag = noregfeeFlag;
    }

    public String getValidState() {
        return validState;
    }

    public void setValidState(String validState) {
        this.validState = validState;
    }

    public BigDecimal getSortId() {
        return sortId;
    }

    public void setSortId(BigDecimal sortId) {
        this.sortId = sortId;
    }

    public String getExtFlag() {
        return extFlag;
    }

    public void setExtFlag(String extFlag) {
        this.extFlag = extFlag;
    }

    public String getExt1Flag() {
        return ext1Flag;
    }

    public void setExt1Flag(String ext1Flag) {
        this.ext1Flag = ext1Flag;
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

    public String getUserCode() {
        return userCode;
    }

    public void setUserCode(String userCode) {
        this.userCode = userCode;
    }

    public String getNationCode() {
        return nationCode;
    }

    public void setNationCode(String nationCode) {
        this.nationCode = nationCode;
    }

    public String getPolityVisage() {
        return polityVisage;
    }

    public void setPolityVisage(String polityVisage) {
        this.polityVisage = polityVisage;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    public String getMarreidStatus() {
        return marreidStatus;
    }

    public void setMarreidStatus(String marreidStatus) {
        this.marreidStatus = marreidStatus;
    }

    public String getWorkType() {
        return workType;
    }

    public void setWorkType(String workType) {
        this.workType = workType;
    }

    public String getEmplStatus() {
        return emplStatus;
    }

    public void setEmplStatus(String emplStatus) {
        this.emplStatus = emplStatus;
    }

    public Date getStartworkDate() {
        return startworkDate;
    }

    public void setStartworkDate(Date startworkDate) {
        this.startworkDate = startworkDate;
    }

    public Date getQuitDate() {
        return quitDate;
    }

    public void setQuitDate(Date quitDate) {
        this.quitDate = quitDate;
    }

    public String getHomeAddress() {
        return homeAddress;
    }

    public void setHomeAddress(String homeAddress) {
        this.homeAddress = homeAddress;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getRelationTel() {
        return relationTel;
    }

    public void setRelationTel(String relationTel) {
        this.relationTel = relationTel;
    }

    public String getDoctorBadge() {
        return doctorBadge;
    }

    public void setDoctorBadge(String doctorBadge) {
        this.doctorBadge = doctorBadge;
    }

    public Date getGraduateDate() {
        return graduateDate;
    }

    public void setGraduateDate(Date graduateDate) {
        this.graduateDate = graduateDate;
    }

    public String getGraduateSchool() {
        return graduateSchool;
    }

    public void setGraduateSchool(String graduateSchool) {
        this.graduateSchool = graduateSchool;
    }

    public String getSpeciality() {
        return speciality;
    }

    public void setSpeciality(String speciality) {
        this.speciality = speciality;
    }

    public String getSchoolType() {
        return schoolType;
    }

    public void setSchoolType(String schoolType) {
        this.schoolType = schoolType;
    }

    public String getFirForeignLang() {
        return firForeignLang;
    }

    public void setFirForeignLang(String firForeignLang) {
        this.firForeignLang = firForeignLang;
    }

    public String getFirForeignLangLevel() {
        return firForeignLangLevel;
    }

    public void setFirForeignLangLevel(String firForeignLangLevel) {
        this.firForeignLangLevel = firForeignLangLevel;
    }

    public String getSecForeignLang() {
        return secForeignLang;
    }

    public void setSecForeignLang(String secForeignLang) {
        this.secForeignLang = secForeignLang;
    }

    public String getSecForeignLangLevel() {
        return secForeignLangLevel;
    }

    public void setSecForeignLangLevel(String secForeignLangLevel) {
        this.secForeignLangLevel = secForeignLangLevel;
    }

    public Date getSatrtBragDate() {
        return satrtBragDate;
    }

    public void setSatrtBragDate(Date satrtBragDate) {
        this.satrtBragDate = satrtBragDate;
    }

    public Date getEndBragDate() {
        return endBragDate;
    }

    public void setEndBragDate(Date endBragDate) {
        this.endBragDate = endBragDate;
    }

    public Date getLocalWorkDate() {
        return localWorkDate;
    }

    public void setLocalWorkDate(Date localWorkDate) {
        this.localWorkDate = localWorkDate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public byte[] getPicture() {
        return picture;
    }

    public void setPicture(byte[] picture) {
        this.picture = picture;
    }

    public String getBargainType() {
        return bargainType;
    }

    public void setBargainType(String bargainType) {
        this.bargainType = bargainType;
    }

    public Date getPositionBegintime() {
        return positionBegintime;
    }

    public void setPositionBegintime(Date positionBegintime) {
        this.positionBegintime = positionBegintime;
    }

    public Date getLevelBegintime() {
        return levelBegintime;
    }

    public void setLevelBegintime(Date levelBegintime) {
        this.levelBegintime = levelBegintime;
    }

    public Date getValidDate() {
        return validDate;
    }

    public void setValidDate(Date validDate) {
        this.validDate = validDate;
    }

    public String getDoctType() {
        return doctType;
    }

    public void setDoctType(String doctType) {
        this.doctType = doctType;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWordIntroduce() {
        return wordIntroduce;
    }

    public void setWordIntroduce(String wordIntroduce) {
        this.wordIntroduce = wordIntroduce;
    }

    public String getSpecialSkill() {
        return specialSkill;
    }

    public void setSpecialSkill(String specialSkill) {
        this.specialSkill = specialSkill;
    }

    public String getSeeTime() {
        return seeTime;
    }

    public void setSeeTime(String seeTime) {
        this.seeTime = seeTime;
    }

    public String getEmplLb() {
        return emplLb;
    }

    public void setEmplLb(String emplLb) {
        this.emplLb = emplLb;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public String getPersonnelType() {
        return personnelType;
    }

    public void setPersonnelType(String personnelType) {
        this.personnelType = personnelType;
    }

    public String getPersonnelIdentity() {
        return personnelIdentity;
    }

    public void setPersonnelIdentity(String personnelIdentity) {
        this.personnelIdentity = personnelIdentity;
    }

    public String getLicenseCode() {
        return licenseCode;
    }

    public void setLicenseCode(String licenseCode) {
        this.licenseCode = licenseCode;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getPrefessional() {
        return prefessional;
    }

    public void setPrefessional(String prefessional) {
        this.prefessional = prefessional;
    }

    public String getProquality() {
        return proquality;
    }

    public void setProquality(String proquality) {
        this.proquality = proquality;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public String getGroupId() {
        return groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getQualificatecertificateid() {
        return qualificatecertificateid;
    }

    public void setQualificatecertificateid(String qualificatecertificateid) {
        this.qualificatecertificateid = qualificatecertificateid;
    }

    public String getSpecialability() {
        return specialability;
    }

    public void setSpecialability(String specialability) {
        this.specialability = specialability;
    }

    public String getEmplEname() {
        return emplEname;
    }

    public void setEmplEname(String emplEname) {
        this.emplEname = emplEname;
    }

    public String getForeginEmplFlag() {
        return foreginEmplFlag;
    }

    public void setForeginEmplFlag(String foreginEmplFlag) {
        this.foreginEmplFlag = foreginEmplFlag;
    }

    public String getGbCode() {
        return gbCode;
    }

    public void setGbCode(String gbCode) {
        this.gbCode = gbCode;
    }

    public String getWebchatId() {
        return webchatId;
    }

    public void setWebchatId(String webchatId) {
        this.webchatId = webchatId;
    }

    public String getGradName() {
        return gradName;
    }

    public void setGradName(String gradName) {
        this.gradName = gradName;
    }

    public String getHomeAddr() {
        return homeAddr;
    }

    public void setHomeAddr(String homeAddr) {
        this.homeAddr = homeAddr;
    }

    public String getJobtitleTime() {
        return jobtitleTime;
    }

    public void setJobtitleTime(String jobtitleTime) {
        this.jobtitleTime = jobtitleTime;
    }

    public String getEmplDesc() {
        return emplDesc;
    }

    public void setEmplDesc(String emplDesc) {
        this.emplDesc = emplDesc;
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

    public String getIsvirtual() {
        return isvirtual;
    }

    public void setIsvirtual(String isvirtual) {
        this.isvirtual = isvirtual;
    }
}