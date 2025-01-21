package com.neuhis.his.domain.entity;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 日志审方对象 log_shf_push_record
 *
 * @author zhangbin
 * @date 2023-11-27
 */
@Data
public class LogShfPushRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /**  */
    private Long id;

    /** 消息类型 */
    @Excel(name = "消息类型")
    private String pushType;

    /** 关联信息ID */
    @Excel(name = "关联信息ID")
    private String pushRalationId;

    private String clinicNo;

    /** 推送信息 */
    @Excel(name = "推送信息")
    private String pushMsg;

    /** 推送状态0：未推送，1：推送成功，2：推送失败 */
    @Excel(name = "推送状态0：未推送，1：推送成功，2：推送失败")
    private Integer pushStatus;

    /** $column.columnComment */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private String returnMsg;

    /** 推送时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "推送时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date pushTime;
}
