package com.ruoyi.xnlmp.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 收藏信息对象 mp_collect_info
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Data
@ToString
@ApiModel("收藏")
public class MpCollectInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 项目id */
    @ApiModelProperty("收藏的项目id")
    @Excel(name = "项目id")
    private Long itemId;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 1 产品  2 专家 */
    @Excel(name = "1 产品  2 专家  3 栏目")
    @ApiModelProperty("收藏项目分类  1 产品  2 专家  3 栏目")
    private Long type;


    /** 版本号 */
    @Excel(name = "版本号")
    private Long version;
}
