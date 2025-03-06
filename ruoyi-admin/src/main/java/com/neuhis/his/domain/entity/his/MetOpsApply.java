package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 手术申请表
 */
public class MetOpsApply {
    /**
     * 手术序列号
     */
    private String operationno;

    /**
     * 住院流水号/门诊号
     */
    private String clinicCode;

    /**
     * 病案号/病历号
     */
    private String patientNo;

    /**
     * 1门诊/2住院
     */
    private String pasource;

    /**
     * 患者姓名
     */
    private String name;

    /**
     * 性别
     */
    private String sexCode;

    /**
     * 出生日期
     */
    private Date birthday;

    /**
     * 预交金
     */
    private BigDecimal prepayCost;

    /**
     * 住院科室
     */
    private String deptCode;

    /**
     * 病床号
     */
    private String bedNo;

    /**
     * 患者血型
     */
    private String bloodCode;

    /**
     * 手术诊断
     */
    private String diagnose;

    /**
     * 手术分类,1普通/2急诊/3感染
     */
    private String opsKind;

    /**
     * 手术医生编码
     */
    private String opsDocd;

    /**
     * 指导医生编码
     */
    private String guiDocd;

    /**
     * 病房号
     */
    private String sickRoom;

    /**
     * 预约时间
     */
    private Date preDate;

    /**
     * 预定用时
     */
    private BigDecimal duration;

    /**
     * 麻醉类型
     */
    private String anesType;

    /**
     * 助手数
     */
    private Short helperNum;

    /**
     * 洗手护士数
     */
    private Short washNurse;

    /**
     * 随台护士数
     */
    private Short accoNurse;

    /**
     * 巡回护士数
     */
    private Short prepNurse;

    /**
     * 执行科室
     */
    private String execDept;

    /**
     * 1普通 2加台 3点台 4 加急台
     */
    private String consoleType;

    /**
     * 申请医生编码
     */
    private String applyDocd;

    /**
     * 申请科室编码
     */
    private String applyDpcd;

    /**
     * 申请时间
     */
    private Date applyDate;

    /**
     * 申请备注
     */
    private String applyNote;

    /**
     * 审批医生编码
     */
    private String apprDocd;

    /**
     * 审批时间
     */
    private Date apprDate;

    /**
     * 审批备注
     */
    private String apprNote;

    /**
     * 麻醉医生编码
     */
    private String anesDocd;

    /**
     * 手术规模
     */
    private String degree;

    /**
     * 切口类型
     */
    private String inciType;

    /**
     * 1 有菌 0无菌
     */
    private String yngerm;

    /**
     * 1 幕上 2 幕下
     */
    private String screenup;

    /**
     * 手术台
     */
    private String consoleCode;

    /**
     * 接患者时间
     */
    private Date receptDate;

    /**
     * 是否允许医生查看安排结果  1 允许 2 不允许
     */
    private String bloodType;

    /**
     * 感染类型
     */
    private BigDecimal bloodNum;

    /**
     * 用血单位
     */
    private String bloodUnit;

    /**
     * 手术注意事项
     */
    private String opsNote;

    /**
     * 麻醉注意事项
     */
    private String aneNote;

    /**
     * 1手术申请 2 手术审批 3手术安排 4手术完成 5取消手术登记6科室确认
     */
    private String execstatus;

    /**
     * 0未做手术/1已做手术
     */
    private String ynfinished;

    /**
     * 0未麻醉/1已麻醉
     */
    private String ynanesth;

    /**
     * 签字家属
     */
    private String folk;

    /**
     * 家属关系
     */
    private String relaCode;

    /**
     * 家属意见
     */
    private String folkComment;

    /**
     * 加急手术,1是/0否
     */
    private String ynurgent;

    /**
     * 是否已经计费 , 1 未收费,0 已计费
     */
    private String ynchange;

    /**
     * 1重症/0否
     */
    private String ynheavy;

    /**
     * 1特殊手术/0否
     */
    private String ynspecial;

    /**
     * 操作员
     */
    private String operCode;

    /**
     * 操作时间
     */
    private Date operDate;

    /**
     * 1有效/0无效
     */
    private String ynvalid;

    /**
     * 1合并/0否
     */
    private String ynunite;

    /**
     * 合并后手术序列号
     */
    private String uniteNo;

    /**
     * 是否需要随台护士 0是/1否
     */
    private String isneedacco;

    /**
     * 是否需要巡回护士 0是/1否
     */
    private String isneedprep;

    /**
     * 房间号
     */
    private String roomId;

    /**
     * 手术医生科室编码（医生可能会发生转科，所以此处记录当时医生科室）
     */
    private String docDpcd;

    /**
     * 拟用仪器/耗材
     */
    private String needequipment;

    /**
     * 其他人员1
     */
    private String otherinfo;

    /**
     * 其他人员2
     */
    private String otherinfo1;

    /**
     * 其他人员3
     */
    private String otherinfo2;

    private String memo;

    /**
     * 是否预住院
     */
    private String preFlag;

