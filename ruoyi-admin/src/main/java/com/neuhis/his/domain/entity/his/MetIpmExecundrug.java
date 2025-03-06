package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 非药品医嘱执行档
    */
@Data
public class MetIpmExecundrug {
    /**
    * 执行单流水号
    */
    private String execSqn;

    /**
    * 住院科室代码
    */
    private String deptCode;

    /**
    * 住院护理站代码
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
    * 项目代码
    */
    private String undrugCode;

    /**
    * 项目名称
    */
    private String undrugName;

    /**
    * 项目类别代码
    */
    private String classCode;

    /**
    * 项目类别名称
    */
    private String className;

    /**
    * 项目执行科室代码
    */
    private String execDpcd;

    /**
    * 项目执行科室名称
    */
    private String execDpnm;

    /**
    * 组合序号
    */
    private String combNo;

    /**
    * 主项标记
    */
    private String mainDrug;

    /**
    * 频次代码
    */
    private String dfqFreq;

    /**
    * 频次名称
    */
    private String dfqCexp;

    /**
    * 项目数量
    */
    private BigDecimal qtyTot;

    /**
    * 项目单位
    */
    private String stockUnit;

    /**
    * 项目单价
    */
    private BigDecimal unitPrice;

    /**
    * 要求执行时间
    */
    private Date useTime;

    /**
    * 加急标记0普通/1加急
    */
    private String emcFlag;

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
    * 确认标记 0未确认/1已确认
    */
    private String confirmFlag;

    /**
    * 确认时间
    */
    private Date confirmDate;

    /**
    * 确认人员代码
    */
    private String confirmUsercd;

    /**
    * 确认科室代码
    */
    private String confirmDeptcd;

    /**
    * 执行标记 0未执行/1已执行2终端确认科室打回护士站
    */
    private String execFlag;

    /**
    * 执行时间
    */
    private Date execDate;

    /**
    * 执行人员代码
    */
    private String execUsercd;

    /**
    * 执行科室代码
    */
    private String execDeptcd;

    /**
    * 记账标记0待记账/1已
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
    * 检查部位检体
    */
    private String itemNote;

    /**
    * 申请单号
    */
    private String applyNo;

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
    * 首日量标记1是/0否/2节假日
    */
    private String firstDay;

    /**
    * 执行单打印标记 0未打印/1已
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
    * 处方流水号
    */
    private String recipeNo;

    /**
    * 处方内流水号
    */
    private Integer sequenceNo;

    /**
    * 是否附材'1'是
    */
    private String subtblFlag;

    /**
    * 样本类型
    */
    private String labCode;

    /**
    * 检验条码号
    */
    private String labBarcode;

    /**
    * 收费发送单打印标记
    */
    private String chargePrnflag;

    /**
    * 收费发送单打印时间
    */
    private Date chargePrndate;

    /**
    * 收费发送单打印人
    */
    private String chargePrnusercd;

    /**
    * 巡回卡打印标记(用作输血输液卡打印标志)
    */
    private String circultPrnflag;
}