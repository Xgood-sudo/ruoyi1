package com.neuhis.his.domain.vo.bjca;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * CA结果信息（原文（未base64）、证书、签名结果、时间戳、任务id）
 *
 * @author dazer
 * @date 2025/3/6 18:54
 **/
@Getter
@Setter
@ToString
@NoArgsConstructor
public class CaResultVo extends CaStartVo {
    /**
     * 原文（未base64），ORINGIN_TEXT
     */
    private String oriData;
    /**
     * 原文: base64之后的内容
     */
    private String oriDataBase64;
    /**
     * 时间戳，TIMECIPHERTEXT
     */
    private String timeciphertext;
}
