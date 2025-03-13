package com.neuhis.his.domain.entity.his;

import java.util.Date;

public class PdaBloodCircuit {
    /**
    * 主键
    */
    private String recordId;

    /**
    * 血袋条码号
    */
    private String barcode;

    /**
    * 巡视类型1输血前2输血开始3输血十五分钟4输血一小时5输血结束6输血结束四小时7暂停8继续9终止10巡视
    */
    private String circuitType;

    /**
    * 记录人工号
    */
    private String operpersonCode;

    /**
    * 记录人姓名
    */
    private String operpersonName;

    /**
    * 记录时间
    */
    private Date operTime;

    /**
    * 有无不良反应(1 有 2 无)
    */
    private String adverseReflection;

    /**
    * 体温
    */
    private String temperatur;

    /**
    * 脉搏
    */
    private String pulseRate;

    /**
    * 心率
    */
    private String heartRate;

    /**
    * 呼吸
    */
    private String breathingRate;

    /**
    * 收缩压(高压)
    */
    private String systolicPressure;

    /**
    * 舒张压(低压)
    */
    private String diastolicPressure;

    /**
    * 滴速
    */
    private String dropSpeed;

    /**
    * 静脉是否通路
    */
    private String tonglu;

    /**
    * 用药
    */
    private String drugs;

    /**
    * 是否有效，0有效1无效
    */
    private String validFlag;

    /**
    * 备注
    */
    private String mark;

    /**
    * PDA传给CA的值
    */
    private String pdaValue;

    /**
    * CA回传给PDA的值
    */
    private String pdaCaValue;

    /**
    * CA回传给PDA的值证书
    */
    private String pdaCaValuezs;

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getBarcode() {
        return barcode;
    }

    public void setBarcode(String barcode) {
        this.barcode = barcode;
    }

    public String getCircuitType() {
        return circuitType;
    }

    public void setCircuitType(String circuitType) {
        this.circuitType = circuitType;
    }

    public String getOperpersonCode() {
        return operpersonCode;
    }

    public void setOperpersonCode(String operpersonCode) {
        this.operpersonCode = operpersonCode;
    }

    public String getOperpersonName() {
        return operpersonName;
    }

    public void setOperpersonName(String operpersonName) {
        this.operpersonName = operpersonName;
    }

    public Date getOperTime() {
        return operTime;
    }

    public void setOperTime(Date operTime) {
        this.operTime = operTime;
    }

    public String getAdverseReflection() {
        return adverseReflection;
    }

    public void setAdverseReflection(String adverseReflection) {
        this.adverseReflection = adverseReflection;
    }

    public String getTemperatur() {
        return temperatur;
    }

    public void setTemperatur(String temperatur) {
        this.temperatur = temperatur;
    }

    public String getPulseRate() {
        return pulseRate;
    }

    public void setPulseRate(String pulseRate) {
        this.pulseRate = pulseRate;
    }

    public String getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(String heartRate) {
        this.heartRate = heartRate;
    }

    public String getBreathingRate() {
        return breathingRate;
    }

    public void setBreathingRate(String breathingRate) {
        this.breathingRate = breathingRate;
    }

    public String getSystolicPressure() {
        return systolicPressure;
    }

    public void setSystolicPressure(String systolicPressure) {
        this.systolicPressure = systolicPressure;
    }

    public String getDiastolicPressure() {
        return diastolicPressure;
    }

    public void setDiastolicPressure(String diastolicPressure) {
        this.diastolicPressure = diastolicPressure;
    }

    public String getDropSpeed() {
        return dropSpeed;
    }

    public void setDropSpeed(String dropSpeed) {
        this.dropSpeed = dropSpeed;
    }

    public String getTonglu() {
        return tonglu;
    }

    public void setTonglu(String tonglu) {
        this.tonglu = tonglu;
    }

    public String getDrugs() {
        return drugs;
    }

    public void setDrugs(String drugs) {
        this.drugs = drugs;
    }

    public String getValidFlag() {
        return validFlag;
    }

    public void setValidFlag(String validFlag) {
        this.validFlag = validFlag;
    }

    public String getMark() {
        return mark;
    }

    public void setMark(String mark) {
        this.mark = mark;
    }

    public String getPdaValue() {
        return pdaValue;
    }

    public void setPdaValue(String pdaValue) {
        this.pdaValue = pdaValue;
    }

    public String getPdaCaValue() {
        return pdaCaValue;
    }

    public void setPdaCaValue(String pdaCaValue) {
        this.pdaCaValue = pdaCaValue;
    }

    public String getPdaCaValuezs() {
        return pdaCaValuezs;
    }

    public void setPdaCaValuezs(String pdaCaValuezs) {
        this.pdaCaValuezs = pdaCaValuezs;
    }
}