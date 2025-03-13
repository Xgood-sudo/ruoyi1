package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 手术记录表
 */
public class MetOpsOperationitem {
    /**
    * 手术序号
    */
    private String operationno;

    /**
    * 项目编码
    */
    private String itemCode;

    /**
    * 门诊号/住院流水号
    */
    private String clinicCode;

    /**
    * 住院科室
    */
    private String deptCode;

    /**
    * 项目名称
    */
    private String itemName;

    /**
    * 单价
    */
    private BigDecimal unitPrice;

    /**
    * 收费比例
    */
    private BigDecimal feeRate;

    /**
    * 数量
    */
    private Short qty;

    /**
    * 单位
    */
    private String stockUnit;

    /**
    * 手术规模
    */
    private String degree;

    /**
    * 切口类型
    */
    private String icniType;

    /**
    * 幕上幕下
    */
    private String screenup;

    /**
    * 1有菌/0无菌
    */
    private String yngerm;

    /**
    * 手术部位
    */
    private String opePos;

    /**
    * 1加急/0否
    */
    private String ynurgent;

    /**
    * 1病危/0否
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
    * 1主手术/0否
    */
    private String mainFlag;

    /**
    * 备注
    */
    private String remark;

    /**
    * 1有效/0无效
    */
    private String ynvalid;

    /**
    * 操作员
    */
    private String operCode;

    /**
    * 操作时间
    */
    private Date operDate;

    /**
    * 手术级别
    */
    private String opsLevel;

    public String getOperationno() {
        return operationno;
    }

    public void setOperationno(String operationno) {
        this.operationno = operationno;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getClinicCode() {
        return clinicCode;
    }

    public void setClinicCode(String clinicCode) {
        this.clinicCode = clinicCode;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }

    public BigDecimal getFeeRate() {
        return feeRate;
    }

    public void setFeeRate(BigDecimal feeRate) {
        this.feeRate = feeRate;
    }

    public Short getQty() {
        return qty;
    }

    public void setQty(Short qty) {
        this.qty = qty;
    }

    public String getStockUnit() {
        return stockUnit;
    }

    public void setStockUnit(String stockUnit) {
        this.stockUnit = stockUnit;
    }

    public String getDegree() {
        return degree;
    }

    public void setDegree(String degree) {
        this.degree = degree;
    }

    public String getIcniType() {
        return icniType;
    }

    public void setIcniType(String icniType) {
        this.icniType = icniType;
    }

    public String getScreenup() {
        return screenup;
    }

    public void setScreenup(String screenup) {
        this.screenup = screenup;
    }

    public String getYngerm() {
        return yngerm;
    }

    public void setYngerm(String yngerm) {
        this.yngerm = yngerm;
    }

    public String getOpePos() {
        return opePos;
    }

    public void setOpePos(String opePos) {
        this.opePos = opePos;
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

    public String getMainFlag() {
        return mainFlag;
    }

    public void setMainFlag(String mainFlag) {
        this.mainFlag = mainFlag;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getYnvalid() {
        return ynvalid;
    }

    public void setYnvalid(String ynvalid) {
        this.ynvalid = ynvalid;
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

    public String getOpsLevel() {
        return opsLevel;
    }

    public void setOpsLevel(String opsLevel) {
        this.opsLevel = opsLevel;
    }
}