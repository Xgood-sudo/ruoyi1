package com.ruoyi.xnlmp.domain;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 专家标签对象 mp_sepcialist_label
 * 
 * @author ruoyi
 * @date 2024-12-17
 */
@ApiModel(value = "专家标签对象")
public class MpSepcialistLabel extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 标签id */
    @Excel(name = "标签id")
    @ApiModelProperty("标签id")
    private String sepcialistLabelId;

    /** 专家id */
    @ApiModelProperty("专家id")
    @Excel(name = "专家id")
    private Long sepcialistInfoId;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long version;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }

    public String getSepcialistLabelId() {
        return sepcialistLabelId;
    }

    public void setSepcialistLabelId(String sepcialistLabelId) {
        this.sepcialistLabelId = sepcialistLabelId;
    }

    public void setSepcialistInfoId(Long sepcialistInfoId)
    {
        this.sepcialistInfoId = sepcialistInfoId;
    }

    public Long getSepcialistInfoId() 
    {
        return sepcialistInfoId;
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
            .append("sepcialistLabelId", getSepcialistLabelId())
            .append("sepcialistInfoId", getSepcialistInfoId())
            .append("createTime", getCreateTime())
            .append("updateTime", getUpdateTime())
            .append("version", getVersion())
            .toString();
    }
}
