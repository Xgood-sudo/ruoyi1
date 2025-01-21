package com.neuhis.utils;

import com.ruoyi.common.utils.spring.SpringUtils;
import com.neuhis.his.domain.entity.Hl7MessageRecord;
import com.neuhis.his.domain.entity.Hl7MessageRecordMysql;
import com.neuhis.his.service.IPushBaseRequestService;

public class JkBeanUtil {

    public static IPushBaseRequestService getBean(Hl7MessageRecord messageRecord) {
        try {
            String serviceName = messageRecord.getMessageType() + "_" + messageRecord.getMessageStructure();
            serviceName = serviceName.replace("^","_");
            IPushBaseRequestService pushBaseRequestService = SpringUtils.getBean(serviceName);
            return pushBaseRequestService;
        }catch (Exception e){
            return null;
        }
    }

    public static IPushBaseRequestService getBean(Hl7MessageRecordMysql messageRecordMysql) {
        try {
            String serviceName = messageRecordMysql.getMessageType() + "_" + messageRecordMysql.getMessageStructure();
            serviceName = serviceName.replace("^","_");
            IPushBaseRequestService pushBaseRequestService = SpringUtils.getBean(serviceName);
            return pushBaseRequestService;
        }catch (Exception e){
            return null;
        }
    }
}
