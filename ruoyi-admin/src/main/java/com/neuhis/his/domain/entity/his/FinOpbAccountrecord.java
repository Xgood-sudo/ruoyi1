package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 帐户操作流水表
    */
public class FinOpbAccountrecord {
    /**
    * 交易流水号
    */
    private String sequenceNo;

    /**
    * 病历卡号
    */
    private String cardNo;

    /**
    * 帐号
    */
    private String accountNo;

    /**
    * 0 预交金 1新建帐户 2停帐户 3重启帐户 4支付 5退费入户 6注销帐户 7授权支付 8退预交金 9修改密码 10结清余额
    */
    private String opertype;

    /**
    * 金额
    */
    private BigDecimal money;

    /**
    * 相关科室
    */
    private String deptCode;

    /**
    * 操作员
    */
    private String operCode;

    /**
    * 操作时间
    */
    private Date operDate;

    /**
    * 备注
    */
    private String remark;

    /**
    * 是否有效0有效1无效
    */
    private String valid;

    /**
    * 交易后余额
    */
    private BigDecimal vacancy;

    /**
    * 被授权门诊卡号
    */
    private String empowerCardno;

    /**
    * 被授权人姓名
    */
    private String empowerName;

    /**
    * 授权人姓名
    */
    private String name;

    /**
    * 授权金额
    */
    private BigDecimal empowerCost;

    /**
    * 发票类型
    */
    private String invoiceType;

    private String anticode;

    public String getSequenceNo() {
        return sequenceNo;
    }

    public void setSequenceNo(String sequenceNo) {
        this.sequenceNo = sequenceNo;
    }

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getOpertype() {
        return opertype;
    }

    public void setOpertype(String opertype) {
        this.opertype = opertype;
    }

    public BigDecimal getMoney() {
        return money;
    }

    public void setMoney(BigDecimal money) {
        this.money = money;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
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

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }

    public String getValid() {
        return valid;
    }

    public void setValid(String valid) {
        this.valid = valid;
    }

    public BigDecimal getVacancy() {
        return vacancy;
    }

    public void setVacancy(BigDecimal vacancy) {
        this.vacancy = vacancy;
    }

    public String getEmpowerCardno() {
        return empowerCardno;
    }

    public void setEmpowerCardno(String empowerCardno) {
        this.empowerCardno = empowerCardno;
    }

    public String getEmpowerName() {
        return empowerName;
    }

    public void setEmpowerName(String empowerName) {
        this.empowerName = empowerName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getEmpowerCost() {
        return empowerCost;
    }

    public void setEmpowerCost(BigDecimal empowerCost) {
        this.empowerCost = empowerCost;
    }

    public String getInvoiceType() {
        return invoiceType;
    }

    public void setInvoiceType(String invoiceType) {
        this.invoiceType = invoiceType;
    }

    public String getAnticode() {
        return anticode;
    }

    public void setAnticode(String anticode) {
        this.anticode = anticode;
    }
}