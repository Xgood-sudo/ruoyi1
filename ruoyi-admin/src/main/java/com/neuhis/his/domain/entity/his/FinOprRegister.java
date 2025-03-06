package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 挂号主表
 */
@Data
public class FinOprRegister {
    /**
     * 门诊号/发票号
     */
    private String clinicCode;

    /**
     * 交易类型,1正交易，2反交易
     */
    private String transType;

    /**
     * 就诊卡号
     */
    private String cardNo;

    /**
     * 挂号日期
     */
    private Date regDate;

    /**
     * 午别
     */
    private String noonCode;

    /**
     * 姓名
     */
    private String name;

    /**
     * 身份证号
     */
    private String idenno;

    /**
     * 性别
     */
    private String sexCode;

    /**
     * 出生日
     */
    private Date birthday;

    /**
     * 联系电话
     */
    private String relaPhone;

    /**
     * 地址
     */
    private String address;

    /**
     * 证件类型
     */
    private String cardType;

    /**
     * 结算类别号
     */
    private String paykindCode;

    /**
     * 结算类别名称
     */
    private String paykindName;

    /**
     * 合同号
     */
    private String pactCode;

    /**
     * 合同单位名称
     */
    private String pactName;

    /**
     * 医疗证号
     */
    private String mcardNo;

    /**
     * 挂号级别
     */
    private String reglevlCode;

    /**
     * 挂号级别名称
     */
    private String reglevlName;

    /**
     * 科室号
     */
    private String deptCode;

    /**
     * 科室名称
     */
    private String deptName;

    /**
     * 排班序号
     */
    private String schemaNo;

    /**
     * 每日顺序号
     */
    private Integer orderNo;

    /**
     * 看诊序号
     */
    private Integer seeno;

    /**
     * 看诊开始时间
     */
    private Date beginTime;

    /**
     * 看诊结束时间
     */
    private Date endTime;

    /**
     * 医师代号
     */
    private String doctCode;

    /**
     * 医师姓名
     */
    private String doctName;

    /**
     * 挂号收费标志 1是/0否
     */
    private String ynregchrg;

    /**
     * 发票号
     */
    private String invoiceNo;

    /**
     * 处方号
     */
    private String recipeNo;

    /**
     * 0现场挂号/1预约挂号/2特诊挂号
     */
    private String ynbook;

    /**
     * 1初诊/0复诊
     */
    private String ynfr;

    /**
     * 1加号/0正常
     */
    private String appendFlag;

    /**
     * 挂号费
     */
    private BigDecimal regFee;

    /**
     * 检查费
     */
    private BigDecimal chckFee;

    /**
     * 诊察费
     */
    private BigDecimal diagFee;

    /**
     * 附加费
     */
    private BigDecimal othFee;

    /**
     * 自费金额
     */
    private BigDecimal ownCost;

    /**
     * 报销金额
     */
    private BigDecimal pubCost;

    /**
     * 自付金额
     */
    private BigDecimal payCost;

    /**
     * 0退费,1有效,2作废
     */
    private String validFlag;

    /**
     * 操作员代码
     */
    private String operCode;

    /**
     * 操作时间
     */
    private Date operDate;

    /**
     * 作废人
     */
    private String cancelOpcd;

    /**
     * 作废时间
     */
    private Date cancelDate;

    /**
     * 医疗类别：0 职工，1居民
     */
    private String medicalType;

    /**
     * 疾病代码
     */
    private String icdCode;

    /**
     * 审批人
     */
    private String examCode;

    /**
     * 审批时间
     */
    private Date examDate;

    /**
     * 0未核查/1已核查
     */
    private String checkFlag;

    /**
     * 核查人
     */
    private String checkOpcd;

    /**
     * 核查时间
     */
    private Date checkDate;

    /**
     * 1已日结/0未日结
     */
    private String balanceFlag;

    /**
     * 日结标识号
     */
    private String balanceNo;

    /**
     * 日结人
     */
    private String balanceOpcd;

    /**
     * 日结时间
     */
    private Date balanceDate;

    /**
     * 是否看诊 1是/0否
     */
    private String ynsee;

    /**
     * 看诊日期
     */
    private Date seeDate;

    /**
     * 分诊标志,0未分/1已分
     */
    private String triageFlag;

    /**
     * 分诊护士代码
     */
    private String triageOpcd;

    /**
     * 分诊时间
     */
    private Date triageDate;

    /**
     * 打印发票数量
     */
    private Short printInvoicecnt;

    /**
     * 看诊科室代码
     */
    private String seeDpcd;

    /**
     * 看诊医生代码
     */
    private String seeDocd;

    /**
     * 患者来源
     */
    private String inSource;

    /**
     * 1：需要提取病案0：不需要提取病案
     */
    private String isSendinhoscase;

    /**
     * 是否加密姓名
     */
    private String isEncryptname;

    /**
     * 密文（用来存储退号原因代码）
     */
    private String normalname;

    /**
     * 开始留观日期
     */
    private Date inDate;

    /**
     * 留观结束日期
     */
    private Date outDate;

    /**
     * 转归代号
     */
    private String zg;

    private String inState;

    /**
     * 西安交大专用(存储症状、联系人姓名、性别)
     */
    private String remark;

    private String isAccount;

    private BigDecimal ecoCost;

    private String operseq;

    private String icdName;

    private String siCard;

    private String siNo;

    private String corporationId;

    private String accountNo;

    private String ipAddress;

    /**
     * 就诊时合同编码
     */
    private String oldPactcode;

    private String contycode;

    private String contyname;

    private BigDecimal contyconfirm;

    private String invoicePrintopercode;

    private Date invoicePrintdate;

    private String contypactcode;

    private String contypactname;

    private String regWay;

    /**
     * 是否是电子发票
     */
    private String isElectronic;

    private Date mzinDate;

    private Date mzoutDate;

    private Date banlanceDate;

    private String banlanceCode;

    private BigDecimal banlanceOwncost;

    private BigDecimal banlancePaycost;

    private BigDecimal banlancePubcost;

    private String oldinvoiceno;

    private String balanceState;

    private String modeCode;

    /**
     * 急诊米健系统患者就诊主索引
     */
    private String mjclinicCode;

    private List<MdcDiPath> diagnosisList;

}