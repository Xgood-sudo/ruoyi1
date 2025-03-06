package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 病案首页主表
    */
public class MetMrsBase {
    /**
    * 住院流水号
    */
    private String inpatientNo;

    /**
    * 住院号
    */
    private String patientNo;

    /**
    * 住院次数
    */
    private Short inTimes;

    /**
    * 门诊号
    */
    private String cardNo;

    /**
    * 医疗付费方式:1.城镇职工基本医疗保险  2.城镇居民基本医疗保险  3.新型农村合作医疗  4.贫困救助  5.商业医疗保险  6.全公费  7.全自费  8.其他社会保险  9.其他
    */
    private String medicalPaymentType;

    /**
    * 合同单位代码
    */
    private String pactCode;

    /**
    * 健康卡号
    */
    private String healthCardNo;

    /**
    * 病案号
    */
    private String recordNo;

    /**
    * 病案状态:1.未提交  2.已提交  3.整理  4.打回  5.编码　6.归档  7.解封
    */
    private String recordStatus;

    /**
    * 姓名
    */
    private String name;

    /**
    * 性别:1.男 2.女
    */
    private String sexCode;

    /**
    * 出生日期
    */
    private Date birthday;

    /**
    * 年龄(大于一周岁):整数部分
    */
    private Short age;

    /**
    * 年龄(小于一周岁):如5.15,表示5月又15天
    */
    private BigDecimal age2;

    /**
    * 新生儿出生体重(单位:克)
    */
    private Integer babyBornWeight;

    /**
    * 新生儿入院体重(单位:克)
    */
    private Integer babyInWeight;

    /**
    * 国籍
    */
    private String countryCode;

    /**
    * 民族
    */
    private String nationCode;

    /**
    * 出生地(省)
    */
    private String birthProvince;

    /**
    * 出生地(市)
    */
    private String birthCity;

    /**
    * 出生地(县)
    */
    private String birthCounty;

    /**
    * 出生地(其他部分)
    */
    private String birthOther;

    /**
    * 籍贯(省)
    */
    private String nativeProvince;

    /**
    * 籍贯(市)
    */
    private String nativeCity;

    /**
    * 籍贯(其他部分)
    */
    private String nativeOther;

    /**
    * 身份证号
    */
    private String idCard;

    /**
    * 职业:11.国家公务员 13.专业技术人员 17.职员 21.企业管理人员 24.工人 27.农民 31.学生 37.现役军人 51.自由职业者 54.个体经营者 70.无业人员 80.退(离)休人员 90.其他
    */
    private String occupationCode;

    /**
    * 婚姻:1.未婚 2.已婚 3.丧偶 4.离婚 9.其他
    */
    private String marriage;

    /**
    * 现住址(省)
    */
    private String presentProvince;

    /**
    * 现住址(市)
    */
    private String presentCity;

    /**
    * 现住址(县)
    */
    private String presentCounty;

    /**
    * 现住址(其他部分)
    */
    private String presentOther;

    /**
    * 现住址电话
    */
    private String presentTel;

    /**
    * 现住址邮编
    */
    private String presentPostcode;

    /**
    * 户口地址(省)
    */
    private String permanentProvince;

    /**
    * 户口地址(市)
    */
    private String permanentCity;

    /**
    * 户口地址(县)
    */
    private String permanentCounty;

    /**
    * 户口地址(其他部分)
    */
    private String permanentOther;

    /**
    * 户口地址邮编
    */
    private String permanentPostcode;

    /**
    * 工作单位及地址
    */
    private String workAddress;

    /**
    * 单位电话
    */
    private String workTel;

    /**
    * 单位邮编
    */
    private String workPostcode;

    /**
    * 联系人姓名
    */
    private String contactName;

    /**
    * 联系人与患者关系编码:1.配偶 2.子 3.女 4.孙子、孙女或外孙子、外孙女 5.父母 6.祖父母或外祖父母 7.兄、弟、姐、妹 9.其他
    */
    private String relationshipCode;

    /**
    * 联系人与患者具体关系:如:姐姐
    */
    private String relationshipSpecific;

    /**
    * 联系人地址
    */
    private String contactAddress;

    /**
    * 联系人电话
    */
    private String contactTel;

    /**
    * 入院途径:1.急诊  2.门诊  3.其他医疗机构转入  9.其他
    */
    private String inType;

    /**
    * 治疗类别:1.中医(1.1 中医 1.2 民族医)  2.中西医  3.西医
    */
    private String cureType;

    /**
    * 入院时间
    */
    private Date inTime;

    /**
    * 入院科室编码
    */
    private String inDeptCode;

    /**
    * 入院病房号
    */
    private String inDeptRoomnumber;

    /**
    * 转科科室编码
    */
    private String transferDeptCode;

    /**
    * 转科日期
    */
    private Date transferDate;

    /**
    * 转科科室编码2
    */
    private String transferDeptCode2;

    /**
    * 转科日期2
    */
    private Date transferDate2;

    /**
    * 转科科室编码3
    */
    private String transferDeptCode3;

