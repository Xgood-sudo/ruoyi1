package com.neuhis.his.domain.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class PushMessageRecorShf {
    private String msgId;

    private int msgType;

    private int clinicType;

    private String clinicNo;

    private String pushMsg;

    private byte[] pushMsg1;

    private int pushStatus;

    private int errorNum;

    private String returnMsg;

    private Date operDate;

    private String ext1;

    private String ext2;

    private String ext3;

    private String ext4;

    private String ext5;

    private byte[] pushMsg3;

    private String moList;

    /**
     * 操作时间
     */
    private Date operDateStart;

    /**
     * 操作时间
     */
    private Date operDateEnd;
}