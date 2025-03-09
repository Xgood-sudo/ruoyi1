package com.neuhis.his.service.winlis;

import com.neuhis.his.domain.vo.bjca.CaResultVo;

/**
 * Winlis相关
 *
 * @author dazer
 * @date 2025/3/4 16:22
 **/
public interface IWinLisService {
    /**
     *  生成Winlis的CA原文，根据检验信息（Winlis.las_sap_samplereg+Winlis.LAS_RT_RESULT）
     * @param testdate 检验日期
     * @param machineid 机器id
     * @param sampleId 样本号
     * @return ORINGIN_TEXT 待签名原文
     */
    String getWinLisCaOriginText(String testdate, String machineid, String sampleId);

    /**
     * 生成北京CA签名信息
     */
    CaResultVo generateBjCaInfo(String testdate, String machineid, String sampleId, String autoSignSignDataId);

    int winlistCaTask(String testdateLike, Integer limit);
}
