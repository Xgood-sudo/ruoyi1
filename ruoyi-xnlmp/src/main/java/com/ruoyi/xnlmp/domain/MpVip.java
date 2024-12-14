package com.ruoyi.xnlmp.domain;

import java.math.BigDecimal;
import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 会费管理对象 mp_vip
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public class MpVip extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 会费id */
    private Long id;

    /** 会费金额 */
    @Excel(name = "会费金额")
    private BigDecimal amount;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 收费时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "收费时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date chargeableTime;

    /** 缴费规则 */
    @Excel(name = "缴费规则")
    private Long paymentRules;

    /** 会费到期时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "会费到期时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date expirationTime;

    /** 版本号 */
    @Excel(name = "版本号")
    private Long version;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getAmount() 
    {
        return amount;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setChargeableTime(Date chargeableTime) 
    {
        this.chargeableTime = chargeableTime;
    }

    public Date getChargeableTime() 
    {
        return chargeableTime;
    }

    public void setPaymentRules(Long paymentRules) 
    {
        this.paymentRules = paymentRules;
    }

    public Long getPaymentRules() 
    {
        return paymentRules;
    }

    public void setExpirationTime(Date expirationTime) 
    {
        this.expirationTime = expirationTime;
    }

    public Date getExpirationTime() 
    {
        return expirationTime;
    }

    public void setVersion(Long version) 
    {
        this.version = version;
    }

    public Long getVersion() 
    {
        return version;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("amount", getAmount())
            .append("userId", getUserId())
            .append("chargeableTime", getChargeableTime())
            .append("paymentRules", getPaymentRules())
            .append("expirationTime", getExpirationTime())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("version", getVersion())
            .toString();
    }
}
