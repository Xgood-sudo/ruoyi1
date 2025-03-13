package com.neuhis.his.domain.entity.his;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 帐户信息表
    */
public class FinOpbAccount {
    /**
    * 帐号
    */
    private String accountNo;

    /**
    * 病历卡号
    */
    private String cardNo;

    /**
    * 帐户状态0停用 1正常 2注销
    */
    private String state;

    /**
    * 余额
    */
    private BigDecimal vacancy;

    /**
    * 密码
    */
    private String password;

    /**
    * 单日消费限制
    */
    private BigDecimal daylimit;

    /**
    * 1是 0否
    */
    private String isEmpower;

    /**
    * 账户类型
    */
    private String accountType;

    private BigDecimal moneyalter;

    private Date validtime;

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public BigDecimal getVacancy() {
        return vacancy;
    }

    public void setVacancy(BigDecimal vacancy) {
        this.vacancy = vacancy;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public BigDecimal getDaylimit() {
        return daylimit;
    }

    public void setDaylimit(BigDecimal daylimit) {
        this.daylimit = daylimit;
    }

    public String getIsEmpower() {
        return isEmpower;
    }

    public void setIsEmpower(String isEmpower) {
        this.isEmpower = isEmpower;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public BigDecimal getMoneyalter() {
        return moneyalter;
    }

    public void setMoneyalter(BigDecimal moneyalter) {
        this.moneyalter = moneyalter;
    }

    public Date getValidtime() {
        return validtime;
    }

    public void setValidtime(Date validtime) {
        this.validtime = validtime;
    }
}