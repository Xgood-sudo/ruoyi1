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
 * 会员体检报告对象 mp_medical_examination_report
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@ApiModel(value = "会员体检报告对象")
public class MpMedicalExaminationReport extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 报告名称 */
    @Excel(name = "报告名称")
    @ApiModelProperty("报告名称")
    private String name;

    /** 报告路径 */
    @Excel(name = "报告路径")
    @ApiModelProperty("报告路径")
    private String filePath;

    /** 文件id */
    @Excel(name = "文件id")
    @ApiModelProperty("文件id")
    private Long fileId;

    /** 报告描述 */
    @Excel(name = "报告描述")
    @ApiModelProperty("报告描述")
    private String description;

    /** 用户id */
    @Excel(name = "用户id")
    @ApiModelProperty("等级名称")
    private Long userId;

    /** 体检时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "体检时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date physicalExaminationTime;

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

    public void setFilePath(String filePath) 
    {
        this.filePath = filePath;
    }

    public String getFilePath() 
    {
        return filePath;
    }

    public void setFileId(Long fileId) 
    {
        this.fileId = fileId;
    }

    public Long getFileId() 
    {
        return fileId;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    public void setPhysicalExaminationTime(Date physicalExaminationTime) 
    {
        this.physicalExaminationTime = physicalExaminationTime;
    }

    public Date getPhysicalExaminationTime() 
    {
        return physicalExaminationTime;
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
            .append("filePath", getFilePath())
            .append("fileId", getFileId())
            .append("description", getDescription())
            .append("userId", getUserId())
            .append("physicalExaminationTime", getPhysicalExaminationTime())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("version", getVersion())
            .toString();
    }
}
