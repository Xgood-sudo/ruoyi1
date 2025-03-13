package com.neuhis.his.domain.vo.winlis;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 查询等待签名的CA列表
 *
 * @author dazer
 * @date 2025/3/7 08:55
 **/
@Getter
@Setter
@NoArgsConstructor
public class LasSapCadataWatingSignVo {
    private String testdate;
    private String machineid;
    private String sampleid;
    /**
     * 条码号
     */
    private String barcode;
}
