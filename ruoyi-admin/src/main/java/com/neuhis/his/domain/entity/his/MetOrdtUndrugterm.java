package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 诊疗术语
 */
@Data
public class MetOrdtUndrugterm {
    /**
    * 术语ID
    */
    private String termId;

    /**
    * 记录术语所属哪种术语类型：
在医生开立医嘱时，医生确定术语类型，系统根据此字段筛选出该类型的术语
    */
    private String termClassId;

    /**
    * 术语类型名称
    */
    private String termClassName;

    /**
    * 名称
    */
    private String termName;

    /**
    * 规格
    */
    private String specs;

    /**
    * 应用范围e(0全院，1门诊，2住院)
    */
    private String visitType;

    /**
    * 有效性标记
    */
    private String validFlag;

    /**
    * 顺序号
    */
    private Integer sortNo;

    /**
    * 参考价格
    */
    private BigDecimal priceRef;

    /**
    * 是否需要收费
    */
    private String chargeFlag;

    /**
    * 用于标记该术语中的物价是否需要到相应科室划价
    */
    private String pricingFlag;

    /**
    * 医生开医嘱时，系统通过此字段判断是否提示医生要求患者填写知情同意书
    */
    private String consentFlag;

    /**
    * 造影剂
    */
    private String druginFlag;

    /**
    * 是否需要终端确认（0不需要确认，1需要确认）
    */
    private String confirmFlag;

    /**
    * 性别限制
    */
    private String sexLimit;

    /**
    * 备注
    */
    private String memo;

    /**
    * 医生开立医嘱用到此术语时，系统提示给医生的信息
    */
    private String docmoTip;

    /**
    * 可用执行科室范围，供医生开立医嘱和护士接收医嘱管理执行档时选择执行科室
    */
    private String execDepts;

    /**
    * 默认执行科室类型e(0登录科室、1患者所在科室)
    */
    private String defdeptType;

    /**
    * 申请单类型c
    */
    private String sheetType;

    /**
    * 病情标识e(0正常、1病重、2病危)
    */
    private String criticalState;

    /**
    * 护理级别标识e(LV1一级护理、LV2二级护理、LV3三级护理、LVS特级护理)
    */
    private String nurseGrade;

    /**
    * 检验测定时间
    */
    private String labTime;

    /**
    * 检验可用样本编码s
    */
    private String labSpecimens;

    /**
    * 检验可用试管s
    */
    private String labTubes;

    /**
    * 检验可用设备s
    */
    private String labMachines;

    /**
    * 检验类别c
    */
    private String labClass;

    /**
    * 物价是否审批
    */
    private String fincheckFlag;

    /**
    * 拼音码
    */
    private String spellCode;

    /**
    * 五笔码
    */
    private String wbCode;

    /**
    * 自定义码
    */
    private String customCode;

    /**
    * 对照码
    */
    private String mappingCode;

    /**
    * 简称
    */
    private String shortName;

    /**
    * 简称拼音码
    */
    private String shortSpell;

    /**
    * 简称五笔码
    */
    private String shortWb;

    /**
    * 别名
    */
    private String nickName;

    /**
    * 别名拼音码
    */
    private String nickSpell;

    /**
    * 别名五笔码
    */
    private String nickWb;

    /**
    * 扩展字段1
    */
    private String extData1;

    /**
    * 扩展字段2
    */
    private String extData2;

    /**
    * 扩展字段3
    */
    private String extData3;

    /**
    * 扩展字段4
    */
    private String extData4;

    /**
    * 扩展字段5
    */
    private String extData5;

    /**
    * 扩展字段6
    */
    private String extData6;

    /**
    * 扩展字段7
    */
    private String extData7;

    /**
    * 扩展字段8
    */
    private String extData8;

    /**
    * 扩展字段9
    */
    private String extData9;

    /**
    * 扩展字段10
    */
    private String extData10;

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

    /**
    * 医保类别
    */
    private String siGrade;

    /**
    * 英文名
    */
    private String englishName;

    /**
    * 单位
    */
    private String unit;


}