    /**
    * 转科日期3
    */
    private Date transferDate3;

    /**
    * 出院时间
    */
    private Date outTime;

    /**
    * 出院科室编码
    */
    private String outDeptCode;

    /**
    * 出院病房号
    */
    private String outDeptRoomnumber;

    /**
    * 实际住院天数
    */
    private Integer inDays;

    /**
    * 中医门诊诊断编码
    */
    private String cmClinicDiagCode;

    /**
    * 中医门诊诊断名称
    */
    private String cmClinicDiagName;

    /**
    * 中医门诊诊断编码(编码后)
    */
    private String cmClinicDiagCode2;

    /**
    * 中医门诊诊断名称(编码后)
    */
    private String cmClinicDiagName2;

    /**
    * 门诊诊断编码
    */
    private String clinicDiagCode;

    /**
    * 门诊诊断名称
    */
    private String clinicDiagName;

    /**
    * 门诊诊断编码(编码后)
    */
    private String clinicDiagCode2;

    /**
    * 门诊诊断名称(编码后)
    */
    private String clinicDiagName2;

    /**
    * 实施临床路径:1.中医  2.西医  3.否
    */
    private String clinicalPath;

    /**
    * 使用医疗机构中药制剂:1.是  2.否
    */
    private String cmpFlag;

    /**
    * 使用中医诊疗设备:1.是  2.否
    */
    private String diagEquFlag;

    /**
    * 使用中医诊疗技术:1.是  2.否
    */
    private String diagTecFlag;

    /**
    * 辨证施护:1.是  2.否
    */
    private String diffNursingFlag;

    /**
    * 主病编码
    */
    private String mainDiseaseCode;

    /**
    * 主病名称
    */
    private String mainDiseaseName;

    /**
    * 主病编码(编码后)
    */
    private String mainDiseaseCode2;

    /**
    * 主病名称(编码后)
    */
    private String mainDiseaseName2;

    /**
    * 主病入院病情:1.有 2.临床未确定 3.情况不明 4.无
    */
    private String mainDiseaseCondition;

    /**
    * 主诊断编码
    */
    private String mainDiagCode;

    /**
    * 主诊断名称
    */
    private String mainDiagName;

    /**
    * 主诊断编码(编码后)
    */
    private String mainDiagCode2;

    /**
    * 主诊断名称(编码后)
    */
    private String mainDiagName2;

    /**
    * 主诊断入院病情:1.有 2.临床未确定 3.情况不明 4.无
    */
    private String mainDiagCondition;

    /**
    * 损伤中毒编码
    */
    private String injuryDiagCode;

    /**
    * 损伤中毒原因
    */
    private String injuryDiagName;

    /**
    * 损伤中毒编码(编码后)
    */
    private String injuryDiagCode2;

    /**
    * 损伤中毒原因(编码后)
    */
    private String injuryDiagName2;

    /**
    * 病理诊断编码
    */
    private String pathologyDiagCode;

    /**
    * 病理诊断名称
    */
    private String pathologyDiagName;

    /**
    * 病理诊断编码(编码后)
    */
    private String pathologyDiagCode2;

    /**
    * 病理诊断名称(编码后)
    */
    private String pathologyDiagName2;

    /**
    * 病理号
    */
    private String pathologyNumber;

    /**
    * 药物过敏标记:1.无 2.有
    */
    private String drugAllergyFlag;

    /**
    * 过敏药物
    */
    private String allergyDurgName;

    /**
    * 死亡患者尸检:1.是 2.否
    */
    private String autopsyFlag;

    /**
    * 血型:1.A 2.B 3.O 4.AB 5.不详 6.未查
    */
    private String bloodType;

    /**
    * RH:1.阴 2.阳 3.不详 4.未查
    */
    private String rh;

    /**
    * 科主任
    */
    private String deptDirectorCode;

    /**
    * 主任医师
    */
    private String professionalDocCode;

    /**
    * 主治医师
    */
    private String attendingDocCode;

    /**
    * 住院医师
    */
    private String inhosDocCode;

    /**
    * 责任护士
    */
    private String dutyNurseCode;

    /**
    * 进修医师
    */
    private String refresherDocCode;

    /**
    * 实习医师
    */
    private String internDocCode;

    /**
    * 编码员
    */
    private String codingEmplCode;

    /**
    * 病案质量(首次):1.甲  2.乙  3.丙
    */
    private String recordQuality;

    /**
    * 病案分数(首次)
    */
    private BigDecimal recordScore;

    /**
    * 病案质量(最终):1.甲  2.乙  3.丙
    */
    private String recordQuality2;

    /**
    * 病案分数(最终)
    */
    private BigDecimal recordScore2;

    /**
    * 质控医师
    */
    private String qcDocCode;

    /**
    * 质控护士
    */
    private String qcNurseCode;

    /**
    * 质控日期
    */
    private Date qcDate;

    /**
    * 离院方式:1.医嘱离院 2.医嘱转院 3.医嘱转社区卫生服务机构/乡镇卫生院 4.非医嘱离院 5.死亡 9.其他
    */
    private String outType;

