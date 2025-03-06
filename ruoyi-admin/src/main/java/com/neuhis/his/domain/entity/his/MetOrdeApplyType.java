package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.util.Date;

/**
 * 申请单类型
 */
@Data
public class MetOrdeApplyType {
    /**
    * 申请单类型ID，（EXAMSHEETTYPE）
    */
    private String applyTypeId;

    private String applyTypeName;

    /**
    * 流程类别e
    */
    private String flowClass;

    /**
    * 打印标识
    */
    private String printFlag;

    /**
    * 类型大类E，1 放射 2 超声 3 病理 4 一般检查
    */
    private String sheetTypeClass;

    /**
    * 门诊模板类型
    */
    private String opModelType;

    /**
    * 住院模板类型
    */
    private String ipModelType;

    /**
    * 创建日期
    */
    private Date createDate;

    /**
    * 操作员编码
    */
    private String operCode;

    /**
    * 操作日期
    */
    private Date operDate;
}