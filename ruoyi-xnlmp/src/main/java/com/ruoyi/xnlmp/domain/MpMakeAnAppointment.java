package com.ruoyi.xnlmp.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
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

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public void setProductInfoId(Long productInfoId) 
    {
        this.productInfoId = productInfoId;
    }

    public Long getProductInfoId() 
    {
        return productInfoId;
    }

    public void setSpecialistInfoId(Long specialistInfoId) 
    {
        this.specialistInfoId = specialistInfoId;
    }

    public Long getSpecialistInfoId() 
    {
        return specialistInfoId;
    }

    public void setDate(Date date) 
    {
        this.date = date;
    }

    public Date getDate() 
    {
        return date;
    }

    public void setStartTime(String startTiem)
    {
        this.startTime = startTime;
    }

    public String getStartTime()
    {
        return startTime;
    }

    public void setEndTime(String endTime) 
    {
        this.endTime = endTime;
    }

    public String getEndTime() 
    {
        return endTime;
    }

    public void setMakeAnAppointmentName(String makeAnAppointmentName) 
    {
        this.makeAnAppointmentName = makeAnAppointmentName;
    }

    public String getMakeAnAppointmentName() 
    {
        return makeAnAppointmentName;
    }

    public void setPhone(String phone) 
    {
        this.phone = phone;
    }

    public String getPhone() 
    {
        return phone;
    }

    public void setCreateUserId(Long createUserId) 
    {
        this.createUserId = createUserId;
    }

    public Long getCreateUserId() 
    {
        return createUserId;
    }

    public void setStatus(Integer status) 
    {
        this.status = status;
    }

    public Integer getStatus() 
    {
        return status;
    }

    public void setAuditTime(Date auditTime) 
    {
        this.auditTime = auditTime;
    }

    public Date getAuditTime() 
    {
        return auditTime;
    }

    public void setPushNotification(Integer pushNotification) 
    {
        this.pushNotification = pushNotification;
    }

    public Integer getPushNotification() 
    {
        return pushNotification;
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
            .append("productInfoId", getProductInfoId())
            .append("specialistInfoId", getSpecialistInfoId())
            .append("date", getDate())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("makeAnAppointmentName", getMakeAnAppointmentName())
            .append("phone", getPhone())
            .append("createUserId", getCreateUserId())
            .append("status", getStatus())
            .append("auditTime", getAuditTime())
            .append("pushNotification", getPushNotification())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("version", getVersion())
            .toString();
    }
}
