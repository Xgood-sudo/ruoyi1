package com.neuhis.his.domain.vo.bjca;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 自动签名返回参数
 *
 * @author dazer
 * @date 2025/3/5 17:32
 **/
@Getter
@Setter
@ToString
@NoArgsConstructor
public class CaStartVo {
    /**
     * 签名任务id,StartAutoSign接口的返回参数，形如：SD_18eb25f8-3d15-4971-a60c-730c1480d837，一次任务可以签署多份文档
     */
    private String signDataId;
    /**
     * 签名结果PRIVATE_INFO/signature，形如：MEYCIQDvcy6/WHJ+8QS1S1Ja1Q9FBa6gtnboxwndyQpHBBbcaQIhAMeZjymkozFKm1MaD2xq/ L4JhW3gO5XTmGL6SO0MzZw
     */
    private String signResult;
    /**
     * 证书CERT，形如：MIIDAzCCAqagAwIBAgISXXXXXXXXXXXu4j9CUZ/w0w==
     */
    private String signCert;
}
