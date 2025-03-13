package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 科室表
    */
public class ComDepartment {
    /**
    * 科室编码
    */
    private String deptCode;

    /**
    * 科室名称
    */
    private String deptName;

    /**
    * 拼音
    */
    private String spellCode;

    /**
    * 五笔
    */
    private String wbCode;

    /**
    * 科室英文
    */
    private String deptEname;

    /**
    * C 门诊  I  住院  F  财务 L  后勤(logistics)  PI  药库 T 医技(terminal)  O  其它 D  机关(department)P  药房   N 护士站
    */
    private String deptType;

    /**
    * 发药时间
    */
    private BigDecimal mediTime;

    /**
    * 周期开始
    */
    private BigDecimal cycleBegin;

    /**
    * 周期结束
    */
    private BigDecimal cycleEnd;

    /**
    * 是否挂号科室 0 假 1 真
    */
    private String regdeptFlag;

    /**
    * 是否核算科室 0 假 1 真
    */
    private String tatdeptFlag;

    /**
    * 特殊科室属性 0 普通, 1 手术,  2 麻醉, 3 ICU,  4 CCU, C 产科(中山一需求),E急诊留观,T特诊
    */
    private String deptPro;

    /**
    * 警戒线
    */
    private BigDecimal alterMoney;

    /**
    * 扩展标志 －是否已经集中发送 0 未,1 已
    */
    private String extFlag;

    /**
    * 扩展标志1
    */
    private String ext1Flag;

    /**
    * 有效性标志 1在用 0 停用 2 废弃
    */
    private String validState;

    /**
    * 顺序号
    */
    private BigDecimal sortId;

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
    * 科室简称
    */
    private String simpleName;

    /**
    * 住院药房科室排序
    */
    private BigDecimal ipbSortId;

    /**
    * 是否住院科室
    */
    private String isPreinpatient;

    /**
    * 主数据科室编码
    */
    private String mainDeptcode;

    /**
    * 主数据科室名称
    */
    private String mainDeptname;

    /**
    * 核定床位数
    */
    private BigDecimal bedNum;

    /**
    * 科室所属院区（对应常数BrachCode）
    */
    private String brachCode;

    private String gbCode;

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

    public String getDeptEname() {
        return deptEname;
    }

    public void setDeptEname(String deptEname) {
        this.deptEname = deptEname;
    }

    public String getDeptType() {
        return deptType;
    }

    public void setDeptType(String deptType) {
        this.deptType = deptType;
    }

    public BigDecimal getMediTime() {
        return mediTime;
    }

    public void setMediTime(BigDecimal mediTime) {
        this.mediTime = mediTime;
    }

    public BigDecimal getCycleBegin() {
        return cycleBegin;
    }

    public void setCycleBegin(BigDecimal cycleBegin) {
        this.cycleBegin = cycleBegin;
    }

    public BigDecimal getCycleEnd() {
        return cycleEnd;
    }

    public void setCycleEnd(BigDecimal cycleEnd) {
        this.cycleEnd = cycleEnd;
    }

    public String getRegdeptFlag() {
        return regdeptFlag;
    }

    public void setRegdeptFlag(String regdeptFlag) {
        this.regdeptFlag = regdeptFlag;
    }

    public String getTatdeptFlag() {
        return tatdeptFlag;
    }

    public void setTatdeptFlag(String tatdeptFlag) {
        this.tatdeptFlag = tatdeptFlag;
    }

    public String getDeptPro() {
        return deptPro;
    }

    public void setDeptPro(String deptPro) {
        this.deptPro = deptPro;
    }

    public BigDecimal getAlterMoney() {
        return alterMoney;
    }

    public void setAlterMoney(BigDecimal alterMoney) {
        this.alterMoney = alterMoney;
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

    public String getSimpleName() {
        return simpleName;
    }

    public void setSimpleName(String simpleName) {
        this.simpleName = simpleName;
    }

    public BigDecimal getIpbSortId() {
        return ipbSortId;
    }

    public void setIpbSortId(BigDecimal ipbSortId) {
        this.ipbSortId = ipbSortId;
    }

    public String getIsPreinpatient() {
        return isPreinpatient;
    }

    public void setIsPreinpatient(String isPreinpatient) {
        this.isPreinpatient = isPreinpatient;
    }

    public String getMainDeptcode() {
        return mainDeptcode;
    }

    public void setMainDeptcode(String mainDeptcode) {
        this.mainDeptcode = mainDeptcode;
    }

    public String getMainDeptname() {
        return mainDeptname;
    }

    public void setMainDeptname(String mainDeptname) {
        this.mainDeptname = mainDeptname;
    }

    public BigDecimal getBedNum() {
        return bedNum;
    }

    public void setBedNum(BigDecimal bedNum) {
        this.bedNum = bedNum;
    }

    public String getBrachCode() {
        return brachCode;
    }

    public void setBrachCode(String brachCode) {
        this.brachCode = brachCode;
    }

    public String getGbCode() {
        return gbCode;
    }

    public void setGbCode(String gbCode) {
        this.gbCode = gbCode;
    }
}