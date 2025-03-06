package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 住院主表
 */
@Data
public class FinIprInmaininfo {
    /**
     * 住院流水号
     */
    private String inpatientNo;

    /**
     * 医疗类别
     */
    private String medicalType;

    /**
     * 住院号
     */
    private String patientNo;

    /**
     * 就诊卡号
     */
    private String cardNo;

    /**
     * 医疗证号
     */
    private String mcardNo;

    /**
     * 姓名
     */
    private String name;

    /**
     * 性别
     */
    private String sexCode;

    /**
     * 身份证号
     */
    private String idenno;

    /**
     * 拼音
     */
    private String spellCode;

    /**
     * 生日
     */
    private Date birthday;

    /**
     * 职业代码
     */
    private String profCode;

    /**
     * 工作单位
     */
    private String workName;

    /**
     * 工作单位电话
     */
    private String workTel;

    /**
     * 单位邮编
     */
    private String workZip;

    /**
     * 户口或家庭地址
     */
    private String home;

    /**
     * 家庭电话
     */
    private String homeTel;

    /**
     * 户口或家庭邮编
     */
    private String homeZip;

    /**
     * 籍贯
     */
    private String dist;

    /**
     * 出生地代码
     */
    private String birthArea;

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
     * 联系人地址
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
     * 身高
     */
    private BigDecimal height;

    /**
     * 体重
     */
    private BigDecimal weight;

    /**
     * 血压
     */
    private String bloodDress;

    /**
     * 血型编码
     */
    private String bloodCode;

    /**
     * 重大疾病标志Y:有  N:无
     */
    private String hepatitisFlag;

    /**
     * 过敏标志Y:有  N:无
     */
    private String anaphyFlag;

    /**
     * 入院日期
     */
    private Date inDate;

    /**
     * 科室代码
     */
    private String deptCode;

    /**
     * 科室名称
     */
    private String deptName;

    /**
     * 结算类别 1-自费  2-保险 3-公费在职 4-公费退休 5-公费高干
     */
    private String paykindCode;

    /**
     * 合同代码
     */
    private String pactCode;

    /**
     * 合同单位名称
     */
    private String pactName;

    /**
     * 床号
     */
    private String bedNo;

    /**
     * 护理单元代码
     */
    private String nurseCellCode;

    /**
     * 护理单元名称
     */
    private String nurseCellName;

    /**
     * 医师代码(住院)
     */
    private String houseDocCode;

    /**
     * 医师姓名(住院)
     */
    private String houseDocName;

    /**
     * 医师代码(主治)
     */
    private String chargeDocCode;

    /**
     * 医师姓名(主治)
     */
    private String chargeDocName;

    /**
     * 医师代码(主任)
     */
    private String chiefDocCode;

    /**
     * 医师姓名(主任)
     */
    private String chiefDocName;

    /**
     * 护士代码(责任)
     */
    private String dutyNurseCode;

    /**
     * 护士姓名(责任)
     */
    private String dutyNurseName;

    /**
     * 入院情况
     */
    private String inCircs;

    /**
     * 入院途径
     */
    private String inAvenue;

    /**
     * 入院来源 1:门诊，2:急诊，3:转科，4:转院
     */
    private String inSource;

    /**
     * 住院次数
     */
    private Short inTimes;

    /**
     * 预交金额(未结)
     */
    private BigDecimal prepayCost;

    /**
     * 转入预交金额（未结)
     */
    private BigDecimal changePrepaycost;

    /**
     * 警戒线
     */
    private BigDecimal moneyAlert;

    /**
     * 费用金额(未结)
     */
    private BigDecimal totCost;

    /**
     * 自费金额(未结)
     */
    private BigDecimal ownCost;

    /**
     * 自付金额(未结)
     */
    private BigDecimal payCost;

    /**
     * 公费金额(未结)
     */
    private BigDecimal pubCost;

    /**
     * 优惠金额(未结)
     */
    private BigDecimal ecoCost;

    /**
     * 余额(未结)
     */
    private BigDecimal freeCost;

    /**
     * 转入费用金额(未结)
     */
    private BigDecimal changeTotcost;

    /**
     * 待遇上限
     */
    private BigDecimal upperLimit;

    /**
     * 固定费用间隔天数
     */
    private Short feeInterval;

    /**
     * 结算序号
     */
    private Short balanceNo;

    /**
     * 费用金额(已结)
     */
    private BigDecimal balanceCost;

    /**
     * 预交金额(已结)
     */
    private BigDecimal balancePrepay;

    /**
     * 结算日期(上次)
     */
    private Date balanceDate;

    /**
     * 是否关帐
     */
    private String stopAcount;

    /**
     * 婴儿标志 1:有婴儿；0:无婴儿
     */
    private String babyFlag;

