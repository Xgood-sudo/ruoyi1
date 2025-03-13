package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 护士站药品执行确认记录,PDA用
 */
@Data
public class MetNuiExerecord {
    /**
     * 执行单流水号
     */
    private String execSqn;

    /**
     * 住院流水号
     */
    private String inpatientNo;

    /**
     * 条码号
     */
    private String barcode;

    /**
     * 执行状态0录入1开始执行2结束执行
     */
    private String exeState;

    /**
     * 执行单类别1药品2非药品
     */
    private String billType;

    /**
     * 配液时间
     */
    private Date inTime;

    /**
     * 配液
     */
    private String inOper;

    /**
     * 开始执行时间
     */
    private Date bgTime;

    /**
     * 开始执行操作员
     */
    private String bgOper;

    /**
     * 结束执行时间
     */
    private Date endTime;

    /**
     * 结束执行操作员
     */
    private String endOper;

    /**
     * 执行单类型
     */
    private String exeType;

    /**
     * 执行单使用时间
     */
    private Date useTime;

    /**
     * 执行单名称，药品名称
     */
    private String execName;

    /**
     * 用法名称
     */
    private String useName;

    /**
     * 总量
     */
    private BigDecimal qtyTot;

    /**
     * 频次
     */
    private String fqName;

    /**
     * 每次量
     */
    private BigDecimal doseOnce;

    /**
     * 单位
     */
    private String doseUnit;

    /**
     * 开始人姓名
     */
    private String bgName;

    /**
     * 结束人姓名
     */
    private String endName;

    private String conFlag;

    /**
     * 多路标志
     */
    private String mulFlag;

    private String workRemind;

    private Short esttime;

    /**
     * 有效标志，3表示pda已经操作，
     */
    private String validFlag;

    private Date modifyDate;

    /**
     * 单路标志
     */
    private String singleFlag;

    /**
     * 路数
     */
    private String mulCount;

    private String hisExeTypeCode;

    private String hisExeTypeName;

    private String endFlag;

    /**
     * 目前存HIS执行单表中的Comb_No
     */
    private String hisOrderNo;

    private String hisOrderSeq;

    /**
     * 中止时，新生成一条数据，同时将之前的记录的主键保存在此字段中
     */
    private String oldExecSqn;

    /**
     * 滴数
     */
    private String execBillSpeed;

    /**
     * 单位
     */
    private String execBillSpeedUnit;

    /**
     * 规格
     */
    private String specs;

    /**
     * 关联护理记录单标志0未关联，1已关联
     */
    private String nurserecordFlag;

    /**
     * 备注
     */
    private String remark;

    private String extendData1;

    private String extendData2;

    private String extendData3;

    private String extendData4;

    private Date recTime;
    private String recOper1;
    private String recOperName1;
    private String recOper2;
    private String recOperName2;
    private Date exeTime;
    private String exeOper1;
    private String exeOperName1;
    private String exeOper2;
    private String exeOperName2;


}