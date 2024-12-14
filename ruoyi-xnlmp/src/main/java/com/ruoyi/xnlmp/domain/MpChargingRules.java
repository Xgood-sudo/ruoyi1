package com.ruoyi.xnlmp.domain;

import java.math.BigDecimal;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 收费规则对象 mp_charging_rules
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
public class MpChargingRules extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 名称 */
    @Excel(name = "名称")
    private String name;

    /** 金额 */
    @Excel(name = "金额")
    private BigDecimal amount;

    /** 有效期限 */
    @Excel(name = "有效期限")
    private Long periodOfValidity;

    /** 是否自动续费 true  是 */
    @Excel(name = "是否自动续费 true  是")
    private Integer automaticRenewal;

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

    public void setName(String name) 
    {
        this.name = name;
    }

    public String getName() 
    {
        return name;
    }

    public void setAmount(BigDecimal amount) 
    {
        this.amount = amount;
    }

    public BigDecimal getAmount() 
    {
        return amount;
    }

    public void setPeriodOfValidity(Long periodOfValidity) 
    {
        this.periodOfValidity = periodOfValidity;
    }

    public Long getPeriodOfValidity() 
    {
        return periodOfValidity;
    }

    public void setAutomaticRenewal(Integer automaticRenewal) 
    {
        this.automaticRenewal = automaticRenewal;
    }

    public Integer getAutomaticRenewal() 
    {
        return automaticRenewal;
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
            .append("name", getName())
            .append("amount", getAmount())
            .append("periodOfValidity", getPeriodOfValidity())
            .append("automaticRenewal", getAutomaticRenewal())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("version", getVersion())
            .toString();
    }
}