    /**
     * 病案状态: 0 无需病案 1 需要病案 2 医生站形成病案 3 病案室形成病案 4病案封存
     */
    private String caseFlag;

    /**
     * R-住院登记  I-病房接诊 B-出院登记 O-出院结算 P-预约出院,N-无费退院
     */
    private String inState;

    /**
     * 是否请假 0 非 1是
     */
    private String leaveFlag;

    /**
     * 出院日期(预约)
     */
    private Date prepayOutdate;

    /**
     * 出院日期
     */
    private Date outDate;

    /**
     * 转归代号
     */
    private String zg;

    /**
     * 开据医师
     */
    private String emplCode;

    /**
     * 是否在ICU 0 no 1 yes
     */
    private String inIcu;

    /**
     * 病案送入病案室否0未1送
     */
    private String casesendFlag;

    /**
     * 护理级别(TEND):名称显示护理级别名称(一级护理，二级护理，三级护理)
     */
    private String tend;

    /**
     * 病危：0 普通 1 病重 2 病危
     */
    private String criticalFlag;

    /**
     * 上次固定费用时间
     */
    private Date prefixfeeDate;

    /**
     * 操作员
     */
    private String operCode;

    /**
     * 操作时间
     */
    private Date operDate;

    /**
     * 血滞纳金
     */
    private BigDecimal bloodLatefee;

    /**
     * 公费患者日限额
     */
    private BigDecimal dayLimit;

    /**
     * 公费患者日限额累计
     */
    private BigDecimal limitTot;

    /**
     * 公费患者日限额超标部分金额
     */
    private BigDecimal limitOvertop;

    /**
     * 门诊诊断
     */
    private String clinicDiagnose;

    /**
     * 生育保险患者电脑号
     */
    private String procreatePcno;

    /**
     * 饮食
     */
    private String dieteticMark;

    /**
     * 公费患者公费药品累计(日限额)
     */
    private BigDecimal bursaryTotmedfee;

    /**
     * 备注
     */
    private String memo;

    /**
     * 床位上限
     */
    private BigDecimal bedLimit;

    /**
     * 空调上限
     */
    private BigDecimal airLimit;

    /**
     * 床费超标处理 0超标不限 1超标自理 2超标不计
     */
    private String bedoverdeal;

    /**
     * 扩展标记（公医超日限额是否同意：0不同意，1同意）
     */
    private String extFlag;

    /**
     * 扩展标记1
     */
    private String extFlag1;

    /**
     * 扩展标记2
     */
    private String extFlag2;

    /**
     * 膳食花费总额
     */
    private BigDecimal boardCost;

    /**
     * 膳食预交金额
     */
    private BigDecimal boardPrepay;

    /**
     * 膳食结算状态：0在院 1出院
     */
    private String boardState;

    /**
     * 自费比例
     */
    private BigDecimal ownRate;

    /**
     * 自付比例
     */
    private BigDecimal payRate;

    /**
     * 扩展数值（交大一用作－差异金额）
     */
    private BigDecimal extNumber;

    /**
     * 扩展编码（）
     */
    private String extCode;

    /**
     * 诊断名称（建议用此保存主诊断）
     */
    private String diagName;

    /**
     * 是否加密
     */
    private String isEncryptname;

    /**
     * 密文
     */
    private String normalname;

    /**
     * 审核时间
     */
    private Date auditDate;

    /**
     * 补办时间
     */
    private Date patchDate;

    /**
     * 补办人
     */
    private String patchor;

    /**
     * 合疗审核说明
     */
    private String remark;

    /**
     * 审核人
     */
    private String assessor;

    /**
     * 现住址
     */
    private String nowhome;

    /**
     * 现住址邮编
     */
    private String nowhomeZip;

    private String inhosDeptcode;

    /**
     * 审核人
     */
    private String auditOpercode;

    /**
     * 审核时间
     */
    private Date auditCofirmdate;

    /**
     * 基金支付标识
     */
    private String fundflag;

    /**
     * 是否打印
     */
    private String printflag;

    /**
     * 日间病房
     */
    private String daycareunit;

    /**
     * 预住院
     */
    private String preregister;

    /**
     * 省
     */
    private String swprovince;

    /**
     * 市
     */
    private String swcity;

    /**
     * 区域
     */
    private String swquy;

    /**
     * 原因
     */
    private String dayremark;

    /**
     * realone标志
     */
    private String realoneflag;

    /**
     * 患者所属亚专科编码
     */
    private String subspecialtyCode;

    /**
     * 患者所属亚专科名称
     */
    private String subspecialtyName;

    /**
     * 1 新 空 老
     */
    private String nisflag;

    private List<MdcDiPath> diagnosisList;

}