package com.neuhis.his.domain.entity;

import java.math.BigDecimal;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 电子申请单对象 biz_elec_app
 * 
 * @author zhangbin
 * @date 2024-05-27
 */
@Data
public class BizElecApp extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    @Excel(name = "ID")
    private Long id;

    /** 科室 */
    @Excel(name = "科室")
    private String depttype;

    /** 术语名称 */
    @Excel(name = "术语编码")
    private String shuyuCode;

    /** 复合项目 */
    private Integer ztFlag;

    /** 术语名称 */
    @Excel(name = "术语名称")
    private String shuyu;

    /** 物价编码 */
    @Excel(name = "物价编码")
    private String wujiaCode;

    /** 物价名称 */
    @Excel(name = "物价名称")
    private String wujia;

    /** 物价数量 */
    private String wujiaNum;

    /** 价格 */
    private String price;

    /** 价格2 */
    @Excel(name = "价格")
    private BigDecimal price2;

    /** 电子申请单类型编码 */
    private String billTypeCode;

    /** 电子申请单类型 */
    @Excel(name = "电子申请单类型")
    private String billtype;

    /** 检查方法编码 */
    @Excel(name = "检查方法编码")
    private String methodCode;

    /** 检查方法 */
    @Excel(name = "检查方法")
    private String method;

    /** 大部位编码 */
    @Excel(name = "大部位编码")
    private String bigCode;

    /** 大部位 */
    @Excel(name = "大部位")
    private String big;

    /** 执行部位编码 */
    @Excel(name = "执行部位编码")
    private String smallCode;

    /** 小部位 */
    @Excel(name = "小部位")
    private String small;

    /** 自定义编码 */
    @Excel(name = "自定义编码")
    private String zdyCode;

    /** 最小费用编码 */
    @Excel(name = "最小费用编码")
    private String minFeeCode;

    /** 最小费用 */
    @Excel(name = "最小费用")
    private String minFee;

    /** 自定义编码 */
    @Excel(name = "执行科室")
    private String execDept;

    /** 审核状态：1：通过，0：未通过 */
    @Excel(name = "审核状态")
    private Integer validFlag;

    /** 状态 */
    private Integer status;

    /** 是否上线 */
    @Excel(name = "是否上线")
    private Integer onLine;

    private Integer searchCode;

    private Integer smallNum=0;

    private Integer methodNum=0;
}
