package com.neuhis.his.domain.entity.his;

import com.neuhis.his.domain.entity.SearchEntity;
import com.neuhis.his.domain.entity.items.PVisit;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
    * 病人基本信息表
    */
@Data
public class ComPatientinfo{
    /**
    * 就诊卡号
    */
    private String cardNo;

    /**
    * 电脑号
    */
    private String icCardno;

    /**
    * 姓名
    */
    private String name;

    /**
    * 拼音码
    */
    private String spellCode;

    /**
    * 五笔
    */
    private String wbCode;

    /**
    * 出生日期
    */
    private Date birthday;

    /**
    * 性别
    */
    private String sexCode;

    /**
    * 身份证号
    */
    private String idenno;

    /**
    * 血型
    */
    private String bloodCode;

    /**
    * 职业
    */
    private String profCode;

    /**
    * 工作单位
    */
    private String workHome;

    /**
    * 单位电话
    */
    private String workTel;

    /**
    * 单位邮编
    */
    private String workZip;

    /**
    * 户口或家庭所在
    */
    private String home;

    /**
    * 家庭电话
    */
    private String homeTel;

    /**
    * 户口或家庭邮政编码
    */
    private String homeZip;

    /**
    * 籍贯
    */
    private String district;

    /**
    * 民族
    */
    private String nationCode;

    /**
    * 联系人姓名
    */
    private String linkmanName;

    /**
    * 联系人电话
    */
    private String linkmanTel;

    /**
    * 联系人住址
    */
    private String linkmanAdd;

    /**
    * 联系人关系
    */
    private String relaCode;

    /**
    * 婚姻状况
    */
    private String mari;

    /**
    * 国籍
    */
    private String counCode;

    /**
    * 结算类别
    */
    private String paykindCode;

    /**
    * 结算类别名称
    */
    private String paykindName;

    /**
    * 合同代码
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
    * 出生地
    */
    private String areaCode;

    /**
    * 医疗费用
    */
    private BigDecimal framt;

    /**
    * 药物过敏
    */
    private String anaphyFlag;

    /**
    * 重要疾病
    */
    private String hepatitisFlag;

    /**
    * 帐户密码
    */
    private String actCode;

    /**
    * 帐户总额
    */
    private BigDecimal actAmt;

    /**
    * 上期帐户余额
    */
    private BigDecimal lactSum;

    /**
    * 上期银行余额
    */
    private BigDecimal lbankSum;

    /**
    * 欠费次数
    */
    private Short arrearTimes;

    /**
    * 欠费金额
    */
    private BigDecimal arrearSum;

    /**
    * 住院来源
    */
    private String inhosSource;

    /**
    * 最近住院日期
    */
    private Date lihosDate;

    /**
    * 住院次数
    */
    private Short inhosTimes;

    /**
    * 最近出院日期
    */
    private Date louthosDate;

    /**
    * 初诊日期
    */
    private Date firSeeDate;

    /**
    * 最近挂号日期
    */
    private Date lregDate;

    /**
    * 违约次数
    */
    private BigDecimal disobyCnt;

    /**
    * 结束日期
    */
    private Date endDate;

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
    * 是否有效1有效0无效2作废
    */
    private String isValid;

    /**
    * 算法类别  0 全部
    */
    private String feeKind;

    /**
    * 旧卡号,新老数据切换用
    */
    private String oldCardno;

    /**
    * 是否加密姓名
    */
    private String isEncryptname;

    /**
    * 密文
    */
    private String normalname;

    /**
    * 证件类型
    */
    private String idcardtype;

    private String vipFlag;

    private String montherName;

    private String isTreatment;

    private String caseNo;

    private String insuranceId;

    private String insuranceName;

    private String homeDoorNo;

    private String linkmanDoorNo;

    private String email;

    /**
    * 合疗证号
    */
    private String heliao;

    private String shouxing;

    private String staff;

    private String isbankcard;

    /**
    * 现住址
    */
    private String nowhome;

    /**
    * 现住址邮编
    */
    private String nowhomeZip;

    /**
    * 联系人身份证号码
    */
    private String linkIdeno;

    /**
    * 合疗城市编码
    */
    private String contycode;

    /**
    * MPI索引
    */
    private String mpi;

    /**
    * 患者主索引
    */
    private String hisGuid;

    /**
    * 是否临时卡 1是  其他否
    */
    private String tempcard;

    private SearchEntity searchEntity;

    private FinOpbAccount finOpbAccount =new FinOpbAccount();

    /**
     * 患者住院记录
     */
    private PVisit pVisit = new PVisit();

    /**
     * 患者住院记录
     */
    private PVisit pVisit2 = new PVisit();
}