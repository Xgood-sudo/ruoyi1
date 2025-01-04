package com.ruoyi.xnlmp.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 专家信息对象 mp_specialist_info
 *
 * @author ruoyi
 * @date 2024-12-14
 */
@Data
@ApiModel(value = "专家信息对象")
public class MpSpecialistInfoVO {
    private static final long serialVersionUID = 1L;

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 姓名
     */
    @ApiModelProperty("姓名")
    @Excel(name = "姓名")
    private String name;

    /**
     * 头像
     */
    @ApiModelProperty("头像")
    @Excel(name = "头像")
    private String avatar;

    /**
     * 职位
     */
    @Excel(name = "职位")
    @ApiModelProperty("职位")
    private String position;

    /**
     * 简介
     */
    @Excel(name = "简介")
    @ApiModelProperty("简介")
    private String description;

    /**
     * 标签
     */
    @Excel(name = "标签")
    @ApiModelProperty("标签")
    private List<String> tag;

    /**
     * 专家介绍图片路径
     */
    @Excel(name = "专家介绍图片路径")
    @ApiModelProperty("专家介绍图片路径")
    private String filePath;

}
