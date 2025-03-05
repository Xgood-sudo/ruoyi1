package com.neuhis.his.service;

/**
 * <pre>
 * 北京CA自动签名，用于补历史签名数据
 * 接口1 3.4.3.1 开启自动签(startAutoSign)   开启自动签，会返回一二维码，需要用户扫描确认，扫码一会管一段时间，使用app: 应用市场[协同签名]
 * 接口2 3.4.3.3 自动签名(autoSign)的反参这二个数据存库signResult签名结果，signCert签名证书，
 * 接口3 3.4.7.1 产生时间戳(createAndGetTssInfo)  第三个接口的时间戳结果：入参：oriData，这个是啥字段? 数据原文和自动签名接口里面传的数据原文保持一致就行
 * </pre>
 * @author dazer
 * @date 2025/3/3 19:26
 **/
public interface IBjCaService {
    /**
     * 开启自动签名
     * @return  返回的signDataId
     */
    String startAutoSign();
    /**
     * 自动签名
     * @param signDataId startAutoSign开启自动签名接口：返回的signDataId
     * @param oriDataBase64 待签数据（必须是 base64编码）
     */
    void autoSign(String signDataId, String oriDataBase64);
    /**
     * 产生时间戳
     * @param oriDataBase64 待签数据（必须是 base64编码）
     */
    void createAndGetTssInfo(String oriDataBase64);
}
