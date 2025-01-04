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
 * 专家信息对象 mp_specialist_info
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Data
@ToString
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

    /** 职级 */
    @Excel(name = "职级")
    @ApiModelProperty("职级")
    private String infos;

    /** 简介 */
    @Excel(name = "简介")
    @ApiModelProperty("简介")
    private String description;

    /** 简介 */
    @Excel(name = "擅长")
    @ApiModelProperty("擅长")
    private String beGoodAt;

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

}