    /**
     * 是否是预约日间手术：1是
     */
    private String rjssPreFlag;

    /**
     * 日间序号
     */
    private String rjxh;

    /**
     * 手术级别
     */
    private String opsLevel;

    /**
     * HIS医嘱流水号
     */
    private String moOrder;

    /**
     * 数据产生时间
     */
    private Date insertdate;

    public String getOperationno() {
        return operationno;
    }

    public void setOperationno(String operationno) {
        this.operationno = operationno;
    }

    public String getClinicCode() {
        return clinicCode;
    }

    public void setClinicCode(String clinicCode) {
        this.clinicCode = clinicCode;
    }

    public String getPatientNo() {
        return patientNo;
    }

    public void setPatientNo(String patientNo) {
        this.patientNo = patientNo;
    }

    public String getPasource() {
        return pasource;
    }

    public void setPasource(String pasource) {
        this.pasource = pasource;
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

    public BigDecimal getPrepayCost() {
        return prepayCost;
    }

    public void setPrepayCost(BigDecimal prepayCost) {
        this.prepayCost = prepayCost;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getBedNo() {
        return bedNo;
    }

    public void setBedNo(String bedNo) {
        this.bedNo = bedNo;
    }

    public String getBloodCode() {
        return bloodCode;
    }

    public void setBloodCode(String bloodCode) {
        this.bloodCode = bloodCode;
    }

    public String getDiagnose() {
        return diagnose;
    }

    public void setDiagnose(String diagnose) {
        this.diagnose = diagnose;
    }

    public String getOpsKind() {
        return opsKind;
    }

    public void setOpsKind(String opsKind) {
        this.opsKind = opsKind;
    }

    public String getOpsDocd() {
        return opsDocd;
    }

    public void setOpsDocd(String opsDocd) {
        this.opsDocd = opsDocd;
    }

    public String getGuiDocd() {
        return guiDocd;
    }

    public void setGuiDocd(String guiDocd) {
        this.guiDocd = guiDocd;
    }

    public String getSickRoom() {
        return sickRoom;
    }

    public void setSickRoom(String sickRoom) {
        this.sickRoom = sickRoom;
    }

    public Date getPreDate() {
        return preDate;
    }

    public void setPreDate(Date preDate) {
        this.preDate = preDate;
    }

    public BigDecimal getDuration() {
        return duration;
    }

    public void setDuration(BigDecimal duration) {
        this.duration = duration;
    }

    public String getAnesType() {
        return anesType;
    }

    public void setAnesType(String anesType) {
        this.anesType = anesType;
    }

    public Short getHelperNum() {
        return helperNum;
    }

    public void setHelperNum(Short helperNum) {
        this.helperNum = helperNum;
    }

    public Short getWashNurse() {
        return washNurse;
    }

    public void setWashNurse(Short washNurse) {
        this.washNurse = washNurse;
    }

    public Short getAccoNurse() {
        return accoNurse;
    }

    public void setAccoNurse(Short accoNurse) {
        this.accoNurse = accoNurse;
    }

    public Short getPrepNurse() {
        return prepNurse;
    }

    public void setPrepNurse(Short prepNurse) {
        this.prepNurse = prepNurse;
    }

    public String getExecDept() {
        return execDept;
    }

    public void setExecDept(String execDept) {
        this.execDept = execDept;
    }

    public String getConsoleType() {
        return consoleType;
    }

    public void setConsoleType(String consoleType) {
        this.consoleType = consoleType;
    }

    public String getApplyDocd() {
        return applyDocd;
    }

    public void setApplyDocd(String applyDocd) {
        this.applyDocd = applyDocd;
    }

    public String getApplyDpcd() {
        return applyDpcd;
    }

    public void setApplyDpcd(String applyDpcd) {
        this.applyDpcd = applyDpcd;
    }

    public Date getApplyDate() {
        return applyDate;
    }

    public void setApplyDate(Date applyDate) {
        this.applyDate = applyDate;
    }

    public String getApplyNote() {
        return applyNote;
    }

    public void setApplyNote(String applyNote) {
        this.applyNote = applyNote;
    }

    public String getApprDocd() {
        return apprDocd;
    }

    public void setApprDocd(String apprDocd) {
        this.apprDocd = apprDocd;
    }

    public Date getApprDate() {
        return apprDate;
    }

    public void setApprDate(Date apprDate) {
        this.apprDate = apprDate;
    }

    public String getApprNote() {
        return apprNote;
    }

    public void setApprNote(String apprNote) {
        this.apprNote = apprNote;
    }

    public String getAnesDocd() {
        return anesDocd;
    }

    public void setAnesDocd(String anesDocd) {
        this.anesDocd = anesDocd;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getInciType() {
        return inciType;
    }

    public void setInciType(String inciType) {
        this.inciType = inciType;
    }

    public String getYngerm() {
        return yngerm;
    }

    public void setYngerm(String yngerm) {
        this.yngerm = yngerm;
    }

    public String getScreenup() {
        return screenup;
    }

    public void setScreenup(String screenup) {
        this.screenup = screenup;
    }

    public String getConsoleCode() {
        return consoleCode;
    }

    public void setConsoleCode(String consoleCode) {
        this.consoleCode = consoleCode;
    }

    public Date getReceptDate() {
        return receptDate;
    }

    public void setReceptDate(Date receptDate) {
        this.receptDate = receptDate;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public BigDecimal getBloodNum() {
        return bloodNum;
    }

    public void setBloodNum(BigDecimal bloodNum) {
        this.bloodNum = bloodNum;
    }

    public String getBloodUnit() {
        return bloodUnit;
    }

    public void setBloodUnit(String bloodUnit) {
        this.bloodUnit = bloodUnit;
    }

    public String getOpsNote() {
        return opsNote;
    }

    public void setOpsNote(String opsNote) {
        this.opsNote = opsNote;
    }

    public String getAneNote() {
        return aneNote;
    }

    public void setAneNote(String aneNote) {
        this.aneNote = aneNote;
    }

    public String getExecstatus() {
        return execstatus;
    }

    public void setExecstatus(String execstatus) {
        this.execstatus = execstatus;
    }

    public String getYnfinished() {
        return ynfinished;
    }

    public void setYnfinished(String ynfinished) {
        this.ynfinished = ynfinished;
    }

    public String getYnanesth() {
        return ynanesth;
    }

    public void setYnanesth(String ynanesth) {
        this.ynanesth = ynanesth;
    }

    public String getFolk() {
        return folk;
    }

    public void setFolk(String folk) {
        this.folk = folk;
    }

    public String getRelaCode() {
        return relaCode;
    }

    public void setRelaCode(String relaCode) {
        this.relaCode = relaCode;
    }

    public String getFolkComment() {
        return folkComment;
    }

    public void setFolkComment(String folkComment) {
        this.folkComment = folkComment;
    }

    public String getYnurgent() {
        return ynurgent;
    }

    public void setYnurgent(String ynurgent) {
        this.ynurgent = ynurgent;
    }

    public String getYnchange() {
        return ynchange;
    }

    public void setYnchange(String ynchange) {
        this.ynchange = ynchange;
    }

    public String getYnheavy() {
        return ynheavy;
    }

    public void setYnheavy(String ynheavy) {
        this.ynheavy = ynheavy;
    }

    public String getYnspecial() {
        return ynspecial;
    }

    public void setYnspecial(String ynspecial) {
        this.ynspecial = ynspecial;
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

    public String getYnvalid() {
        return ynvalid;
    }

    public void setYnvalid(String ynvalid) {
        this.ynvalid = ynvalid;
    }

    public String getYnunite() {
        return ynunite;
    }

    public void setYnunite(String ynunite) {
        this.ynunite = ynunite;
    }

    public String getUniteNo() {
        return uniteNo;
    }

    public void setUniteNo(String uniteNo) {
        this.uniteNo = uniteNo;
    }

    public String getIsneedacco() {
        return isneedacco;
    }

    public void setIsneedacco(String isneedacco) {
        this.isneedacco = isneedacco;
    }

    public String getIsneedprep() {
        return isneedprep;
    }

    public void setIsneedprep(String isneedprep) {
        this.isneedprep = isneedprep;
    }

    public String getRoomId() {
        return roomId;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public String getDocDpcd() {
        return docDpcd;
    }

    public void setDocDpcd(String docDpcd) {
        this.docDpcd = docDpcd;
    }

    public String getNeedequipment() {
        return needequipment;
    }

    public void setNeedequipment(String needequipment) {
        this.needequipment = needequipment;
    }

    public String getOtherinfo() {
        return otherinfo;
    }

    public void setOtherinfo(String otherinfo) {
        this.otherinfo = otherinfo;
    }

    public String getOtherinfo1() {
        return otherinfo1;
    }

    public void setOtherinfo1(String otherinfo1) {
        this.otherinfo1 = otherinfo1;
    }

    public String getOtherinfo2() {
        return otherinfo2;
    }

    public void setOtherinfo2(String otherinfo2) {
        this.otherinfo2 = otherinfo2;
    }

    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public String getPreFlag() {
        return preFlag;
    }

    public void setPreFlag(String preFlag) {
        this.preFlag = preFlag;
    }

    public String getRjssPreFlag() {
        return rjssPreFlag;
    }

    public void setRjssPreFlag(String rjssPreFlag) {
        this.rjssPreFlag = rjssPreFlag;
    }

    public String getRjxh() {
        return rjxh;
    }

    public void setRjxh(String rjxh) {
        this.rjxh = rjxh;
    }

    public String getOpsLevel() {
        return opsLevel;
    }

    public void setOpsLevel(String opsLevel) {
        this.opsLevel = opsLevel;
    }

    public String getMoOrder() {
        return moOrder;
    }

    public void setMoOrder(String moOrder) {
        this.moOrder = moOrder;
    }

    public Date getInsertdate() {
        return insertdate;
    }

    public void setInsertdate(Date insertdate) {
        this.insertdate = insertdate;
    }
}