package com.neuhis.his.domain.entity;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 存储过程对象 biz_procedure
 * 
 * @author zhangbin
 * @date 2023-08-23
 */
@Data
public class BizProcedure extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 存储过程用户 */
    @Excel(name = "存储过程用户")
    private String procedureUser;

    /** 存储过程名称(中) */
    @Excel(name = "存储过程名称(中)")
    private String procedureName;

    /** 存储过程名称(英) */
    @Excel(name = "存储过程名称(英)")
    private String procedureNameEn;

    /** 存储过程描述 */
    private String procedureDesc;

    /** 参数1 */
    private String param1;

    /** 参数类型1 */
    private String paramType1;

    /** 参数2 */
    private String param2;

    /** 参数类型2 */
    private String paramType2;

    /** 参数3 */
    private String param3;

    /** 参数类型3 */
    private String paramType3;

    /** 参数4 */
    private String param4;

    /** 参数类型4 */
    private String paramType4;

    /** 参数5 */
    private String param5;

    /** 参数类型5 */
    private String paramType5;

    /** 出参数1 */
    private String outParam1;

    /** 出参数类型1 */
    private String outParamType1;

    /** 排序 */
    private Long orderNum;

}
