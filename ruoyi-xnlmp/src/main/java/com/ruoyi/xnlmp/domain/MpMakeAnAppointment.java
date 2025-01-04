package com.ruoyi.xnlmp.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 预约信息对象 mp_make_an_appointment
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Data
@ToString
@ApiModel(value = "预约信息对象")
public class MpMakeAnAppointment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 预约项目 */
    @Excel(name = "预约项目")
    private Long productInfoId;

    /** 预约专家 */
    @Excel(name = "预约专家")
    @ApiModelProperty(value = "预约专家",required = true)
    private Long specialistInfoId;

    /** 预约日期 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "预约日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty(value = "预约日期",required = true)
    private Date date;

    /** 预约开始时间 */
    @Excel(name = "预约开始时间")
    @ApiModelProperty(value = "预约开始时间",required = true)
    private String startTime;

    /** 预约结束时间 */
    @Excel(name = "预约结束时间")
    @ApiModelProperty(value = "预约结束时间",required = true)
    private String endTime;

    /** 预约人姓名 */
    @Excel(name = "预约人姓名")
    @ApiModelProperty(value = "预约人姓名",required = true)
    private String makeAnAppointmentName;

    /** 预约人手机号 */
    @Excel(name = "预约人手机号")
    @ApiModelProperty(value = "预约人手机号",required = true)
    private String phone;

    /** 创建人 */
    @Excel(name = "创建人")
    private Long createUserId;

    /** 审核状态 */
    @Excel(name = "审核状态")
    private Integer status;

    /** 审核时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "审核时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date auditTime;

    /** 消息是否已推送 */
    @Excel(name = "消息是否已推送")
    private Integer pushNotification;

    /** 版本号 */
    @Excel(name = "版本号")
    private Long version;
}
