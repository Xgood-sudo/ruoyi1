package com.neuhis.his.common.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/**
 * 北京CA配置
 *
 * @author dazer
 * @date 2025/3/4 09:28
 **/
@Configuration
@ConfigurationProperties(prefix = "nhit.dc.ca.bjxt01")
@PropertySource(value = { "classpath:bjca.properties" })
@Getter
@Setter
public class BjCaConfig {
    /**
     * <pre>
     * # CA服务地址
     * nhit.dc.ca.bjxt01.server-query-user-info=http://192.168.216.112:10201/coss/service/v1/queryUserInfo
     * # 开启自动签名
     * nhit.dc.ca.bjxt01.server-start-auth-sign=http://192.168.216.112:10201/coss/service/v1/startAutoSign
     * # 获取签名结果
     * nhit.dc.ca.bjxt01.server-get-sign-result=http://192.168.216.112:10201/coss/service/v1/getSignResult
     * # 自动签名
     * nhit.dc.ca.bjxt01.server-auth-sign=http://192.168.216.112:10201/coss/service/v1/autoSign
     * # 验证数据签名
     * nhit.dc.ca.bjxt01.server-verify-sign=http://192.168.216.112:10201/coss/service/v1/verifySign
     * # 获取印章图片
     * nhit.dc.ca.bjxt01.server-query-image=http://192.168.216.112:10201/coss/service/v1/queryImage
     * # 时间戳签名
     * nhit.dc.ca.bjxt01.server-tss-info=http://192.168.216.112:10201/coss/service/v1/createAndGetTssInfo
     * # 验证时间戳签名
     * nhit.dc.ca.bjxt01.server-verify-tss=http://192.168.216.112:10201/coss/service/v1/verifyTS
     * # 第三方账号标识
     * nhit.dc.ca.bjxt01.app-id=APP_3FAE577489B649F78F70C861AA991AEE
     * # 第三方账号秘钥
     * nhit.dc.ca.bjxt01.app-secret=MDAwNjY1MTZmMjczNDk4MDk2MzJhMTQ4OWYyZTdlNGE=
     * </pre>
     */
    private String serverBase;
    private String appId;
    private String appSecret;
    private String userId;

    private String serverQueryUserInfo;
    private String serverStartAuthSign;
    private String serverGetSignResult;
    private String serverAuthSign;
    private String serverVerifySign;
    private String serverQueryImage;
    private String serverTssInfo;
    private String serverVerifyTss;
}