    /**
    * 拟接收机构
    */
    private String receivingHosName;

    /**
    * 再住院计划:1.无  2.有
    */
    private String inPlanFlag;

    /**
    * 再住院计划目的
    */
    private String inPlanReason;

    /**
    * 颅脑损伤患者昏迷时间(入院前):XX天XX小时XX分钟
    */
    private String beforeComaTime;

    /**
    * 颅脑损伤患者昏迷时间(入院后):XX天XX小时XX分钟
    */
    private String afterComaTime;

    /**
    * 病案回收状态:1.未回收  2.已回收  3.退回
    */
    private String reclaimStatus;

    /**
    * 病案在库状态:1.在库  2.借出
    */
    private String stockStatus;

    /**
    * 质控标记:1.未质控  2.已质控  3.质控完成
    */
    private String qcFlag;

    /**
    * 复印标记:1.未复印  2.已复印
    */
    private String copyFlag;

    /**
    * 病案存放位置
    */
    private String recordLocation;

    /**
    * 操作员编码
    */
    private String operCode;

    /**
    * 操作日期
    */
    private Date operDate;

    /**
    * 有效性标记(0.无效　1.有效)
    */
    private String isValid;

    /**
    * 扩展1,新生儿出生体重
    */
    private String ext01;

    /**
    * 扩展2.新生儿出生体重
    */
    private String ext02;

    /**
    * 扩展3.新生儿出生体重
    */
    private String ext03;

    /**
    * 扩展4
    */
    private String ext04;

    /**
    * 扩展5
    */
    private String ext05;

    /**
    * 扩展6
    */
    private String ext06;

    /**
    * 扩展7
    */
    private String ext07;

    /**
    * 扩展8
    */
    private String ext08;

    /**
    * 扩展9
    */
    private String ext09;

    /**
    * 扩展10
    */
    private String ext10;

    /**
    * 扩展11
    */
    private String ext11;

    /**
    * 扩展12
    */
    private String ext12;

    /**
    * 扩展13
    */
    private String ext13;

    /**
    * 扩展14
    */
    private String ext14;

    /**
    * 扩展15
    */
    private String ext15;

    /**
    * 扩展16
    */
    private String ext16;

    /**
    * 扩展17
    */
    private String ext17;

    /**
    * 扩展18
    */
    private String ext18;

    /**
    * 扩展19
    */
    private String ext19;

    /**
    * 扩展20
    */
    private String ext20;

    /**
    * 扩展21
    */
    private String ext21;

    /**
    * 扩展22
    */
    private String ext22;

    /**
    * 扩展23
    */
    private String ext23;

    /**
    * 扩展24
    */
    private String ext24;

    /**
    * 扩展25
    */
    private String ext25;

    /**
    * 扩展26附页备血信息
    */
    private String ext26;

    /**
    * 扩展27附页接收机构名称
    */
    private String ext27;

    /**
    * 扩展28附页接收机构名称
    */
    private String ext28;

    /**
    * 扩展29(无员工编码的进修医师名字)
    */
    private String ext29;

    /**
    * 扩展30(无员工编码的实习医师名字)
    */
    private String ext30;

    /**
    * 病案类型:1.西医  2.中医
    */
    private String recordType;

    /**
    * 打回原因
    */
    private String returnReason;

    /**
    * 返回天数
    */
    private String returndays;

    /**
    * 病案存放位置
    */
    private String storageLocation;

    /**
    * 规培医师
    */
    private String trainingDocCode;

    /**
    * 扩展31(无员工编码的规培医师名字)
    */
    private String ext31;

    /**
    * 联系人住址(省)
    */
    private String presentProvincelx;

    /**
    * 联系人住址(市)
    */
    private String presentCitylx;

    /**
    * 联系人住址(县)
    */
    private String presentCountylx;

    private Date backDate;

    private String backCode;

    public String getInpatientNo() {
        return inpatientNo;
    }

    public void setInpatientNo(String inpatientNo) {
        this.inpatientNo = inpatientNo;
    }

    public String getPatientNo() {
        return patientNo;
    }

    public void setPatientNo(String patientNo) {
        this.patientNo = patientNo;
    }

    public Short getInTimes() {
        return inTimes;
    }

    public void setInTimes(Short inTimes) {
        this.inTimes = inTimes;
    }

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getMedicalPaymentType() {
        return medicalPaymentType;
    }

    public void setMedicalPaymentType(String medicalPaymentType) {
        this.medicalPaymentType = medicalPaymentType;
    }

    public String getPactCode() {
        return pactCode;
    }

    public void setPactCode(String pactCode) {
        this.pactCode = pactCode;
    }

    public String getHealthCardNo() {
        return healthCardNo;
    }

    public void setHealthCardNo(String healthCardNo) {
        this.healthCardNo = healthCardNo;
    }

    public String getRecordNo() {
        return recordNo;
    }

    public void setRecordNo(String recordNo) {
        this.recordNo = recordNo;
    }

    public String getRecordStatus() {
        return recordStatus;
    }

