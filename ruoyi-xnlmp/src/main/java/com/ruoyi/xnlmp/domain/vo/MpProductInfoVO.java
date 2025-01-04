package com.ruoyi.xnlmp.domain.vo;

import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import com.ruoyi.xnlmp.domain.MpFile;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.ToString;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 产品信息对象 mp_product_info
 * 
 * @author ruoyi
 * @date 2024-12-14
 */
@Data
@ToString
@ApiModel(value = "产品信息对象")
public class MpProductInfoVO
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 产品名称 */
    @Excel(name = "产品名称")
    @ApiModelProperty("产品名称")
    private String name;

    /** 产品描述 */
    @Excel(name = "产品描述")
    @ApiModelProperty("产品描述")
    private String description;

    /** 内容 */
    @Excel(name = "产品内容")
    @ApiModelProperty("产品内容")
    private String content;

    /** 价格 */
    @Excel(name = "价格")
    @ApiModelProperty("价格")
    private String amount;

    @ApiModelProperty("图标")
    private String imgUrl;

    @ApiModelProperty("购买人数")
    private Integer buyersNum;

    //轮播图
    @ApiModelProperty("轮播图")
    private List<String> swiperList;

}
