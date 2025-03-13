package com.neuhis.his.service.his;

import com.neuhis.his.domain.entity.his.MdcRcdInRecordSign;

import java.util.Date;
import java.util.List;

/**
 * EMR CA服务
 *
 * @author dazer
 * @date 2025/3/13 12:22
 **/
public interface IEmrCaService {
    /**
     * 获取ERM没有时间戳的列表
     */
    List<MdcRcdInRecordSign> getEmrUnTimestampList(Date startTime, Date endTime, int limit);

    /**
     * 生成电子病历北京CA签名时间戳
     * @param oriDataBase64 病历密文/签名密文BASE64的
     * @param signature 签名信息/签名值/私钥
     */
    String generateBjCaTimestamp(String oriDataBase64, String signature);
    String generateBjCaTimestamp(MdcRcdInRecordSign recordSign);
}
