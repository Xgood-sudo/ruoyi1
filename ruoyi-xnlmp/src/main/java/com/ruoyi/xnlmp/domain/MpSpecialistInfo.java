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
 * 专家信息对象 mp_specialist_info
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@ApiModel(value = "专家信息对象")
public class MpSpecialistInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 姓名 */
    @ApiModelProperty("姓名")
    @Excel(name = "姓名")
    private String name;

    /** 头像 */
    @ApiModelProperty("头像")
    @Excel(name = "头像")
    private String avatar;

    /** 职位 */
    @Excel(name = "职位")
    @ApiModelProperty("职位")
    private Long position;

    /** 简介 */
    @Excel(name = "简介")
    @ApiModelProperty("简介")
    private String description;

    /** 标签 */
    @Excel(name = "标签")
    @ApiModelProperty("标签")
    private String tag;

    /** 专家介绍图片 */
    @Excel(name = "专家介绍图片")
    @ApiModelProperty("专家介绍图片")
    private Long fileId;

    /** 专家介绍图片路径 */
    @Excel(name = "专家介绍图片路径")
    @ApiModelProperty("专家介绍图片路径")
    private String filePath;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty("修改时间")
    private Date upateTime;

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

    public void setAvatar(String avatar) 
    {
        this.avatar = avatar;
    }

    public String getAvatar() 
    {
        return avatar;
    }

    public void setPosition(Long position) 
    {
        this.position = position;
    }

    public Long getPosition() 
    {
        return position;
    }

    public void setDescription(String description) 
    {
        this.description = description;
    }

    public String getDescription() 
    {
        return description;
    }

    public void setTag(String tag) 
    {
        this.tag = tag;
    }

    public String getTag() 
    {
        return tag;
    }

    public void setFileId(Long fileId) 
    {
        this.fileId = fileId;
    }

    public Long getFileId() 
    {
        return fileId;
    }

    public void setFilePath(String filePath) 
    {
        this.filePath = filePath;
    }

    public String getFilePath() 
    {
        return filePath;
    }

    public void setUpateTime(Date upateTime) 
    {
        this.upateTime = upateTime;
    }

    public Date getUpateTime() 
    {
        return upateTime;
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
            .append("avatar", getAvatar())
            .append("position", getPosition())
            .append("description", getDescription())
            .append("tag", getTag())
            .append("fileId", getFileId())
            .append("filePath", getFilePath())
            .append("createTime", getCreateTime())
            .append("upateTime", getUpateTime())
            .append("version", getVersion())
            .toString();
    }
}
