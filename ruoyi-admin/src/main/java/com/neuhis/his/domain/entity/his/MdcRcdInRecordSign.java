package com.neuhis.his.domain.entity.his;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 电子病历CA签名对象 mdc_rcd_in_record_sign
 * 
 * @author ruoyi
 * @date 2025-03-13
 */
@Getter
@Setter
@NoArgsConstructor
public class MdcRcdInRecordSign extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** ID */
    private Long id;

    /** 住院病历ID */
    @Excel(name = "住院病历ID")
    private Long inpatientRecordId;

    /** 签名人Code */
    @Excel(name = "签名人Code")
    private String operCode;

    /** 签名人姓名 */
    @Excel(name = "签名人姓名")
    private String operName;

    /** 签名时间 */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "签名时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date signTime;

    /** 签名人级别Code */
    @Excel(name = "签名人级别Code")
    private String profLevelId;

    /** 住院病历日志ID */
    @Excel(name = "住院病历日志ID")
    private Long inpatientRecordLogId;

    /** 病历签名密文 */
    @Excel(name = "病历签名密文")
    private String privateInfo;

    /** 授权人code */
    @Excel(name = "授权人code")
    private String authorizeCode;

    /** CA签名证书Cert */
    @Excel(name = "CA签名证书Cert")
    private String cert;

    /** 时间戳密文 */
    @Excel(name = "时间戳密文")
    private String timeciphertext;

    /** 附属账号 */
    @Excel(name = "附属账号")
    private String traineeName;

    /** 签名节ID */
    @Excel(name = "签名节ID")
    private String sectionId;

    /** 签名原文BASE64后 */
    @Excel(name = "签名原文BASE64后")
    private String oringinText;
}
