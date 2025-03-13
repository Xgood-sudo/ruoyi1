package com.neuhis.his.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 接口字段引射关系对象 biz_api_field_mapping
 * 
 * @author zhangbin
 * @date 2024-06-13
 */
@Data
public class BizApiFieldMapping extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long mappingId;

    /** API */
    @Excel(name = "API名称")
    private String apiName;

    /** API */
    @Excel(name = "API编码")
    private String apiCode;

    /** 字段编码 */
    @Excel(name = "字段编码")
    private String fieldCode;

    /** 字段名称 */
    @Excel(name = "字段名称")
    private String fieldName;

    /** 字段说明 */
    private String fieldComment;

    /** 数据库字段 */
    private String dbColumn;

    /** 数据库字段类型 */
    private String dbColumnType;

    /** 字段排序 */
    @Excel(name = "字段排序")
    private Long sortNum;

    /** 操作日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "操作日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operDate;

    /** 有效性 */
    @Excel(name = "有效性")
    private Integer validFlag;


}
