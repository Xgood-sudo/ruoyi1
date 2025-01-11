package com.ruoyi.xnlmp.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 充值、消费记录对象 mp_recharge_consumption_record
 *
 * @author ruoyi
 * @date 2024-12-14
 */
@Data
@ToString
@ApiModel(value = "充值、消费记录对象")
public class MpRechargeConsumptionRecordVO {
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 金额
     */
    @Excel(name = "金额")
    @ApiModelProperty("金额")
    private BigDecimal amount;

    @ApiModelProperty("产品id")
    private Long productInfoId;

    @ApiModelProperty("产品名称")
    private String productInfoName;
    /**
     * 1:充值2：消费
     */
    @Excel(name = "1:充值2：消费")
    @ApiModelProperty("1:充值2：消费")
    private Integer type;

    /**
     * 用户id
     */
    @Excel(name = "用户id")
    @ApiModelProperty("用户id")
    private Long userId;

    /**
     * 当前余额
     */
    @Excel(name = "当前余额")
    @ApiModelProperty("当前余额")
    private BigDecimal balance;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date createTime;
}
