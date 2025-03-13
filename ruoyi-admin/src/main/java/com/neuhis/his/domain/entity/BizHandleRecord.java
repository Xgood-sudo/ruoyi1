package com.neuhis.his.domain.entity;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 任务调度记录对象 biz_handle_record
 * 
 * @author zhangbin
 * @date 2023-08-25
 */
public class BizHandleRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long handleId;

    /** 类型 */
    @Excel(name = "类型")
    private String handleType;

    /** 处理日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "处理日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date handleDate;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startTime;

    /** 结束时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endTime;

    /** 处理状态，0：未处理。1：已处理，2：处理出错 */
    @Excel(name = "处理状态，0：未处理。1：已处理，2：处理出错")
    private Integer handleStatus;

    /** 处理结果描述 */
    @Excel(name = "处理结果描述")
    private String handleMsg;

    /** 扩展字段 */
    @Excel(name = "扩展字段")
    private String ext1;

    /** 扩展字段 */
    @Excel(name = "扩展字段")
    private String ext2;

    /** 扩展字段 */
    @Excel(name = "扩展字段")
    private String ext3;

    /** 扩展字段 */
    @Excel(name = "扩展字段")
    private String ext4;

    /** 扩展字段 */
    @Excel(name = "扩展字段")
    private String ext5;

    public void setHandleId(Long handleId) 
    {
        this.handleId = handleId;
    }

    public Long getHandleId() 
    {
        return handleId;
    }
    public void setHandleType(String handleType) 
    {
        this.handleType = handleType;
    }

    public String getHandleType() 
    {
        return handleType;
    }
    public void setHandleDate(Date handleDate) 
    {
        this.handleDate = handleDate;
    }

    public Date getHandleDate() 
    {
        return handleDate;
    }
    public void setStartTime(Date startTime) 
    {
        this.startTime = startTime;
    }

    public Date getStartTime() 
    {
        return startTime;
    }
    public void setEndTime(Date endTime) 
    {
        this.endTime = endTime;
    }

    public Date getEndTime() 
    {
        return endTime;
    }
    public void setHandleStatus(Integer handleStatus)
    {
        this.handleStatus = handleStatus;
    }

    public Integer getHandleStatus()
    {
        return handleStatus;
    }
    public void setHandleMsg(String handleMsg) 
    {
        this.handleMsg = handleMsg;
    }

    public String getHandleMsg() 
    {
        return handleMsg;
    }
    public void setExt1(String ext1) 
    {
        this.ext1 = ext1;
    }

    public String getExt1() 
    {
        return ext1;
    }
    public void setExt2(String ext2) 
    {
        this.ext2 = ext2;
    }

    public String getExt2() 
    {
        return ext2;
    }
    public void setExt3(String ext3) 
    {
        this.ext3 = ext3;
    }

    public String getExt3() 
    {
        return ext3;
    }
    public void setExt4(String ext4) 
    {
        this.ext4 = ext4;
    }

    public String getExt4() 
    {
        return ext4;
    }
    public void setExt5(String ext5) 
    {
        this.ext5 = ext5;
    }

    public String getExt5() 
    {
        return ext5;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("handleId", getHandleId())
            .append("handleType", getHandleType())
            .append("handleDate", getHandleDate())
            .append("startTime", getStartTime())
            .append("endTime", getEndTime())
            .append("handleStatus", getHandleStatus())
            .append("handleMsg", getHandleMsg())
            .append("ext1", getExt1())
            .append("ext2", getExt2())
            .append("ext3", getExt3())
            .append("ext4", getExt4())
            .append("ext5", getExt5())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .toString();
    }
}
