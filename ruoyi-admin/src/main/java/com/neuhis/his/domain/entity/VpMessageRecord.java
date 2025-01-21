package com.neuhis.his.domain.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class VpMessageRecord {
    /**
     * 复合主键
     */
    private String msgId;

    /**
     * 表或视图名称
     */
    private String tableName;

    /**
     * 推送状态
     */
    private Integer pushStatus;

    /**
     * 推送返回状态
     */
    private String pushMsg;

    /**
     * 操作时间
     */
    private Date operDate;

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
     * 错误次数
     */
    private Integer errorNum;

    private boolean isInsert=true;
}