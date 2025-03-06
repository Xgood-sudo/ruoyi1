package com.neuhis.his.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.enums.DataSourceType;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 接口信息对象 biz_api
 * 
 * @author zhangbin
 * @date 2024-06-13
 */
@Data
public class BizApi extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long apiId;

    /** 系统 */
    @Excel(name = "系统编码")
    private String systemCode;

    /** 系统 */
    @Excel(name = "系统名称")
    private String systemName;

    /** API编码 */
    @Excel(name = "API编码")
    private String apiCode;

    /** API名称 */
    @Excel(name = "API名称")
    private String apiName;

    /** API请求URL */
    @Excel(name = "API请求URL")
    private String apiUrl;

    /** 表名称 */
    @Excel(name = "表名称")
    private String apiTableName;

    /** 主键字段 */
    @Excel(name = "主键字段")
    private String apiPkColumn;

    /** SQL */
    @Excel(name = "SQL")
    private String apiSql;

    /** 排序 */
    @Excel(name = "排序")
    private Long sortNum;

    /** 有效性 */
    @Excel(name = "有效性")
    private Integer validFlag;

    /** 有效性 */
    @Excel(name = "是否自动推送")
    private Integer isAutoPush;

    /** 操作时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "操作时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operDate;

    /**
     * Robin 2024-7-3
     * {@link DataSourceType}
     */
    private String Db;

    /** 是否业务主表 */
    @Excel(name = "是否业务主表")
    private String IsRelatedMasterTable;
}
