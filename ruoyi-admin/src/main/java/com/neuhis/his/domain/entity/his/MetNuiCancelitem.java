package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 病区退费申请表
 */
@Data
public class MetNuiCancelitem {
    /**
     * 申请流水号
     */
    private String applyNo;

    /**
     * 申请单据号
     */
    private String billCode;

    /**
     * 住院流水号
     */
    private String inpatientNo;

    /**
     * 患者姓名
     */
    private String name;

    /**
     * 是否婴儿用药 0 不是 1 是
     */
    private String babyFlag;

    /**
     * 患者所在科室
     */
    private String deptCode;

    /**
     * 所在病区
     */
    private String nurseCellCode;

    /**
     * 药品标志,1药品/2非药
     */
    private String drugFlag;

    /**
     * 项目编码
     */
    private String itemCode;

    /**
     * 项目名称
     */
    private String itemName;

    /**
     * 规格
     */
    private String specs;

    /**
     * 零售价
     */
    private BigDecimal salePrice;

    /**
     * 申请退药数量（乘以付数后的总数量）
     */
    private BigDecimal quantity;

    /**
     * 付数
     */
    private Short days;

    /**
     * 计价单位
     */
    private String priceUnit;

    /**
     * 执行科室
     */
    private String execDpcd;

    /**
     * 操作员编码
     */
    private String operCode;

    /**
     * 操作时间
     */
    private Date operDate;

    /**
     * 操作员所在科室
     */
    private String operDpcd;

    /**
     * 对应收费明细处方号
     */
    private String recipeNo;

    /**
     * 对应处方内流水号
     */
    private Integer sequenceNo;

    /**
     * 确认单号
     */
    private String billNo;

    /**
     * 退药确认标识 0未确认/1确认
     */
    private String confirmFlag;

    /**
     * 确认科室代码
     */
    private String confirmDpcd;

    /**
     * 确认人编码
     */
    private String confirmCode;

    /**
     * 确认时间
     */
    private Date confirmDate;

    /**
     * 退费标识 0未退费/1退费/2作废
     */
    private String chargeFlag;

    /**
     * 退费确认人
     */
    private String chargeCode;

    /**
     * 退费确认时间
     */
    private Date chargeDate;

    /**
     * 1 包装 单位 0, 最小单位
     */
    private String extFlag3;

    /**
     * 数量[22]
     */
    private BigDecimal qty;

    /**
     * 组套代码
     */
    private String packageCode;

    /**
     * 组套名称
     */
    private String packageName;

    /**
     * 退费原因
     */
    private String backreason;

    /**
     * 预留字段1 A护士长 B科主任  R-核算办 Y医技科室
     */
    private String extFlag1;

    /**
     * 预留字段2  R-核算办
     */
    private String extFlag2;

    /**
     * 退费审核-护士长
     */
    private String auditOper1;

    /**
     * 退费审核-护士长
     */
    private Date auditDate1;

    /**
     * 退费审核-科主任
     */
    private String auditOper2;

    /**
     * 退费审核-科主任
     */
    private Date auditDate2;

    /**
     * 退费审核-核算办
     */
    private String auditOper3;

    /**
     * 退费审核-核算办
     */
    private Date auditDate3;

}