package com.neuhis.his.domain.entity;

import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 互联互通消息记录对象 hl7_message_record_mysql
 * 
 * @author zhangbin
 * @date 2024-01-29
 */
@Data
public class Hl7MessageRecordMysql extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 消息ID */
    private Long msgId;

    /** 消息类型，1：系统，2：职工，3：患者 */
    @Excel(name = "消息类型，1：系统，2：职工，3：患者")
    private Long msgType;

    /** 业务类型，0：默认，1：门诊，2：住院 */
    @Excel(name = "业务类型，0：默认，1：门诊，2：住院")
    private Long clinicType;

    /** 业务流水号1：门诊流水好，2：住院流水号 */
    @Excel(name = "业务流水号1：门诊流水好，2：住院流水号")
    private String clinicNo;

    /** 主档消息名称 */
    @Excel(name = "主档消息名称")
    private String messageName;

    /** 主档消息类型编码 */
    @Excel(name = "主档消息类型编码")
    private String messageType;

    /** 主档消息类型编码 */
    @Excel(name = "主档消息类型编码")
    private String messageStructure;

    /** 动作，MAD新增，MUP修改，MDL删除 */
    @Excel(name = "动作，MAD新增，MUP修改，MDL删除")
    private String messageAction;

    /** 表名 */
    @Excel(name = "表名")
    private String tableName1;

    /** 条件 */
    @Excel(name = "条件")
    private String tableWhere1;

    /** 表名 */
    @Excel(name = "表名")
    private String tableName2;

    /** 条件 */
    @Excel(name = "条件")
    private String tableWhere2;

    /** 表名 */
    private String tableName3;

    /** 条件 */
    private String tableWhere3;

    /** 表名 */
    private String tableName4;

    /** 条件 */
    private String tableWhere4;

    /** 表名 */
    private String tableName5;

    /** 条件 */
    private String tableWhere5;

    /** 推送状态0：未推送，1：推送成功，2：推送失败 */
    @Excel(name = "推送状态0：未推送，1：推送成功，2：推送失败")
    private Integer pushStatus;

    /** 推送返回值 */
    private String pushMsg;

    /** 客户端IP */
    private String clientIp;

    /** JSON数据 */
    private String jsonData;

    /** 错误次数 */
    private Integer errorNum;

    /** 扩展字段 */
    private String ext1;

    /** 扩展字段 */
    private String ext2;

    /** 扩展字段 */
    private String ext3;

    /** 扩展字段 */
    private String ext4;

    /** 扩展字段 */
    private String ext5;
}
