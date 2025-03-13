package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 非药品信息表
    */
@Data
public class FinComUndruginfo {
    /**
    * 非药品编码
    */
    private String itemCode;

    /**
    * 非药品名称
    */
    private String itemName;

    /**
    * 系统类别
    */
    private String sysClass;

    /**
    * 最小费用代码
    */
    private String feeCode;

    /**
    * 输入码
    */
    private String inputCode;

    /**
    * 拼音码
    */
    private String spellCode;

    /**
    * 五笔
    */
    private String wbCode;

    /**
    * 国家编码
    */
    private String gbCode;

    /**
    * 国际标准代码
    */
    private String internationalCode;

    /**
    * 三甲价
    */
    private BigDecimal unitPrice;

    /**
    * 儿童价
    */
    private BigDecimal unitPrice1;

    /**
    * 特诊价
    */
    private BigDecimal unitPrice2;

    /**
    * 单价2
    */
    private BigDecimal unitPrice3;

    /**
    * 单价2
    */
    private BigDecimal unitPrice4;

    /**
    * 急诊加成比例
    */
    private BigDecimal emergScale;

    /**
    * 单位
    */
    private String stockUnit;

    /**
    * 省限制          0不限制 1限制
    */
    private String specialFlag;

    /**
    * 市限制          0不限制 1限制
    */
    private String specialFlag1;

    /**
    * 自费项目        0假 1真
    */
    private String specialFlag2;

    /**
    * 特定治疗项目        0假 1真
    */
    private String specialFlag3;

    /**
    * 中山一：是否强制出单
    */
    private String specialFlag4;

    /**
    * 计划生育标记 0假 1真
    */
    private String familyPlane;

    /**
    * 禁止开立项目
    */
    private String specialItem;

    /**
    * 甲乙类标志 1 甲 2 乙
    */
    private String itemGrade;

    /**
    * 确认标志  0 不需要确认 1 需要确认
    */
    private String confirmFlag;

    /**
    * 有效性标识 1 在用 0停用 2 废弃
    */
    private String validState;

    /**
    * 规格
    */
    private String specs;

    /**
    * 执行科室
    */
    private String exedeptCode;

    /**
    * 设备编号 用 | 区分
    */
    private String facilityNo;

    /**
    * 默认检查部位
    */
    private String defaultSample;

    /**
    * 手术编码
    */
    private String operateCode;

    /**
    * 手术分类
    */
    private String operateKind;

    /**
    * 手术规模
    */
    private String operateType;

    /**
    * 是否有物资项目与之对照(1有，0没有)
    */
    private String collateFlag;

    /**
    * 备注
    */
    private String mark;

    /**
    * 操作员
    */
    private String operCode;

    /**
    * 操作日期
    */
    private Date operDate;

    /**
    * 样本分类(开立检验项目时使用)
    */
    private String diseaseClass;

    /**
    * 专科名称(开立检验项目时使用)
    */
    private String specialDept;

    /**
    * 是否需要打印知情同意书（0需要，1不需要）
    */
    private String consentFlag;

    /**
    * 病史及检查(开立检查申请单时使用)
    */
    private String mark1;

    /**
    * 检查要求(开立检查申请单时使用)
    */
    private String mark2;

    /**
    * 注意事项(开立检查申请单时使用)
    */
    private String mark3;

    /**
    * 检查申请单名称
    */
    private String mark4;

    /**
    * 是否需要预约 1 需要 0 不需要
    */
    private String needbespeak;

    /**
    * 项目范围
    */
    private String itemArea;

    /**
    * 项目例外
    */
    private String itemNoarea;

    /**
    * 单位标识(0,明细; 1,组套)
    */
    private String unitflag;

    /**
    * 适用范围 0 全部  1 门诊 2住院   具体解释看常数维护 APPLICABILITYAREA
    */
    private String applicabilityarea;

    /**
    * 医保类型  - 西安
    */
    private String siType;

    /**
    * 医保限量  - 西安
    */
    private BigDecimal siLimit;

    /**
    * 特殊手术
    */
    private String specOperation;

    /**
    * 合疗类型
    */
    private String hlType;

    /**
    * 合疗限量
    */
    private BigDecimal hlLimit;

    /**
    * 是否急诊
    */
    private String specialFlag5;

    private String uploadFlag;

    /**
    * 注意事项(检查、检验项目说明信息)
    */
    private String mark5;

    /**
    * 适应症(检查、检验项目说明信息)
    */
    private String mark6;

    /**
    * 作用(检查、检验项目说明信息)
    */
    private String mark7;

    /**
    * 手术级别(对应常数OPSLevl)
    */
    private String operateLevel;

    /**
    * 手术切口类型(对应常数OPSIncision)
    */
    private String operateIncision;

    /**
    * 手术麻醉方式
    */
    private String operateAnestype;

    /**
    * 允许开立科室
    */
    private String opsapplydept;

    /**
    * 适用年龄范围
    */
    private String agerange;

    /**
    * 适用性别范围
    */
    private String sexrange;

    /**
    * 温馨提示，用做门诊计费清单小票给患者提示
    */
    private String tips;


}