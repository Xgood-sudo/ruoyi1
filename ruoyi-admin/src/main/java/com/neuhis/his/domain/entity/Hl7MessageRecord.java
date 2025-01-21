package com.neuhis.his.domain.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class Hl7MessageRecord {
    /**
    * ID
    */
    private String msgId;

    /**
    * 消息类型，1：系统，2：职工，3：患者
    */
    private int msgType;

    /**
    * 业务类型，0：默认，1：门诊，2：住院
    */
    private int clinicType;

    /**
    * 业务流水号1：门诊流水好，2：住院流水号
    */
    private String clinicNo;

    /**
     * 主档消息名称
     */
    private String messageName;

    /**
    * 主档消息类型编码
    */
    private String messageType;

    /**
    * 主档消息类型编码
    */
    private String messageStructure;

    /**
     * 操作类型
     */
    private String messageAction;

    /**
    * 表名
    */
    private String tableName1;

    /**
    * 条件
    */
    private String tableWhere1;

    /**
    * 表名
    */
    private String tableName2;

    /**
    * 条件
    */
    private String tableWhere2;

    /**
    * 表名
    */
    private String tableName3;

    /**
    * 条件
    */
    private String tableWhere3;

    /**
    * 表名
    */
    private String tableName4;

    /**
    * 条件
    */
    private String tableWhere4;

    /**
    * 表名
    */
    private String tableName5;

    /**
    * 条件
    */
    private String tableWhere5;

    /**
    * 推送状态0：未推送，1：推送成功，2：推送失败
    */
    private int pushStatus;


    private int errorNum;

    /**
    * 推送返回值
    */
    private String pushMsg;

    /**
    * 操作时间
    */
    private Date operDate;

    /**
     * 操作时间
     */
    private Date operDateStart;

    /**
     * 操作时间
     */
    private Date operDateEnd;

    /**
    * 扩展字段1
    */
    private String ext1;

    /**
    * 扩展字段2
    */
    private String ext2;

    /**
    * 扩展字段3
    */
    private String ext3;

    /**
    * 扩展字段4
    */
    private String ext4;

    /**
    * 扩展字段5
    */
    private String ext5;

}