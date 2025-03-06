package com.neuhis.his.domain.entity.his;

import lombok.Data;

import java.util.Date;

/**
 * 患者诊断信息表
 */
@Data
public class MdcDiPath {
    private Long id;

    /**
     * 患者号
     */
    private String patientno;

    /**
     * 就诊卡号
     */
    private String cardno;

    /**
     * 就诊类型:1住院 2门诊
     */
    private String visittype;

    /**
     * 是否是主诊断
     */
    private Short isMaindiag;

    /**
     * 诊断类型编码
     */
    private String diagtypecode;

    /**
     * 诊断类型名称
     */
    private String diagtype;

    /**
     * ICD10编码
     */
    private String icd10code;

    /**
     * 诊断名称
     */
    private String diagcontent;

    /**
     * 操作人编码
     */
    private String opercode;

    /**
     * 操作人姓名
     */
    private String opername;

    /**
     * 科室编码
     */
    private String deptcode;

    /**
     * 科室姓名
     */
    private String deptname;

    /**
     * 开立日期
     */
    private Date createdate;

    /**
     * 是否有效
     */
    private Short isValid;

    /**
     * 患者就诊日期
     */
    private Date seedate;

    /**
     * 住院/门诊患者流水号
     */
    private String serialNum;

    /**
     * 转归状态
     */
    private String sequelaeState;

    /**
     * 顺序号
     */
    private Integer sortNum;

    /**
     * 诊断开立id
     */
    private Long creationId;

    /**
     * 转归日期
     */
    private Date sequelaeDate;

    /**
     * 入院病情（1.有，2.临床未确定，3.情况不明，4.无）
     */
    private Long inState;

    /**
     * 是否传染病(0:False 1:True)
     */
    private Short isInfection;

    /**
     * 诊断备注
     */
    private String remarkText;

    /**
     * 是否中医诊断
     */
    private Short isTraditional;

    /**
     * 是否子诊断
     */
    private Short isChild;

    /**
     * 最后修改人编码
     */
    private String updateCode;

    /**
     * 最后修改人名称
     */
    private String updateName;

    /**
     * 最后修改日期
     */
    private Date updateDate;

    /**
     * 是否疑似(0:False 1:True)
     */
    private Short isDoubtful;

    /**
     * 西医疾病ID
     */
    private Long diseaseId;

    /**
     * 前缀名称
     */
    private String prefixName;

    /**
     * 后缀名称
     */
    private String postfixName;

    /**
     * 中医证候ID
     */
    private Long syndromeId;

    /**
     * 中医症候名称
     */
    private String syndromeName;

    /**
     * 中医治疗阶段ID
     */
    private Long stageId;

    /**
     * 中医治疗阶段名
     */
    private String stageName;

    /**
     * 中医治则ID
     */
    private Long treatmentId;

    /**
     * 中医治则名
     */
    private String treatmentName;

    /**
     * 肿瘤形态学编码
     */
    private String tumorCode;

    /**
     * TNM分期
     */
    private String tnmStages;

    /**
     * 专科分期
     */
    private String specialtyStages;

    /**
     * 1西医2中医3肿瘤
     */
    private String diseaseType;

    /**
     * 是否保密(0:False 1:True)
     */
    private Short isSecret;

    /**
     * 是否傳入OMR(0:False 1:True)
     */
    private Short isUpload;

    /**
     * 是否DC后傳入OMR(0:False 1:True)
     */
    private Short isDcupload;

    /**
     * 未格式化的诊断名称
     */
    private String diagName;

    /**
     * 作废原因
     */
    private String invalidReason;

    /**
     * 子诊断层级
     */
    private Short childDiagLevel;


}