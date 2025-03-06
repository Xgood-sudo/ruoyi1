package com.neuhis.his.domain.vo.bjca;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

/**
 * 开始自动签名返回参数
 *
 * @author dazer
 * @date 2025/3/4 15:44
 **/
@Getter
@Setter
@NoArgsConstructor
public class CaStartAutoSignVo implements Serializable {
    /**
     * 待签任务 ID
     */
    private String signDataId;
    /**
     * qrCode的json字符串，去除转移后的JSON字符串生成的二维码，可以直接使用：【协同签名】扫描
     */
    private String qrCode;
    /**
     * qrCode的对象形式
     */
    private QrCodeVo qrCodeVo;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class QrCodeVo {
        /**
         * 二维码地址：类似：https://coss-dev.isignet.cn:18759/coss/mobile/v1/getServiceInfo
         */
        private String sUrl;
        private String id;
        private String o;
        private String cv;
    }
}
