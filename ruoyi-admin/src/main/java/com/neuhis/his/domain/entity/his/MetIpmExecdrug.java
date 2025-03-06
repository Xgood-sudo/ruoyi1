package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 药品医嘱执行档
    */
@Data
public class MetIpmExecdrug {
    /**
    * 执行单流水号
    */
    private String execSqn;

    /**
    * 住院科室代码
    */
    private String deptCode;

    /**
    * 医嘱护理站代码
    */
    private String nurseCellCode;

    /**
    * 开立科室代码
    */
    private String listDpcd;

    /**
    * 住院流水号
    */
    private String inpatientNo;

    /**
    * 住院病历号
    */
    private String patientNo;

    /**
    * 医嘱流水号
    */
    private String moOrder;

    /**
    * 医嘱医师代号
    */
    private String docCode;

    /**
    * 医嘱医师姓名
    */
    private String docName;

    /**
    * 医嘱日期
    */
    private Date moDate;

    /**
    * 是否婴儿医嘱
    */
    private String babyFlag;

    /**
    * 婴儿序号
    */
    private Integer happenNo;

    /**
    * 项目属性
    */
    private String setItmattr;

    /**
    * 是否包含附材
    */
    private String setSubtbl;

    /**
    * 医嘱类别代码
    */
    private String typeCode;

    /**
    * 医嘱是否分解
    */
    private String decmpsState;

    /**
    * 是否计费
    */
    private String chargeState;

    /**
    * 药房是否配药
    */
    private String needDrug;

    /**
    * 打印执行单
    */
    private String prnExelist;

    /**
    * 是否打印医嘱单
    */
    private String prnMorlist;

    /**
    * 是否需要确认
    */
    private String needConfirm;

    /**
    * 药品编码
    */
    private String drugCode;

    /**
    * 药品名称
    */
    private String drugName;

    /**
    * 药品基本剂量
    */
    private BigDecimal baseDose;

    /**
    * 剂量单位
    */
    private String doseUnit;

    /**
    * 最小单位
    */
    private String minUnit;

    /**
    * 计价单位
    */
    private String priceUnit;

    /**
    * 包装数量
    */
    private Short packQty;

    /**
    * 规格
    */
    private String specs;

    /**
    * 剂型代码
    */
    private String doseModelCode;

    /**
    * 1西药/2中成/3草
    */
    private String drugType;

    /**
    * 药品性质
    */
    private String drugQuality;

    /**
    * 零售价
    */
    private BigDecimal itemPrice;

    /**
    * 1护士站常备/2扣药房
    */
    private String stockMin;

    /**
    * 组合序号
    */
    private String combNo;

    /**
    * 主药标记
    */
    private String mainDrug;

    /**
    * 用法代码
    */
    private String usageCode;

    /**
    * 用法名称
    */
    private String useName;

    /**
    * 用法英文缩写
    */
    private String englishAb;

    /**
    * 频次代码
    */
    private String frequencyCode;

    /**
    * 频次名称
    */
    private String frequencyName;

    /**
    * 每次剂量
    */
    private BigDecimal doseOnce;

    /**
    * 付数
    */
    private BigDecimal useDays;

    /**
    * 药品用量
    */
    private BigDecimal qtyTot;

    /**
    * 要求执行时间
    */
    private Date useTime;

    /**
    * 取药药房
    */
    private String pharmacyCode;

    /**
    * 执行科室
    */
    private String execDpcd;

    /**
    * 1有效/0作废
    */
    private String validFlag;

    /**
    * 作废时间
    */
    private Date validDate;

    /**
    * 作废人代码
    */
    private String validUsercd;

    /**
    * 0不需发送/1集中发送/2分散发送/3已配药
    */
    private String drugedFlag;

    /**
    * 配药时间
    */
    private Date drugedDate;

    /**
    * 配药人员代码
    */
    private String drugedUsercd;

    /**
    * 配药科室代码
    */
    private String drugedDeptcd;

    /**
    * 0未打印/1已打印
    */
    private String prnFlag;

    /**
    * 打印日期
    */
    private Date prnDate;

    /**
    * 打印人员代码
    */
    private String prnUsercd;

    /**
    * 打印科室代码
    */
    private String prnDeptcd;

    /**
    * 配药单组别代码
    */
    private String setCode;

    /**
    * 配药单号
    */
    private String setSeqn;

    /**
    * 0待执行/1已
    */
    private String execFlag;

    /**
    * 执行时间
    */
    private Date execDate;

    /**
    * 执行护士代码
    */
    private String execUsercd;

    /**
    * 执行科室代码
    */
    private String execDeptcd;

    /**
    * 0未打印/1已 - 输液卡
    */
    private String execPrnflag;

    /**
    * 执行单打印时间
    */
    private Date execPrndate;

    /**
    * 执行单打印人员
    */
    private String execPrnusercd;

    /**
    * 记账标记
    */
    private String chargeFlag;

    /**
    * 记账时间
    */
    private Date chargeDate;

    /**
    * 记账人代码
    */
    private String chargeUsercd;

    /**
    * 记账科室代码
    */
    private String chargeDeptcd;

    /**
    * 处方流水号
    */
    private String recipeNo;

    /**
    * 处方内流水号
    */
    private Integer sequenceNo;

    /**
    * 医嘱说明
    */
    private String moNote1;

    /**
    * 备注
    */
    private String moNote2;

    /**
    * 分解时间
    */
    private Date decoDate;

    /**
    * 收费发送单打印标记
    */
    private String chargePrnflag;

    /**
    * 收费发送单打印日期
    */
    private Date chargePrndate;

    /**
    * 收费发送单打印人员
    */
    private String chargePrnusercd;

    /**
    * 巡回卡打印标记
    */
    private String circultPrnflag;

    /**
    * 是否需配液 ‘1’ 是 0 否
    */
    private String compoundFlag;

    /**
    * 是否配液已执行 1 是 0 否
    */
    private String compoundExec;

    /**
    * 配液执行人
    */
    private String compoundOper;

    /**
    * 配液科室
    */
    private String compoundDept;

    /**
    * 配液时间
    */
    private Date compoundDate;

}