    public void setRecordStatus(String recordStatus) {
        this.recordStatus = recordStatus;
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

    public Short getAge() {
        return age;
    }

    public void setAge(Short age) {
        this.age = age;
    }

    public BigDecimal getAge2() {
        return age2;
    }

    public void setAge2(BigDecimal age2) {
        this.age2 = age2;
    }

    public Integer getBabyBornWeight() {
        return babyBornWeight;
    }

    public void setBabyBornWeight(Integer babyBornWeight) {
        this.babyBornWeight = babyBornWeight;
    }

    public Integer getBabyInWeight() {
        return babyInWeight;
    }

    public void setBabyInWeight(Integer babyInWeight) {
        this.babyInWeight = babyInWeight;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public String getNationCode() {
        return nationCode;
    }

    public void setNationCode(String nationCode) {
        this.nationCode = nationCode;
    }

    public String getBirthProvince() {
        return birthProvince;
    }

    public void setBirthProvince(String birthProvince) {
        this.birthProvince = birthProvince;
    }

    public String getBirthCity() {
        return birthCity;
    }

    public void setBirthCity(String birthCity) {
        this.birthCity = birthCity;
    }

    public String getBirthCounty() {
        return birthCounty;
    }

    public void setBirthCounty(String birthCounty) {
        this.birthCounty = birthCounty;
    }

    public String getBirthOther() {
        return birthOther;
    }

    public void setBirthOther(String birthOther) {
        this.birthOther = birthOther;
    }

    public String getNativeProvince() {
        return nativeProvince;
    }

    public void setNativeProvince(String nativeProvince) {
        this.nativeProvince = nativeProvince;
    }

    public String getNativeCity() {
        return nativeCity;
    }

    public void setNativeCity(String nativeCity) {
        this.nativeCity = nativeCity;
    }

    public String getNativeOther() {
        return nativeOther;
    }

    public void setNativeOther(String nativeOther) {
        this.nativeOther = nativeOther;
    }

    public String getIdCard() {
        return idCard;
    }

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public String getOccupationCode() {
        return occupationCode;
    }

    public void setOccupationCode(String occupationCode) {
        this.occupationCode = occupationCode;
    }

    public String getMarriage() {
        return marriage;
    }

    public void setMarriage(String marriage) {
        this.marriage = marriage;
    }

    public String getPresentProvince() {
        return presentProvince;
    }

    public void setPresentProvince(String presentProvince) {
        this.presentProvince = presentProvince;
    }

    public String getPresentCity() {
        return presentCity;
    }

    public void setPresentCity(String presentCity) {
        this.presentCity = presentCity;
    }

    public String getPresentCounty() {
        return presentCounty;
    }

    public void setPresentCounty(String presentCounty) {
        this.presentCounty = presentCounty;
    }

    public String getPresentOther() {
        return presentOther;
    }

    public void setPresentOther(String presentOther) {
        this.presentOther = presentOther;
    }

    public String getPresentTel() {
        return presentTel;
    }

    public void setPresentTel(String presentTel) {
        this.presentTel = presentTel;
    }

    public String getPresentPostcode() {
        return presentPostcode;
    }

    public void setPresentPostcode(String presentPostcode) {
        this.presentPostcode = presentPostcode;
    }

    public String getPermanentProvince() {
        return permanentProvince;
    }

    public void setPermanentProvince(String permanentProvince) {
        this.permanentProvince = permanentProvince;
    }

    public String getPermanentCity() {
        return permanentCity;
    }

    public void setPermanentCity(String permanentCity) {
        this.permanentCity = permanentCity;
    }

    public String getPermanentCounty() {
        return permanentCounty;
    }

    public void setPermanentCounty(String permanentCounty) {
        this.permanentCounty = permanentCounty;
    }

    public String getPermanentOther() {
        return permanentOther;
    }

    public void setPermanentOther(String permanentOther) {
        this.permanentOther = permanentOther;
    }

    public String getPermanentPostcode() {
        return permanentPostcode;
    }

    public void setPermanentPostcode(String permanentPostcode) {
        this.permanentPostcode = permanentPostcode;
    }

    public String getWorkAddress() {
        return workAddress;
    }

    public void setWorkAddress(String workAddress) {
        this.workAddress = workAddress;
    }

    public String getWorkTel() {
        return workTel;
    }

    public void setWorkTel(String workTel) {
        this.workTel = workTel;
    }

    public String getWorkPostcode() {
        return workPostcode;
    }

    public void setWorkPostcode(String workPostcode) {
        this.workPostcode = workPostcode;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getRelationshipCode() {
        return relationshipCode;
    }

    public void setRelationshipCode(String relationshipCode) {
        this.relationshipCode = relationshipCode;
    }

    public String getRelationshipSpecific() {
        return relationshipSpecific;
    }

    public void setRelationshipSpecific(String relationshipSpecific) {
        this.relationshipSpecific = relationshipSpecific;
    }

    public String getContactAddress() {
        return contactAddress;
    }

    public void setContactAddress(String contactAddress) {
        this.contactAddress = contactAddress;
    }

    public String getContactTel() {
        return contactTel;
    }

    public void setContactTel(String contactTel) {
        this.contactTel = contactTel;
    }

    public String getInType() {
        return inType;
    }

    public void setInType(String inType) {
        this.inType = inType;
    }

    public String getCureType() {
        return cureType;
    }

    public void setCureType(String cureType) {
        this.cureType = cureType;
    }

    public Date getInTime() {
        return inTime;
    }

    public void setInTime(Date inTime) {
        this.inTime = inTime;
    }

    public String getInDeptCode() {
        return inDeptCode;
    }

    public void setInDeptCode(String inDeptCode) {
        this.inDeptCode = inDeptCode;
    }

    public String getInDeptRoomnumber() {
        return inDeptRoomnumber;
    }

    public void setInDeptRoomnumber(String inDeptRoomnumber) {
        this.inDeptRoomnumber = inDeptRoomnumber;
    }

    public String getTransferDeptCode() {
        return transferDeptCode;
    }

    public void setTransferDeptCode(String transferDeptCode) {
        this.transferDeptCode = transferDeptCode;
    }

    public Date getTransferDate() {
        return transferDate;
    }

    public void setTransferDate(Date transferDate) {
        this.transferDate = transferDate;
    }

    public String getTransferDeptCode2() {
        return transferDeptCode2;
    }

    public void setTransferDeptCode2(String transferDeptCode2) {
        this.transferDeptCode2 = transferDeptCode2;
    }

    public Date getTransferDate2() {
        return transferDate2;
    }

    public void setTransferDate2(Date transferDate2) {
        this.transferDate2 = transferDate2;
    }

    public String getTransferDeptCode3() {
        return transferDeptCode3;
    }

    public void setTransferDeptCode3(String transferDeptCode3) {
        this.transferDeptCode3 = transferDeptCode3;
    }

    public Date getTransferDate3() {
        return transferDate3;
    }

    public void setTransferDate3(Date transferDate3) {
        this.transferDate3 = transferDate3;
    }

    public Date getOutTime() {
        return outTime;
    }

    public void setOutTime(Date outTime) {
        this.outTime = outTime;
    }

    public String getOutDeptCode() {
        return outDeptCode;
    }

    public void setOutDeptCode(String outDeptCode) {
        this.outDeptCode = outDeptCode;
    }

    public String getOutDeptRoomnumber() {
        return outDeptRoomnumber;
    }

    public void setOutDeptRoomnumber(String outDeptRoomnumber) {
        this.outDeptRoomnumber = outDeptRoomnumber;
    }

    public Integer getInDays() {
        return inDays;
    }

    public void setInDays(Integer inDays) {
        this.inDays = inDays;
    }

    public String getCmClinicDiagCode() {
        return cmClinicDiagCode;
    }

    public void setCmClinicDiagCode(String cmClinicDiagCode) {
        this.cmClinicDiagCode = cmClinicDiagCode;
    }

    public String getCmClinicDiagName() {
        return cmClinicDiagName;
    }

    public void setCmClinicDiagName(String cmClinicDiagName) {
        this.cmClinicDiagName = cmClinicDiagName;
    }

    public String getCmClinicDiagCode2() {
        return cmClinicDiagCode2;
    }

    public void setCmClinicDiagCode2(String cmClinicDiagCode2) {
        this.cmClinicDiagCode2 = cmClinicDiagCode2;
    }

    public String getCmClinicDiagName2() {
        return cmClinicDiagName2;
    }

    public void setCmClinicDiagName2(String cmClinicDiagName2) {
        this.cmClinicDiagName2 = cmClinicDiagName2;
    }

    public String getClinicDiagCode() {
        return clinicDiagCode;
    }

    public void setClinicDiagCode(String clinicDiagCode) {
        this.clinicDiagCode = clinicDiagCode;
    }

    public String getClinicDiagName() {
        return clinicDiagName;
    }

    public void setClinicDiagName(String clinicDiagName) {
        this.clinicDiagName = clinicDiagName;
    }

    public String getClinicDiagCode2() {
        return clinicDiagCode2;
    }

    public void setClinicDiagCode2(String clinicDiagCode2) {
        this.clinicDiagCode2 = clinicDiagCode2;
    }

    public String getClinicDiagName2() {
        return clinicDiagName2;
    }

    public void setClinicDiagName2(String clinicDiagName2) {
        this.clinicDiagName2 = clinicDiagName2;
    }

    public String getClinicalPath() {
        return clinicalPath;
    }

    public void setClinicalPath(String clinicalPath) {
        this.clinicalPath = clinicalPath;
    }

    public String getCmpFlag() {
        return cmpFlag;
    }

    public void setCmpFlag(String cmpFlag) {
        this.cmpFlag = cmpFlag;
    }

    public String getDiagEquFlag() {
        return diagEquFlag;
    }

    public void setDiagEquFlag(String diagEquFlag) {
        this.diagEquFlag = diagEquFlag;
    }

    public String getDiagTecFlag() {
        return diagTecFlag;
    }

    public void setDiagTecFlag(String diagTecFlag) {
        this.diagTecFlag = diagTecFlag;
    }

    public String getDiffNursingFlag() {
        return diffNursingFlag;
    }

    public void setDiffNursingFlag(String diffNursingFlag) {
        this.diffNursingFlag = diffNursingFlag;
    }

    public String getMainDiseaseCode() {
        return mainDiseaseCode;
    }

    public void setMainDiseaseCode(String mainDiseaseCode) {
        this.mainDiseaseCode = mainDiseaseCode;
    }

    public String getMainDiseaseName() {
        return mainDiseaseName;
    }

    public void setMainDiseaseName(String mainDiseaseName) {
        this.mainDiseaseName = mainDiseaseName;
    }

    public String getMainDiseaseCode2() {
        return mainDiseaseCode2;
    }

    public void setMainDiseaseCode2(String mainDiseaseCode2) {
        this.mainDiseaseCode2 = mainDiseaseCode2;
    }

    public String getMainDiseaseName2() {
        return mainDiseaseName2;
    }

    public void setMainDiseaseName2(String mainDiseaseName2) {
        this.mainDiseaseName2 = mainDiseaseName2;
    }

    public String getMainDiseaseCondition() {
        return mainDiseaseCondition;
    }

    public void setMainDiseaseCondition(String mainDiseaseCondition) {
        this.mainDiseaseCondition = mainDiseaseCondition;
    }

    public String getMainDiagCode() {
        return mainDiagCode;
    }

    public void setMainDiagCode(String mainDiagCode) {
        this.mainDiagCode = mainDiagCode;
    }

    public String getMainDiagName() {
        return mainDiagName;
    }

    public void setMainDiagName(String mainDiagName) {
        this.mainDiagName = mainDiagName;
    }

    public String getMainDiagCode2() {
        return mainDiagCode2;
    }

    public void setMainDiagCode2(String mainDiagCode2) {
        this.mainDiagCode2 = mainDiagCode2;
    }

    public String getMainDiagName2() {
        return mainDiagName2;
    }

    public void setMainDiagName2(String mainDiagName2) {
        this.mainDiagName2 = mainDiagName2;
    }

    public String getMainDiagCondition() {
        return mainDiagCondition;
    }

    public void setMainDiagCondition(String mainDiagCondition) {
        this.mainDiagCondition = mainDiagCondition;
    }

    public String getInjuryDiagCode() {
        return injuryDiagCode;
    }

    public void setInjuryDiagCode(String injuryDiagCode) {
        this.injuryDiagCode = injuryDiagCode;
    }

    public String getInjuryDiagName() {
        return injuryDiagName;
    }

    public void setInjuryDiagName(String injuryDiagName) {
        this.injuryDiagName = injuryDiagName;
    }

    public String getInjuryDiagCode2() {
        return injuryDiagCode2;
    }

    public void setInjuryDiagCode2(String injuryDiagCode2) {
        this.injuryDiagCode2 = injuryDiagCode2;
    }

    public String getInjuryDiagName2() {
        return injuryDiagName2;
    }

    public void setInjuryDiagName2(String injuryDiagName2) {
        this.injuryDiagName2 = injuryDiagName2;
    }

    public String getPathologyDiagCode() {
        return pathologyDiagCode;
    }

    public void setPathologyDiagCode(String pathologyDiagCode) {
        this.pathologyDiagCode = pathologyDiagCode;
    }

    public String getPathologyDiagName() {
        return pathologyDiagName;
    }

    public void setPathologyDiagName(String pathologyDiagName) {
        this.pathologyDiagName = pathologyDiagName;
    }

    public String getPathologyDiagCode2() {
        return pathologyDiagCode2;
    }

    public void setPathologyDiagCode2(String pathologyDiagCode2) {
        this.pathologyDiagCode2 = pathologyDiagCode2;
    }

    public String getPathologyDiagName2() {
        return pathologyDiagName2;
    }

    public void setPathologyDiagName2(String pathologyDiagName2) {
        this.pathologyDiagName2 = pathologyDiagName2;
    }

    public String getPathologyNumber() {
        return pathologyNumber;
    }

    public void setPathologyNumber(String pathologyNumber) {
        this.pathologyNumber = pathologyNumber;
    }

    public String getDrugAllergyFlag() {
        return drugAllergyFlag;
    }

    public void setDrugAllergyFlag(String drugAllergyFlag) {
        this.drugAllergyFlag = drugAllergyFlag;
    }

    public String getAllergyDurgName() {
        return allergyDurgName;
    }

    public void setAllergyDurgName(String allergyDurgName) {
        this.allergyDurgName = allergyDurgName;
    }

    public String getAutopsyFlag() {
        return autopsyFlag;
    }

    public void setAutopsyFlag(String autopsyFlag) {
        this.autopsyFlag = autopsyFlag;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getRh() {
        return rh;
    }

    public void setRh(String rh) {
        this.rh = rh;
    }

    public String getDeptDirectorCode() {
        return deptDirectorCode;
    }

    public void setDeptDirectorCode(String deptDirectorCode) {
        this.deptDirectorCode = deptDirectorCode;
    }

    public String getProfessionalDocCode() {
        return professionalDocCode;
    }

    public void setProfessionalDocCode(String professionalDocCode) {
        this.professionalDocCode = professionalDocCode;
    }

    public String getAttendingDocCode() {
        return attendingDocCode;
    }

    public void setAttendingDocCode(String attendingDocCode) {
        this.attendingDocCode = attendingDocCode;
    }

    public String getInhosDocCode() {
        return inhosDocCode;
    }

    public void setInhosDocCode(String inhosDocCode) {
        this.inhosDocCode = inhosDocCode;
    }

    public String getDutyNurseCode() {
        return dutyNurseCode;
    }

    public void setDutyNurseCode(String dutyNurseCode) {
        this.dutyNurseCode = dutyNurseCode;
    }

    public String getRefresherDocCode() {
        return refresherDocCode;
    }

    public void setRefresherDocCode(String refresherDocCode) {
        this.refresherDocCode = refresherDocCode;
    }

    public String getInternDocCode() {
        return internDocCode;
    }

    public void setInternDocCode(String internDocCode) {
        this.internDocCode = internDocCode;
    }

    public String getCodingEmplCode() {
        return codingEmplCode;
    }

    public void setCodingEmplCode(String codingEmplCode) {
        this.codingEmplCode = codingEmplCode;
    }

    public String getRecordQuality() {
        return recordQuality;
    }

    public void setRecordQuality(String recordQuality) {
        this.recordQuality = recordQuality;
    }

    public BigDecimal getRecordScore() {
        return recordScore;
    }

    public void setRecordScore(BigDecimal recordScore) {
        this.recordScore = recordScore;
    }

    public String getRecordQuality2() {
        return recordQuality2;
    }

    public void setRecordQuality2(String recordQuality2) {
        this.recordQuality2 = recordQuality2;
    }

    public BigDecimal getRecordScore2() {
        return recordScore2;
    }

    public void setRecordScore2(BigDecimal recordScore2) {
        this.recordScore2 = recordScore2;
    }

    public String getQcDocCode() {
        return qcDocCode;
    }

    public void setQcDocCode(String qcDocCode) {
        this.qcDocCode = qcDocCode;
    }

    public String getQcNurseCode() {
        return qcNurseCode;
    }

    public void setQcNurseCode(String qcNurseCode) {
        this.qcNurseCode = qcNurseCode;
    }

    public Date getQcDate() {
        return qcDate;
    }

    public void setQcDate(Date qcDate) {
        this.qcDate = qcDate;
    }

    public String getOutType() {
        return outType;
    }

    public void setOutType(String outType) {
        this.outType = outType;
    }

    public String getReceivingHosName() {
        return receivingHosName;
    }

    public void setReceivingHosName(String receivingHosName) {
        this.receivingHosName = receivingHosName;
    }

    public String getInPlanFlag() {
        return inPlanFlag;
    }

    public void setInPlanFlag(String inPlanFlag) {
        this.inPlanFlag = inPlanFlag;
    }

    public String getInPlanReason() {
        return inPlanReason;
    }

    public void setInPlanReason(String inPlanReason) {
        this.inPlanReason = inPlanReason;
    }

    public String getBeforeComaTime() {
        return beforeComaTime;
    }

    public void setBeforeComaTime(String beforeComaTime) {
        this.beforeComaTime = beforeComaTime;
    }

    public String getAfterComaTime() {
        return afterComaTime;
    }

    public void setAfterComaTime(String afterComaTime) {
        this.afterComaTime = afterComaTime;
    }

    public String getReclaimStatus() {
        return reclaimStatus;
    }

    public void setReclaimStatus(String reclaimStatus) {
        this.reclaimStatus = reclaimStatus;
    }

    public String getStockStatus() {
        return stockStatus;
    }

    public void setStockStatus(String stockStatus) {
        this.stockStatus = stockStatus;
    }

    public String getQcFlag() {
        return qcFlag;
    }

    public void setQcFlag(String qcFlag) {
        this.qcFlag = qcFlag;
    }

    public String getCopyFlag() {
        return copyFlag;
    }

    public void setCopyFlag(String copyFlag) {
        this.copyFlag = copyFlag;
    }

    public String getRecordLocation() {
        return recordLocation;
    }

    public void setRecordLocation(String recordLocation) {
        this.recordLocation = recordLocation;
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

    public String getIsValid() {
        return isValid;
    }

    public void setIsValid(String isValid) {
        this.isValid = isValid;
    }

    public String getExt01() {
        return ext01;
    }

    public void setExt01(String ext01) {
        this.ext01 = ext01;
    }

    public String getExt02() {
        return ext02;
    }

    public void setExt02(String ext02) {
        this.ext02 = ext02;
    }

    public String getExt03() {
        return ext03;
    }

    public void setExt03(String ext03) {
        this.ext03 = ext03;
    }

    public String getExt04() {
        return ext04;
    }

    public void setExt04(String ext04) {
        this.ext04 = ext04;
    }

    public String getExt05() {
        return ext05;
    }

    public void setExt05(String ext05) {
        this.ext05 = ext05;
    }

    public String getExt06() {
        return ext06;
    }

    public void setExt06(String ext06) {
        this.ext06 = ext06;
    }

    public String getExt07() {
        return ext07;
    }

    public void setExt07(String ext07) {
        this.ext07 = ext07;
    }

    public String getExt08() {
        return ext08;
    }

    public void setExt08(String ext08) {
        this.ext08 = ext08;
    }

    public String getExt09() {
        return ext09;
    }

    public void setExt09(String ext09) {
        this.ext09 = ext09;
    }

    public String getExt10() {
        return ext10;
    }

    public void setExt10(String ext10) {
        this.ext10 = ext10;
    }

    public String getExt11() {
        return ext11;
    }

    public void setExt11(String ext11) {
        this.ext11 = ext11;
    }

    public String getExt12() {
        return ext12;
    }

    public void setExt12(String ext12) {
        this.ext12 = ext12;
    }

    public String getExt13() {
        return ext13;
    }

    public void setExt13(String ext13) {
        this.ext13 = ext13;
    }

    public String getExt14() {
        return ext14;
    }

    public void setExt14(String ext14) {
        this.ext14 = ext14;
    }

    public String getExt15() {
        return ext15;
    }

    public void setExt15(String ext15) {
        this.ext15 = ext15;
    }

    public String getExt16() {
        return ext16;
    }

    public void setExt16(String ext16) {
        this.ext16 = ext16;
    }

    public String getExt17() {
        return ext17;
    }

    public void setExt17(String ext17) {
        this.ext17 = ext17;
    }

    public String getExt18() {
        return ext18;
    }

    public void setExt18(String ext18) {
        this.ext18 = ext18;
    }

    public String getExt19() {
        return ext19;
    }

    public void setExt19(String ext19) {
        this.ext19 = ext19;
    }

    public String getExt20() {
        return ext20;
    }

    public void setExt20(String ext20) {
        this.ext20 = ext20;
    }

    public String getExt21() {
        return ext21;
    }

    public void setExt21(String ext21) {
        this.ext21 = ext21;
    }

    public String getExt22() {
        return ext22;
    }

    public void setExt22(String ext22) {
        this.ext22 = ext22;
    }

    public String getExt23() {
        return ext23;
    }

    public void setExt23(String ext23) {
        this.ext23 = ext23;
    }

    public String getExt24() {
        return ext24;
    }

    public void setExt24(String ext24) {
        this.ext24 = ext24;
    }

    public String getExt25() {
        return ext25;
    }

    public void setExt25(String ext25) {
        this.ext25 = ext25;
    }

    public String getExt26() {
        return ext26;
    }

    public void setExt26(String ext26) {
        this.ext26 = ext26;
    }

    public String getExt27() {
        return ext27;
    }

    public void setExt27(String ext27) {
        this.ext27 = ext27;
    }

    public String getExt28() {
        return ext28;
    }

    public void setExt28(String ext28) {
        this.ext28 = ext28;
    }

    public String getExt29() {
        return ext29;
    }

    public void setExt29(String ext29) {
        this.ext29 = ext29;
    }

    public String getExt30() {
        return ext30;
    }

    public void setExt30(String ext30) {
        this.ext30 = ext30;
    }

    public String getRecordType() {
        return recordType;
    }

    public void setRecordType(String recordType) {
        this.recordType = recordType;
    }

    public String getReturnReason() {
        return returnReason;
    }

    public void setReturnReason(String returnReason) {
        this.returnReason = returnReason;
    }

    public String getReturndays() {
        return returndays;
    }

    public void setReturndays(String returndays) {
        this.returndays = returndays;
    }

    public String getStorageLocation() {
        return storageLocation;
    }

    public void setStorageLocation(String storageLocation) {
        this.storageLocation = storageLocation;
    }

    public String getTrainingDocCode() {
        return trainingDocCode;
    }

    public void setTrainingDocCode(String trainingDocCode) {
        this.trainingDocCode = trainingDocCode;
    }

    public String getExt31() {
        return ext31;
    }

    public void setExt31(String ext31) {
        this.ext31 = ext31;
    }

    public String getPresentProvincelx() {
        return presentProvincelx;
    }

    public void setPresentProvincelx(String presentProvincelx) {
        this.presentProvincelx = presentProvincelx;
    }

    public String getPresentCitylx() {
        return presentCitylx;
    }

    public void setPresentCitylx(String presentCitylx) {
        this.presentCitylx = presentCitylx;
    }

    public String getPresentCountylx() {
        return presentCountylx;
    }

    public void setPresentCountylx(String presentCountylx) {
        this.presentCountylx = presentCountylx;
    }

    public Date getBackDate() {
        return backDate;
    }

    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    public String getBackCode() {
        return backCode;
    }

    public void setBackCode(String backCode) {
        this.backCode = backCode;
    }
}