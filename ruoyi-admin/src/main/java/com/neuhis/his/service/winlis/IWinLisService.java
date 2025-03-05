package com.neuhis.his.service.winlis;

/**
 * Winlis相关
 *
 * @author dazer
 * @date 2025/3/4 16:22
 **/
public interface IWinLisService {
    /**
     *  检验：winlis.las_sap_cadata
     * @param testdate 检验日期
     * @param barcode 条码号码
     * @param machineid 机器id
     * @return ORINGIN_TEXT 待签名原文
     */
    String getLisCaOriginText(String testdate, String barcode, String machineid);
}
